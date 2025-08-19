package X;

import Y.ACListenerS57S0100000_20;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sidebar.ui.base.ProfileBaseSideBarItemView;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WZZ, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WZZ extends ProfileBaseSideBarItemView implements InterfaceC828980WXd<C0XF7> {
    public C0XF7 g;
    public C829470WZa h;
    public View.OnClickListener i;
    public DuxTextView j;
    public DuxBadgeView k;
    public SmartImageView l;

    @Override // X.InterfaceC828980WXd
    public final void updateSubTitle(String str) {
    }

    public final DuxBadgeView getDotView() {
        return this.k;
    }

    public final SmartImageView getLeftIconView() {
        return this.l;
    }

    public final DuxTextView getTitleView() {
        return this.j;
    }

    @Override // X.InterfaceC828980WXd
    public View getBubbleAnchorView() {
        return C829000WXf.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.sidebar.ui.base.ProfileBaseSideBarItemView, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        FragmentActivity activity = getSContext().LIZ.getActivity();
        if (activity != null) {
            this.h = new C829470WZa(activity, getSContext().LIZJ);
        }
    }

    @Override // X.InterfaceC828980WXd
    public final AbstractC829770Wa4 LLJJJ() {
        Integer numValueOf;
        DuxBadgeView duxBadgeView = this.k;
        if (duxBadgeView != null && duxBadgeView.getVisibility() == 0) {
            DuxBadgeView duxBadgeView2 = this.k;
            if (duxBadgeView2 != null && (numValueOf = Integer.valueOf(duxBadgeView2.getMode())) != null) {
                if (numValueOf.intValue() == 1) {
                    return C829800Wa7.LIZ;
                }
                if (numValueOf.intValue() == 2) {
                    return C829790Wa6.LIZ;
                }
            }
            return C829780Wa5.LIZ;
        }
        return C829780Wa5.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.ui.base.ProfileBaseSideBarItemView
    public final void D1() {
        DuxTextView duxTextView;
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d2bab, this);
        this.j = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vz6);
        this.k = (DuxBadgeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gax);
        this.l = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nxa);
        if (LargeFontModeService.LIZ().isLargeFontMode() && (duxTextView = this.j) != null) {
            duxTextView.setTextSize(2, 11.0f);
        }
        setPadding(0, DuxUnitExtensionKt.dp2px(12), 0, DuxUnitExtensionKt.dp2px(12));
        setClipChildren(false);
        setClipToPadding(false);
    }

    public final void setDotView(DuxBadgeView duxBadgeView) {
        this.k = duxBadgeView;
    }

    public final void setLeftIconView(SmartImageView smartImageView) {
        this.l = smartImageView;
    }

    public final void setTitleView(DuxTextView duxTextView) {
        this.j = duxTextView;
    }

    @Override // X.InterfaceC828980WXd
    public final boolean LL(String subTitle) {
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        return false;
    }

    @Override // X.InterfaceC828980WXd
    public void setClickListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.i = listener;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0WZZ(C849860XFl sideBarContext) {
        Intrinsics.checkNotNullParameter(sideBarContext, "sideBarContext");
        Context contextRequireContext = sideBarContext.LIZ.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        super(sideBarContext, contextRequireContext, null, 0);
    }

    @Override // X.InterfaceC828980WXd
    public final void updateDotTip(boolean z) {
        if (z) {
            DuxBadgeView duxBadgeView = this.k;
            if (duxBadgeView != null) {
                duxBadgeView.setMode(1);
            }
            DuxBadgeView duxBadgeView2 = this.k;
            if (duxBadgeView2 != null) {
                duxBadgeView2.setVisibility(0);
                return;
            }
            return;
        }
        DuxBadgeView duxBadgeView3 = this.k;
        if (duxBadgeView3 == null) {
            return;
        }
        duxBadgeView3.hide();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.ui.base.ProfileBaseSideBarItemView, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.ui.ba.ProfileGridListCellView", "com_ss_android_ugc_aweme_sidebar_ui_base_ProfileGridListCellView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC828980WXd
    public final void updateData(C0XF7 c0xf7) {
        int i;
        C829430WYw c829430WYwLIZ;
        String strLIZIZ;
        C829430WYw c829430WYwLIZ2;
        String strLIZ;
        C0XF7 data = c0xf7;
        Intrinsics.checkNotNullParameter(data, "data");
        DuxTextView duxTextView = this.j;
        if (duxTextView != null) {
            duxTextView.setText(data.LIZLLL());
        }
        this.g = data;
        DuxTextView duxTextView2 = this.j;
        if (duxTextView2 != null) {
            duxTextView2.setText(data.LIZLLL());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(data.LIZLLL());
        sb.append("，按钮");
        setContentDescription(StringBuilderCache.release(sb));
        String str = "";
        if (getSContext().LIZIZ) {
            C0XF7 c0xf72 = this.g;
            if (c0xf72 != null && (c829430WYwLIZ2 = c0xf72.LIZ()) != null && (strLIZ = c829430WYwLIZ2.LIZ()) != null) {
                str = strLIZ;
            }
            setClickable(true);
            i = R.drawable.__res_0x7f082728;
        } else {
            C0XF7 c0xf73 = this.g;
            if (c0xf73 != null && (c829430WYwLIZ = c0xf73.LIZ()) != null && (strLIZIZ = c829430WYwLIZ.LIZIZ()) != null) {
                str = strLIZIZ;
            }
            setClickable(true);
            i = R.drawable.__res_0x7f0828d2;
        }
        SmartImageView smartImageView = this.l;
        if (smartImageView != null) {
            E1(new C829500WZd(i, smartImageView, getSContext().LIZJ, str));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS57S0100000_20(this, 181));
    }

    @Override // X.InterfaceC828980WXd
    public final void LJJLIIIJJIZ(Bundle bundle, String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        C829470WZa c829470WZa = this.h;
        if (c829470WZa != null) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(c829470WZa.LIZ, schema);
            smartRouteBuildRoute.withCallback(c829470WZa.LJ);
            if (bundle != null) {
                smartRouteBuildRoute.withParam(bundle);
            }
            smartRouteBuildRoute.open();
        }
    }

    @Override // X.InterfaceC828980WXd
    public final void LLI(int i, Integer num) {
        int iIntValue;
        if (i <= 0) {
            DuxBadgeView duxBadgeView = this.k;
            if (duxBadgeView != null) {
                duxBadgeView.hide();
                return;
            }
            return;
        }
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 99;
        }
        DuxBadgeView duxBadgeView2 = this.k;
        if (duxBadgeView2 != null) {
            if (i > iIntValue) {
                i = iIntValue;
            }
            duxBadgeView2.LJJIFFI(i);
        }
    }
}
