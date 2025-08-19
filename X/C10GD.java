package X;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.favorites.folder.ui.MaintainFavoritesFolderDialog;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS451S0000000_38;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10GD, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10GD extends C10GH {
    public static final C10GD LJFF = new C10GD();
    public static C10GH LJI = C10IC.LJFF;
    public static Function0<Unit> LJII;

    @Override // X.C10GH
    public final C10GH LIZLLL() {
        return LJI;
    }

    @Override // X.C10GH
    public final void LJ() {
        Activity activityLIZ = C10GH.LIZ();
        if (activityLIZ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new MaintainFavoritesFolderDialog(activityLIZ, AFLambdaS451S0000000_38.get$arr$(3)));
        }
    }

    @Override // X.C10GH
    public final void LJII(C10GH c10gh) {
        Intrinsics.checkNotNullParameter(c10gh, "<set-?>");
        LJI = c10gh;
    }
}
