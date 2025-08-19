package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.downloadopt.localinfo.DownloadLocalInfoManager;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadlib.DownloadComponentManager;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11Mo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19530711Mo {
    public static final /* synthetic */ int LIZ = 0;

    static {
        C19550511Ue.LIZLLL(HostProxy.getHostService().getHostContext().getAppContext()).LIZ(new C19530511Mm() { // from class: X.11Mn
            @Override // X.InterfaceC19539211Pv
            public final void onCanceled(DownloadInfo downloadInfo) {
                Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
                DownloadLocalInfoManager downloadLocalInfoManager = DownloadLocalInfoManager.LIZ;
                final Context appContext = HostProxy.getHostService().getHostContext().getAppContext();
                final String url = downloadInfo.getUrl();
                DownloadComponentManager.getInstance().submitCPUTask(new Runnable() { // from class: X.11LF
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        JSONObject jSONObjectOptJSONObject;
                        String strOptString;
                        if (!TextUtils.isEmpty(url) && appContext != null) {
                            SharedPreferences.Editor editorEdit = DownloadLocalInfoManager.LIZLLL.edit();
                            SharedPreferences.Editor editorEdit2 = DownloadLocalInfoManager.LJ.edit();
                            SharedPreferences.Editor editorEdit3 = DownloadLocalInfoManager.LJFF.edit();
                            SharedPreferences.Editor editorEdit4 = DownloadLocalInfoManager.LJII.edit();
                            SharedPreferences.Editor editorEdit5 = DownloadLocalInfoManager.LJIIIIZZ.edit();
                            SharedPreferences.Editor editorEdit6 = DownloadLocalInfoManager.LJI.edit();
                            DownloadLocalInfoManager downloadLocalInfoManager2 = DownloadLocalInfoManager.LIZ;
                            JSONObject jSONObjectLIZLLL = DownloadLocalInfoManager.LIZLLL(url);
                            String strLIZ = C0HJ7.LIZ(url);
                            editorEdit.remove(url).remove(strLIZ).apply();
                            editorEdit2.remove(strLIZ).apply();
                            editorEdit3.remove(url).apply();
                            editorEdit6.remove(url).apply();
                            String str = "";
                            if (jSONObjectLIZLLL != null && (jSONObjectOptJSONObject = jSONObjectLIZLLL.optJSONObject("raw_data")) != null && (strOptString = jSONObjectOptJSONObject.optString("biz_type", "")) != null) {
                                str = strOptString;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(url);
                            sb.append('#');
                            sb.append(str);
                            String strRelease = StringBuilderCache.release(sb);
                            editorEdit4.remove(strRelease).apply();
                            editorEdit5.remove(strRelease).apply();
                            editorEdit6.apply();
                        }
                    }
                });
            }

            @Override // X.InterfaceC19539211Pv
            public final void onInstalled(DownloadInfo downloadInfo, String str) {
                final String url;
                DownloadLocalInfoManager downloadLocalInfoManager = DownloadLocalInfoManager.LIZ;
                final Context appContext = HostProxy.getHostService().getHostContext().getAppContext();
                if (downloadInfo != null) {
                    url = downloadInfo.getUrl();
                } else {
                    url = null;
                }
                DownloadComponentManager.getInstance().submitCPUTask(new Runnable() { // from class: X.11LG
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z;
                        if (appContext == null) {
                            return;
                        }
                        if (C826920WPf.LIZ.LIZ().optInt("clear_task_group", 1) == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        try {
                            DownloadLocalInfoManager downloadLocalInfoManager2 = DownloadLocalInfoManager.LIZ;
                            JSONObject jSONObjectLIZLLL = DownloadLocalInfoManager.LIZLLL(url);
                            if (jSONObjectLIZLLL != null) {
                                JSONObject jSONObjectOptJSONObject = jSONObjectLIZLLL.optJSONObject("raw_data");
                                if (jSONObjectOptJSONObject == null) {
                                    jSONObjectOptJSONObject = new JSONObject();
                                }
                                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("download_settings");
                                if (jSONObjectOptJSONObject2 == null) {
                                    jSONObjectOptJSONObject2 = new JSONObject();
                                }
                                if (jSONObjectOptJSONObject2.optInt("download_finish_clear_task_group", 1) == 0 || !z) {
                                    return;
                                }
                                if (!TextUtils.isEmpty(jSONObjectOptJSONObject.optString("task_group", ""))) {
                                    jSONObjectOptJSONObject.put("task_group", "");
                                    DownloadLocalInfoManager.LIZLLL.edit().putString(C0HJ7.LIZ(url), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZLLL)).apply();
                                }
                            }
                            DownloadLocalInfoManager.LJI.edit().remove(url).apply();
                            DownloadLocalInfoManager.LJFF.edit().remove(url).apply();
                        } catch (Throwable th) {
                            try {
                                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.downloadopt.localinfo.DownloadLocalInfoManager$onInstalled$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.downloadopt.localinfo.DownloadLocalInfoManager$onInstalled$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                            }
                        }
                    }
                });
            }
        });
    }
}
