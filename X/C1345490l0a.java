package X;

import android.app.Activity;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.ss.android.ugc.aweme.feed.ui.DoubleBallLoadingDialog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l0a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1345490l0a {
    @JvmStatic
    public static DoubleBallLoadingDialog LIZIZ(Context context, DoubleBallLoadingDialog.CancelType cancelType, InterfaceC1655406Tl cancelListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cancelType, "cancelType");
        Intrinsics.checkNotNullParameter(cancelListener, "cancelListener");
        DoubleBallLoadingDialog doubleBallLoadingDialog = new DoubleBallLoadingDialog(context, cancelType);
        doubleBallLoadingDialog.setCancelListener(cancelListener);
        LIZ(context, doubleBallLoadingDialog, false);
        return doubleBallLoadingDialog;
    }

    @JvmStatic
    public static void LIZ(Context context, DoubleBallLoadingDialog doubleBallLoadingDialog, boolean z) {
        doubleBallLoadingDialog.setCancelable(false);
        if (context instanceof Activity) {
            if ((!(context instanceof AbsActivity) || ((AbsActivity) context).isActive()) && !((Activity) context).isFinishing() && !z) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(doubleBallLoadingDialog);
            }
        }
    }

    @JvmStatic
    public static DoubleBallLoadingDialog LIZJ(Context context, DoubleBallLoadingDialog.CancelType cancelType, InterfaceC1655406Tl cancelListener, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cancelType, "cancelType");
        Intrinsics.checkNotNullParameter(cancelListener, "cancelListener");
        DoubleBallLoadingDialog doubleBallLoadingDialog = new DoubleBallLoadingDialog(context, cancelType);
        doubleBallLoadingDialog.setCancelListener(cancelListener);
        LIZ(context, doubleBallLoadingDialog, z);
        return doubleBallLoadingDialog;
    }
}
