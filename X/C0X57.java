package X;

import Y.ACListenerS53S0100000_16;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.infopanel.DuxInfoPanelView;
import com.bytedance.dux.infopanel.action.DuxInfoPanelDoubleBtnActionView;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.praise.IPraiseDialogController;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X57, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X57 {
    public final Context LIZ;
    public final boolean LIZIZ;
    public final IPraiseDialogController LIZJ;
    public DuxBasicPanel LIZLLL;

    public final void LIZ() {
        DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
        DuxInfoPanelView duxInfoPanelView = new DuxInfoPanelView(this.LIZ, 0);
        Context context = duxInfoPanelView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        DuxInfoPanelDoubleBtnActionView duxInfoPanelDoubleBtnActionView = new DuxInfoPanelDoubleBtnActionView(context, DuxInfoPanelDoubleBtnActionView.Style.PRIMARY_SECONDARY, false, 12);
        IPraiseDialogController iPraiseDialogController = this.LIZJ;
        Context context2 = duxInfoPanelDoubleBtnActionView.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        duxInfoPanelDoubleBtnActionView.configLeftBtn(iPraiseDialogController.LJII(context2), new ACListenerS53S0100000_16(this, 171));
        IPraiseDialogController iPraiseDialogController2 = this.LIZJ;
        Context context3 = duxInfoPanelDoubleBtnActionView.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        duxInfoPanelDoubleBtnActionView.configRightBtn(iPraiseDialogController2.LIZIZ(context3), new ACListenerS53S0100000_16(this, 172));
        duxInfoPanelView.setBottomActionView(duxInfoPanelDoubleBtnActionView, true);
        ImageView topBannerView = duxInfoPanelView.getTopBannerView();
        ViewGroup.LayoutParams layoutParams = topBannerView.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.width = -1;
            Context context4 = duxInfoPanelView.getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            marginLayoutParams.height = DuxUnitExtensionKt.LIZJ(context4) / 2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(topBannerView, marginLayoutParams);
            duxInfoPanelView.getTopBannerView().setImageResource(R.drawable.__res_0x7f084e48);
            IPraiseDialogController iPraiseDialogController3 = this.LIZJ;
            Context context5 = duxInfoPanelView.getContext();
            Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
            duxInfoPanelView.setTitle(iPraiseDialogController3.LIZLLL(context5));
            IPraiseDialogController iPraiseDialogController4 = this.LIZJ;
            Context context6 = duxInfoPanelView.getContext();
            Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
            duxInfoPanelView.setDesc(iPraiseDialogController4.LJI(context6));
            Context context7 = duxInfoPanelView.getContext();
            Intrinsics.checkNotNullExpressionValue(context7, "getContext(...)");
            C1109304Fk c1109304Fk = new C1109304Fk(context7);
            IPraiseDialogController iPraiseDialogController5 = this.LIZJ;
            Context context8 = c1109304Fk.getContext();
            Intrinsics.checkNotNullExpressionValue(context8, "getContext(...)");
            c1109304Fk.setEntranceText(iPraiseDialogController5.LJFF(context8));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c1109304Fk, new ACListenerS53S0100000_16(this, 173));
            DuxInfoPanelView.D1(duxInfoPanelView, c1109304Fk);
            builder.content(duxInfoPanelView);
            builder.allowHeaderFloating(true);
            builder.header(new BasicPanelDefaultHeader(this.LIZ, new ACListenerS53S0100000_16(this, 174), null, false, false, 28, null));
            this.LIZLLL = builder.build();
            this.LIZJ.LJIIJJI(this.LIZIZ);
            DuxBasicPanel duxBasicPanel = this.LIZLLL;
            if (duxBasicPanel != null) {
                Context context9 = this.LIZ;
                Intrinsics.checkNotNull(context9, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                duxBasicPanel.show(((FragmentActivity) context9).getSupportFragmentManager(), "");
                return;
            }
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    public C0X57(Context context, IPraiseDialogController controller) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.LIZ = context;
        this.LIZIZ = true;
        this.LIZJ = controller;
    }
}
