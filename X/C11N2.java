package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.TTDownloader;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.11N2, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11N2 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Context a;
    public final /* synthetic */ JSONObject b;
    public final /* synthetic */ InterfaceC19531711My c;
    public final /* synthetic */ C11OZ d;

    @Override // java.lang.Runnable
    public final void run() {
        String strLIZLLL;
        int i;
        C11N1 c11n1 = this.d.LIZ;
        Context context = this.a;
        JSONObject jSONObject = this.b;
        InterfaceC19531711My interfaceC19531711My = this.c;
        c11n1.getClass();
        try {
            String strOptString = jSONObject.optString("status");
            String strOptString2 = jSONObject.optString("biz_type", "");
            if (TextUtils.equals(strOptString, "latest_download")) {
                c11n1.LIZIZ(strOptString2, interfaceC19531711My);
                return;
            }
            if (TextUtils.equals(strOptString, "latest_finish")) {
                c11n1.LIZJ(context, strOptString2, jSONObject, interfaceC19531711My);
                return;
            }
            JSONObject jSONObject2 = new JSONObject();
            SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_download_task_info", 0);
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            Map<String, ?> all = sharedPreferences.getAll();
            if (all != null && !all.isEmpty()) {
                SharedPreferences sharedPreferences2 = KevaSpAopHook.getSharedPreferences(C11NB.LIZ(), "sp_task_info_key_url", 0);
                JSONArray jSONArray = new JSONArray();
                for (Map.Entry<String, ?> entry : all.entrySet()) {
                    if (entry != null) {
                        String key = entry.getKey();
                        String string = sharedPreferences2.getString(key, "");
                        if (!TextUtils.isEmpty(string)) {
                            key = string;
                        }
                        if (TextUtils.isEmpty(key)) {
                            editorEdit.remove(key);
                        } else {
                            NativeDownloadModel nativeModelByUrl = ModelManager.getInstance().getNativeModelByUrl(key);
                            if (nativeModelByUrl == null) {
                                editorEdit.remove(key);
                            } else {
                                DownloadInfo downloadInfo = TTDownloader.inst(context).getDownloadInfo(key);
                                if (downloadInfo != null) {
                                    strLIZLLL = c11n1.LIZLLL(downloadInfo, nativeModelByUrl);
                                } else if (ToolUtils.isInstalledApp(nativeModelByUrl)) {
                                    strLIZLLL = "installed";
                                } else {
                                    editorEdit.remove(key);
                                }
                                Object value = entry.getValue();
                                JSONObject jSONObject3 = new JSONObject();
                                if (value != null) {
                                    jSONObject3 = new JSONObject(value.toString()).optJSONObject("raw_data");
                                }
                                if (jSONObject3.optString("biz_type", "").equals(strOptString2) && (TextUtils.isEmpty(strOptString) || strOptString.equals(strLIZLLL))) {
                                    JSONObject jSONObject4 = new JSONObject();
                                    jSONObject4.putOpt("status", strLIZLLL);
                                    if (downloadInfo != null) {
                                        if (downloadInfo.isOnlyWifi()) {
                                            i = 1;
                                        } else {
                                            i = 0;
                                        }
                                        jSONObject3.put("need_wifi", i);
                                    }
                                    jSONObject4.putOpt("appad", jSONObject3);
                                    jSONArray.put(jSONObject4);
                                }
                            }
                        }
                    }
                }
                editorEdit.apply();
                jSONObject2.putOpt("downloadList", jSONArray);
                jSONObject2.putOpt("biz_type", strOptString2);
                c11n1.LJI(jSONObject2, interfaceC19531711My);
                return;
            }
            jSONObject2.putOpt("downloadList", new JSONArray());
            jSONObject2.putOpt("biz_type", strOptString2);
            c11n1.LJI(jSONObject2, interfaceC19531711My);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.gam1.ba.gap1", "gdowli", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public C11N2(C11OZ c11oz, Context context, JSONObject jSONObject, InterfaceC19531711My interfaceC19531711My) {
        this.d = c11oz;
        this.a = context;
        this.b = jSONObject;
        this.c = interfaceC19531711My;
    }
}
