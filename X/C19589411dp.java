package X;

import Y.ACListenerS537S0100000_8;
import android.app.Activity;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionOnPermanentDeniedListener;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.web.jsbridge.JsMsg;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.appdownload.impl.AppDownloadServiceDelegate;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.11dp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19589411dp extends C815770Vsa {
    public final WeakReference<C1546420qEf> a;

    @Override // X.C815770Vsa
    public final void open(JSONObject jSONObject) {
    }

    public C19589411dp(WeakReference<Context> weakReference, C1546420qEf c1546420qEf) {
        super(weakReference);
        if (c1546420qEf != null) {
            this.a = new WeakReference<>(c1546420qEf);
        }
    }

    @Override // X.C815770Vsa, com.bytedance.ies.web.jsbridge.IJavaMethod
    public final void call(JsMsg jsMsg, JSONObject jSONObject) throws JSONException {
        final String str;
        C1546420qEf c1546420qEf;
        super.call(jsMsg, jSONObject);
        WeakReference<C1546420qEf> weakReference = this.a;
        if (weakReference != null && (c1546420qEf = weakReference.get()) != null && c1546420qEf.LIZ(C1552140qNt.class) != null) {
            str = null;
        } else {
            str = "";
        }
        JSONObject jSONObject2 = jsMsg.params;
        final String strOptString = jSONObject2.optString("download_url");
        final String strOptString2 = jSONObject2.optString("app_name");
        final Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null) {
            if (EzPermission.isGranted(currentActivity, "android.permission.WRITE_EXTERNAL_STORAGE")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(currentActivity).getAbsolutePath());
                sb.append("/temp/apks");
                LIZ(strOptString, str, StringBuilderCache.release(sb), strOptString2);
                return;
            }
            EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(currentActivity, TokenCert.with("bpea-jsb_write_storage_for_app_download"));
            ezPermissionRequestBuilderWith.permissions("android.permission.WRITE_EXTERNAL_STORAGE");
            ezPermissionRequestBuilderWith.onPermanentDenied(new PermissionOnPermanentDeniedListener() { // from class: X.0KY4
                @Override // com.bytedance.ies.ezpermission.core.PermissionOnPermanentDeniedListener
                public final void onPermanentDenied(List list, Continuation continuation) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(C0X1W.LIZLLL(currentActivity, R.string.__res_0x7f110662, R.string.__res_0x7f110cca, null, R.string.__res_0x7f111e64, new ACListenerS537S0100000_8(continuation, 6)));
                }
            });
            ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.11dq
                @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                public final void onResult(boolean z, List list, List list2) throws JSONException {
                    C19589411dp c19589411dp = this.a;
                    Activity activity = currentActivity;
                    String str2 = strOptString;
                    String str3 = str;
                    String str4 = strOptString2;
                    c19589411dp.getClass();
                    if (z) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(activity).getAbsolutePath());
                        sb2.append("/temp/apks");
                        C19589411dp.LIZ(str2, str3, StringBuilderCache.release(sb2), str4);
                    }
                }
            });
        }
    }

    public static void LIZ(String str, String str2, String str3, String str4) throws JSONException {
        AbstractC19578111c0 abstractC19578111c0With = AppDownloadServiceDelegate.LJIIL().with(str);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("page_url", str2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.web.j.dow75", "dow4in", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        abstractC19578111c0With.LIZJ = str4;
        abstractC19578111c0With.LJII = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        abstractC19578111c0With.LJIIZILJ = str4;
        abstractC19578111c0With.LJFF = str3;
        abstractC19578111c0With.LJIILL = "application/vnd.android.package-archive";
        abstractC19578111c0With.autoRemoveListener(true);
        abstractC19578111c0With.retryCount(3);
        abstractC19578111c0With.download();
    }
}
