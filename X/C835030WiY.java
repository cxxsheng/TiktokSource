package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg.EasterEggAnimationDialog;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WiY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C835030WiY {
    public static void LIZ(Context context, Function0 confirmAction) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(confirmAction, "confirmAction");
        if (EasterEggAnimationDialog.likeEggDialogCount.get() > 0) {
            ALogger.d("EasterEggAnimationDialog", "showing not allowed, skip launch.");
            return;
        }
        ALogger.d("EasterEggAnimationDialog", "start launch");
        EasterEggAnimationDialog easterEggAnimationDialog = new EasterEggAnimationDialog(context);
        easterEggAnimationDialog.setMConfirmAction(confirmAction);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(easterEggAnimationDialog);
    }
}
