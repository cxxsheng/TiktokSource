package X;

import android.content.DialogInterface;
import com.GlobalProxyLancet;
import com.bytedance.dux.dialog.alert.DuxAlertDialog;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.openpush.DefaultIMOpenPushService;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.jvm.internal.ALambdaS618S0200000_42;
import kotlin.jvm.internal.ALambdaS979S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Ht, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20537415Ht extends AbstractC19823812aX<DuxAlertDialog> {
    public static final IMModuleTag b = IMModuleTag.DUOSHAN_PUSH;

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (C1865400yX9.LIZIZ(100)) {
            return true;
        }
        DefaultFlavorService.LIZIZ().LJJIIJ(context);
        return false;
    }

    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
    public final Object LIZLLL(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        PlatformAbility.LIZIZ.getGuidePopupWindow().LJ(true);
        DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(context.LIZ);
        duxAlertDialogBuilder.LJ(R.drawable.__res_0x7f0817e9);
        duxAlertDialogBuilder.title(R.string.__res_0x7f1126da);
        duxAlertDialogBuilder.message(R.string.__res_0x7f1126d9);
        duxAlertDialogBuilder.LJIILIIL(R.string.__res_0x7f1126d7, new ALambdaS618S0200000_42(this, context, 8));
        duxAlertDialogBuilder.LJIIIIZZ(R.string.__res_0x7f1126d8, new ALambdaS979S0100000_42(this, 44));
        duxAlertDialogBuilder.onDismiss(new DialogInterface.OnDismissListener() { // from class: X.15Hu
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                PlatformAbility.LIZIZ.getGuidePopupWindow().LJ(false);
            }
        });
        DuxAlertDialog duxAlertDialogBuild = duxAlertDialogBuilder.build();
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(duxAlertDialogBuild);
        IMKevaConfig.Companion.getClass();
        C1750190vXK.LIZ().setDuoshanNoticePushGuideDialogLastShownTime(System.currentTimeMillis());
        DefaultIMOpenPushService.LJIILIIL().LJIIJ("show", "ds_launch_popup");
        return duxAlertDialogBuild;
    }
}
