package X;

import android.view.LayoutInflater;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WZW, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WZW extends C0WZY implements C0XTK {
    @Override // X.C0WZY, X.InterfaceC828980WXd
    public final void updateSubTitle(String str) {
    }

    @Override // X.C0WZY, com.ss.android.ugc.aweme.sidebar.ui.base.ProfileBaseSideBarItemView
    public final void D1() {
        LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d2baf, this);
        setPadding(DuxUnitExtensionKt.dp2px(24), DuxUnitExtensionKt.dp2px(8), DuxUnitExtensionKt.dp2px(24), DuxUnitExtensionKt.dp2px(28));
        setLeftIconView((SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nxa));
        setTitleView((DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vz6));
        setDotView((DuxBadgeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.gax));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0WZW(C849860XFl sideBarContext) {
        super(sideBarContext, null, 0);
        Intrinsics.checkNotNullParameter(sideBarContext, "sideBarContext");
    }

    @Override // X.C0XTK
    public final void t(boolean z) {
        if (z) {
            SmartImageView leftIconView = getLeftIconView();
            if (leftIconView != null) {
                leftIconView.setVisibility(0);
                return;
            }
            return;
        }
        SmartImageView leftIconView2 = getLeftIconView();
        if (leftIconView2 == null) {
            return;
        }
        leftIconView2.setVisibility(8);
    }

    @Override // X.C0WZY, com.ss.android.ugc.aweme.sidebar.ui.base.ProfileBaseSideBarItemView, androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.ui.ProfileVerticalMoreItemView", "com_ss_android_ugc_aweme_sidebar_ui_ProfileVerticalMoreItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C0XTK
    public final void updateTitle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        DuxTextView titleView = getTitleView();
        if (titleView != null) {
            titleView.setText(title);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(title);
        sb.append("，按钮");
        setContentDescription(StringBuilderCache.release(sb));
    }
}
