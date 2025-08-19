package X;

import Y.ACallableS11S1100000_20;
import Y.AContinuationS669S0100000_20;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.text.TextUtils;
import android.widget.Toast;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.timon.douyin.IUITrackerService;
import com.bytedance.timon.douyin.service.UITrackerServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import java.util.List;

/* renamed from: X.0Wbe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public class DialogInterfaceOnClickListenerC830750Wbe implements DialogInterface.OnClickListener {
    public final /* synthetic */ Context a;
    public final /* synthetic */ String b;
    public final /* synthetic */ C0WD1 c;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        String url = this.c.a.getUrl();
        IUITrackerService iUITrackerServiceLIZ = UITrackerServiceImpl.LIZ();
        if (!TextUtils.isEmpty(url)) {
            iUITrackerServiceLIZ.collectJSBInfo(url, "webview", "inputTypeFile", "SSWebSettings");
        }
        if (Build.VERSION.SDK_INT < 29 && !EzPermission.isGranted(this.a, "android.permission.WRITE_EXTERNAL_STORAGE")) {
            EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(ViewUtils.getActivity(this.a), TokenCert.with("bpea-crossplatform_save_image_requset_storage"));
            ezPermissionRequestBuilderWith.permissions("android.permission.WRITE_EXTERNAL_STORAGE");
            final Context context = this.a;
            ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.0Wbf
                @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                public final void onResult(boolean z, List list, List list2) {
                    DialogInterfaceOnClickListenerC830750Wbe dialogInterfaceOnClickListenerC830750Wbe = this.a;
                    Context context2 = context;
                    if (z) {
                        Task.callInBackground(new ACallableS11S1100000_20(dialogInterfaceOnClickListenerC830750Wbe.a, dialogInterfaceOnClickListenerC830750Wbe.b, 2)).continueWith(new AContinuationS669S0100000_20(dialogInterfaceOnClickListenerC830750Wbe.a, 9), Task.UI_THREAD_EXECUTOR);
                    } else {
                        dialogInterfaceOnClickListenerC830750Wbe.getClass();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context2, R.string.__res_0x7f118bc3, 1));
                    }
                }
            });
        } else {
            Task.callInBackground(new ACallableS11S1100000_20(this.a, this.b, 2)).continueWith(new AContinuationS669S0100000_20(this.a, 9), Task.UI_THREAD_EXECUTOR);
        }
        if (!TextUtils.isEmpty(url)) {
            iUITrackerServiceLIZ.removeJSBInfo();
        }
    }

    public DialogInterfaceOnClickListenerC830750Wbe(C0WD1 c0wd1, Context context, String str) {
        this.c = c0wd1;
        this.a = context;
        this.b = str;
    }
}
