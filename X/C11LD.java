package X;

import O.O;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecenter.base.GameCenterBase;
import com.bytedance.gamecenter.base.order.OrderDownloadRealTriggerImpl;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11LD, reason: invalid class name */
/* loaded from: classes35.dex */
public class C11LD implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ DownloadInfo a;
    public final /* synthetic */ C11N1 b;

    @Override // java.lang.Runnable
    public final void run() {
        final String string = KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_task_group_info", 0).getString(this.a.getUrl(), "");
        Map map = (Map) ((ConcurrentHashMap) this.b.LIZJ).get(this.a.getUrl());
        final DownloadShortInfo downloadShortInfo = new DownloadShortInfo();
        downloadShortInfo.updateFromNewDownloadInfo(this.a);
        NativeDownloadModel nativeModelByInfo = ModelManager.getInstance().getNativeModelByInfo(this.a);
        if (nativeModelByInfo != null) {
            downloadShortInfo.updateFromNativeDownloadModel(nativeModelByInfo);
        }
        if (map != null) {
            for (DownloadStatusChangeListener downloadStatusChangeListener : map.values()) {
                if (downloadStatusChangeListener instanceof C11M4) {
                    final C11M4 c11m4 = (C11M4) downloadStatusChangeListener;
                    this.b.LJIIJ.post(new Runnable() { // from class: X.11L1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Object value;
                            C11M4 c11m42 = c11m4;
                            DownloadShortInfo downloadShortInfo2 = downloadShortInfo;
                            String url = this.d.a.getUrl();
                            String str = string;
                            c11m42.e = true;
                            OrderDownloadRealTriggerImpl orderDownloadRealTriggerImpl = OrderDownloadRealTriggerImpl.LIZ;
                            if (str != null && str.length() != 0 && Intrinsics.areEqual(OrderDownloadRealTriggerImpl.LIZJ.get(str), Boolean.TRUE)) {
                                OrderDownloadRealTriggerImpl.LJIIJ(str, false);
                                return;
                            }
                            if (!TextUtils.isEmpty(url) && c11m42.g.LJI != null) {
                                SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_download_task_info", 0);
                                SharedPreferences sharedPreferences2 = KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_task_info_key_url", 0);
                                SharedPreferences sharedPreferences3 = KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_task_group_info", 0);
                                SharedPreferences sharedPreferences4 = KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_latest_download_time", 0);
                                SharedPreferences sharedPreferences5 = KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_latest_finish_time", 0);
                                SharedPreferences sharedPreferences6 = KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_task_use_new_downloader", 0);
                                Map<String, ?> all = sharedPreferences.getAll();
                                if (all != null && !all.isEmpty()) {
                                    SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                                    SharedPreferences.Editor editorEdit2 = sharedPreferences2.edit();
                                    SharedPreferences.Editor editorEdit3 = sharedPreferences3.edit();
                                    SharedPreferences.Editor editorEdit4 = sharedPreferences4.edit();
                                    SharedPreferences.Editor editorEdit5 = sharedPreferences5.edit();
                                    SharedPreferences.Editor editorEdit6 = sharedPreferences6.edit();
                                    for (Map.Entry<String, ?> entry : all.entrySet()) {
                                        if (entry != null && (value = entry.getValue()) != null) {
                                            try {
                                                JSONObject jSONObjectOptJSONObject = new JSONObject(value.toString()).optJSONObject("raw_data");
                                                if (TextUtils.equals(str, jSONObjectOptJSONObject.optString("task_group", ""))) {
                                                    String strOptString = jSONObjectOptJSONObject.optString("download_url", "");
                                                    editorEdit.remove(strOptString);
                                                    editorEdit.remove(C0HJ7.LIZ(strOptString));
                                                    sharedPreferences.getAll();
                                                    editorEdit2.remove(C0HJ7.LIZ(strOptString));
                                                    editorEdit3.remove(strOptString);
                                                    editorEdit6.remove(strOptString);
                                                    String strOptString2 = c11m42.d.optString("biz_type", "");
                                                    new StringBuilder();
                                                    String strC = O.C(strOptString, "#", strOptString2);
                                                    editorEdit4.remove(strC);
                                                    editorEdit5.remove(strC);
                                                }
                                            } catch (JSONException e) {
                                                CatcherTrace.reportThrowable(e, "c.b.gam1.ba.gap6", "ocan3", "org/json/JSONException", ProfileManager.VERSION);
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                            }
                                        }
                                    }
                                    editorEdit.apply();
                                    editorEdit2.apply();
                                    editorEdit3.apply();
                                    editorEdit4.apply();
                                    editorEdit5.apply();
                                    editorEdit6.apply();
                                }
                            }
                            InterfaceC19528811Lv interfaceC19528811Lv = c11m42.c;
                            if (interfaceC19528811Lv == null) {
                                return;
                            }
                            interfaceC19528811Lv.C0(downloadShortInfo2);
                            c11m42.onIdle();
                        }
                    });
                }
            }
        }
        Map<String, Object> map2 = GameCenterBase.LJIIIIZZ().LJFF;
        if (map2 != null) {
            try {
                Object obj = map2.get("live_gamecp_global_cancel_download_open_resubscribe");
                Objects.toString(obj);
                if (obj != null) {
                    if (((Integer) obj).intValue() == 1) {
                        this.b.LJFF(string, this.a.getUrl(), false);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.gam1.ba.set9", "onGlobalCancelDownloadOpenResubscribe", "java/lang/Exception", ProfileManager.VERSION);
                e.toString();
            }
        }
    }

    public C11LD(C11N1 c11n1, DownloadInfo downloadInfo) {
        this.b = c11n1;
        this.a = downloadInfo;
    }
}
