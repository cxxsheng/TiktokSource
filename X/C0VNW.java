package X;

import android.content.DialogInterface;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.views.DmtLoadingDialog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VNW, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VNW implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C0VNG a;
    public final /* synthetic */ String b;
    public final /* synthetic */ AppCompatActivity c;

    public C0VNW(C0VNG c0vng, String str, AppCompatActivity appCompatActivity) {
        this.a = c0vng;
        this.b = str;
        this.c = appCompatActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        DmtLoadingDialog dmtLoadingDialog;
        C0VNG c0vng = this.a;
        if (TextUtils.isEmpty(this.b)) {
            dmtLoadingDialog = new DmtLoadingDialog(this.c, null);
        } else {
            AppCompatActivity appCompatActivity = this.c;
            String str = this.b;
            Intrinsics.checkNotNull(str);
            dmtLoadingDialog = new DmtLoadingDialog(appCompatActivity, str);
        }
        c0vng.e = dmtLoadingDialog;
        DmtLoadingDialog dmtLoadingDialog2 = this.a.e;
        if (dmtLoadingDialog2 != null) {
            dmtLoadingDialog2.setCanceledOnTouchOutside(false);
        }
        DmtLoadingDialog dmtLoadingDialog3 = this.a.e;
        if (dmtLoadingDialog3 != null) {
            dmtLoadingDialog3.setCancelable(true);
        }
        final C0VNG c0vng2 = this.a;
        DmtLoadingDialog dmtLoadingDialog4 = c0vng2.e;
        if (dmtLoadingDialog4 != null) {
            GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(dmtLoadingDialog4, new DialogInterface.OnCancelListener() { // from class: X.0VNe
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    AppCompatActivity appCompatActivityLIZIZ = c0vng2.LIZIZ();
                    if (appCompatActivityLIZIZ != null) {
                        appCompatActivityLIZIZ.finish();
                    }
                }
            });
        }
        C0X1W.LIZJ(this.a.e);
    }
}
