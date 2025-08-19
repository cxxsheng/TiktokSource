package X;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.commercialize.search.service.CommercialFlowFeedService;
import com.ss.android.ugc.aweme.common.widget.DiggLayout;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogConfig;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.services.BusinessComponentServiceUtils;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xzt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C871260Xzt implements InterfaceC871300Xzx {
    public final DiggLayout LIZ;
    public C871270Xzu LIZIZ;
    public C872770Y5o LIZJ;

    public C871260Xzt(DiggLayout diggLayout) {
        this.LIZ = diggLayout;
    }

    @Override // X.InterfaceC871300Xzx
    public final void LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // X.InterfaceC871300Xzx
    public final void LIZIZ(View view) {
        Context context;
        Aweme aweme;
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        C871270Xzu c871270Xzu = this.LIZIZ;
        if (c871270Xzu == null || (context = c871270Xzu.LIZ) == null || !PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            return;
        }
        if (ComplianceServiceProvider.businessService().isGuestMode()) {
            ComplianceServiceProvider.businessService().showExitGuestModeDialog(context);
            return;
        }
        C871270Xzu c871270Xzu2 = this.LIZIZ;
        if (c871270Xzu2 != null) {
            aweme = c871270Xzu2.LIZIZ;
            str = c871270Xzu2.LIZJ;
            if (str == null) {
            }
            if (aweme == null && aweme.isAwemeFromXiGua()) {
                return;
            }
            LongPressDialogConfig.Builder builder = new LongPressDialogConfig.Builder();
            builder.LIZJ(aweme);
            builder.LJII(str);
            builder.LIZ("search_result_all_cover");
            Dialog dialogNewOptionsDialog = BusinessComponentServiceUtils.newOptionsDialog(context, new LongPressDialogConfig(builder));
            Intrinsics.checkNotNullExpressionValue(dialogNewOptionsDialog, "newOptionsDialog(...)");
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialogNewOptionsDialog);
        }
        aweme = null;
        str = "";
        if (aweme == null) {
        }
        LongPressDialogConfig.Builder builder2 = new LongPressDialogConfig.Builder();
        builder2.LIZJ(aweme);
        builder2.LJII(str);
        builder2.LIZ("search_result_all_cover");
        Dialog dialogNewOptionsDialog2 = BusinessComponentServiceUtils.newOptionsDialog(context, new LongPressDialogConfig(builder2));
        Intrinsics.checkNotNullExpressionValue(dialogNewOptionsDialog2, "newOptionsDialog(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialogNewOptionsDialog2);
    }

    @Override // X.InterfaceC871300Xzx
    public final void LIZJ(float f, float f2, View view) {
        Aweme aweme;
        String str;
        DiggLayout diggLayout;
        long progress;
        InterfaceC871320Xzz interfaceC871320Xzz;
        Intrinsics.checkNotNullParameter(view, "view");
        C871270Xzu c871270Xzu = this.LIZIZ;
        if (c871270Xzu != null && (aweme = c871270Xzu.LIZIZ) != null && aweme.getStatus() != null) {
            C871270Xzu c871270Xzu2 = this.LIZIZ;
            if (c871270Xzu2 == null || (str = c871270Xzu2.LIZJ) == null) {
                str = "";
            }
            if (!AccountProxyService.userService().isLogin()) {
                String aid = aweme.getAid();
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                C0VSS c0vss = new C0VSS();
                c0vss.LIZ.putString("group_id", aid);
                c0vss.LIZ.putString("log_pb", C16EO.LJIJ(aid));
                AccountProxyService.showLogin(currentActivity, str, "click_like", c0vss.LIZ);
                return;
            }
            C890720YqB c890720YqBLJIIJJI = CommercialFlowFeedService.LIZ().LJIIJJI();
            if (c890720YqBLJIIJJI != null) {
                c890720YqBLJIIJJI.LJFF(aweme.getAid());
            }
            C872770Y5o c872770Y5o = this.LIZJ;
            if (c872770Y5o != null) {
                C871270Xzu c871270Xzu3 = this.LIZIZ;
                if (c871270Xzu3 != null && (interfaceC871320Xzz = c871270Xzu3.LJFF) != null) {
                    progress = interfaceC871320Xzz.getProgress();
                } else {
                    progress = 0;
                }
                c872770Y5o.LJIIIIZZ(progress, aweme);
            }
            if (!PrivacyPermissionService.LIZIZ.LIZ(aweme) && (diggLayout = this.LIZ) != null) {
                diggLayout.LIZIZ(f, f2);
            }
        }
    }
}
