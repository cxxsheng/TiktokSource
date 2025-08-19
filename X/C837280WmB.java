package X;

import Y.ACListenerS253S0200000_20;
import android.app.Activity;
import android.app.Dialog;
import android.content.DialogInterface;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.host_api.HostProxy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0WmB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C837280WmB implements C0WW6 {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public /* synthetic */ C837280WmB(String str, String str2) {
        this(str, str2, "继续", "以后再说");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, android.app.Dialog] */
    @Override // X.C0WW6
    public final void LIZ(Activity activity, final C0WVT c0wvt, String[] strArr) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? LJIIJJI = HostProxy.getHostService().getHostBusiness().LJIIJJI(activity, this.LIZ, this.LIZIZ, this.LIZJ, new ACListenerS253S0200000_20(c0wvt, objectRef, 5), this.LIZLLL, new ACListenerS253S0200000_20(c0wvt, objectRef, 6));
        objectRef.element = LJIIJJI;
        if (LJIIJJI != 0) {
            LJIIJJI.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: X.0WmE
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    C0WVT c0wvt2 = c0wvt;
                    if (c0wvt2 != null) {
                        c0wvt2.cancel();
                    }
                    C1EWE.LIZIZ(4, "CloudGamePermissionDialog", "listen click cancel");
                }
            });
        }
        Dialog dialog = (Dialog) objectRef.element;
        if (dialog != null) {
            dialog.setCancelable(true);
        }
        Dialog dialog2 = (Dialog) objectRef.element;
        if (dialog2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog2);
        }
    }

    public C837280WmB(String title, String content, String positiveTxt, String negativeText) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(positiveTxt, "positiveTxt");
        Intrinsics.checkNotNullParameter(negativeText, "negativeText");
        this.LIZ = title;
        this.LIZIZ = content;
        this.LIZJ = positiveTxt;
        this.LIZLLL = negativeText;
    }
}
