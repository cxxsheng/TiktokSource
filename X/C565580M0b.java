package X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.vacant.DuxVacantView;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.bytedance.ies.dmt.ui.widget.IScreenSizeView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0M0b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C565580M0b extends FrameLayout implements IScreenSizeView {
    public final View a;
    public final DuxVacantView b;
    public boolean c;
    public int d;
    public final ViewOnLayoutChangeListenerC565590M0c e;
    public View f;

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        View view = this.f;
        if (view != null) {
            view.addOnLayoutChangeListener(this.e);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        View view = this.f;
        if (view != null) {
            view.removeOnLayoutChangeListener(this.e);
        }
    }

    public final void LIZ() {
        FrameLayout.LayoutParams layoutParams;
        if (!this.c) {
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = this.a.getLayoutParams();
        if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
            int screenHeight = (int) (((ScreenUtils.getScreenHeight(getContext()) - this.d) * 0.3f) + 0.5d);
            layoutParams.gravity = 49;
            layoutParams.topMargin = screenHeight;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("adjustTopMargin called， marginTop：");
            sb.append(screenHeight);
            C932530aGW.LJ("LiveSubMultiTabEmptyLayout", StringBuilderCache.release(sb));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a, layoutParams);
        }
    }

    public void setLayoutChangeContainer(View view) {
        this.f = view;
    }

    public final void setRetryClickListener(View.OnClickListener onClickListener) {
        if (onClickListener != null) {
            this.b.setOnGuideBtnClickListener(onClickListener);
        }
    }

    @Override // com.bytedance.ies.dmt.ui.widget.IScreenSizeView
    public void setUseScreenHeight(int i) {
        this.c = true;
        this.d = i;
        LIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0M0c] */
    public C565580M0b(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = new View.OnLayoutChangeListener() { // from class: X.0M0c
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                C932530aGW.LJ("LiveSubMultiTabEmptyLayout", "onLayoutChange called");
                this.a.LIZ();
            }
        };
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d227c, this, true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.o_c_res_0x7f0a65f6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.o_d_res_0x7f0a65f7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (DuxVacantView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xt.new10.com175.LiveSubMultiTabEmptyLayout", "com_ss_android_ugc_aweme_xtab_newtab_commonui_LiveSubMultiTabEmptyLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(int i) {
        if (i != 1) {
            if (i == 2) {
                DuxVacantView duxVacantView = this.b;
                duxVacantView.setTitle("网络错误");
                duxVacantView.setDesc("请检查网络连接后重试");
                duxVacantView.setStatusImage(ContextCompat.getDrawable(duxVacantView.getContext(), R.drawable.__res_0x7f084396));
                duxVacantView.setStatusImageSize(DuxVacantView.StatusImageSize.STANDARD);
                duxVacantView.disableAutoFitImageSize();
                duxVacantView.getTitleView().setTextSize(1, 17.0f);
                duxVacantView.getTitleView().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxVacantView.getContext(), R.color.__res_0x7f0611f3));
                duxVacantView.getDescView().setTextSize(1, 14.0f);
                duxVacantView.getDescView().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxVacantView.getContext(), R.color.__res_0x7f0611f2));
                ViewExKt.LIZJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), duxVacantView.getTitleView());
                ViewExKt.LIZJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), duxVacantView.getDescView());
                DuxButton btnView = duxVacantView.getBtnView();
                ViewExtensionsKt.LJIIIIZZ(btnView);
                ViewGroup.LayoutParams layoutParams = btnView.getLayoutParams();
                layoutParams.width = DuxUnitExtensionKt.dp2px(165);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(btnView, layoutParams);
                btnView.setBackgroundTintList(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(btnView.getContext(), R.color.__res_0x7f060078)));
                btnView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(btnView.getContext(), R.color.__res_0x7f060095));
                btnView.setText("点击重试");
                ViewExtensionsKt.makeGone(duxVacantView.getSolutionEntranceView());
                return;
            }
            return;
        }
        DuxVacantView duxVacantView2 = this.b;
        duxVacantView2.setTitle("内容为空");
        duxVacantView2.setDesc("暂无更多内容");
        duxVacantView2.setStatusImage(ContextCompat.getDrawable(duxVacantView2.getContext(), R.drawable.__res_0x7f084395));
        duxVacantView2.setStatusImageSize(DuxVacantView.StatusImageSize.STANDARD);
        duxVacantView2.disableAutoFitImageSize();
        duxVacantView2.getTitleView().setTextSize(1, 17.0f);
        duxVacantView2.getTitleView().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxVacantView2.getContext(), R.color.__res_0x7f0611f3));
        duxVacantView2.getDescView().setTextSize(1, 14.0f);
        duxVacantView2.getDescView().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxVacantView2.getContext(), R.color.__res_0x7f0611f2));
        ViewExKt.LIZJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), duxVacantView2.getTitleView());
        ViewExKt.LIZJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), duxVacantView2.getDescView());
        ViewExtensionsKt.makeGone(duxVacantView2.getBtnView());
        ViewExtensionsKt.makeGone(duxVacantView2.getSolutionEntranceView());
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        LIZ();
    }
}
