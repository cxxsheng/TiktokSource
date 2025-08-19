package X;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.cardview.widget.CardView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1Cn6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public abstract class AbstractC2244971Cn6 extends FrameLayout implements InterfaceC2245031CnC {
    public final InterfaceC2245011CnA a;
    public C2244961Cn5 b;
    public C0QNA c;

    public abstract void LJIIJ();

    public abstract void LJIIJJI();

    public abstract void LJIIL();

    public abstract boolean LJIILIIL();

    public abstract CardView getMCardView();

    public abstract ImageView getMCloseBtn();

    public abstract String getMEnterFrom();

    public abstract View getMNegativeBtn();

    public abstract View getMPositiveBtn();

    public abstract String getMTag();

    public final C0QNA getCardContext() {
        return this.c;
    }

    public final InterfaceC2245011CnA getMHelper() {
        return this.a;
    }

    public C2244961Cn5 getMUIParam() {
        return this.b;
    }

    private final int getBottomTabHeight() {
        return (int) UIUtils.dip2Px(getContext(), 58.0f);
    }

    private final int getPassBtnHeight() {
        return (int) UIUtils.dip2Px(getContext(), 44.0f);
    }

    private final int getStatusBarHeight() {
        return StatusBarUtils.getStatusBarHeight(getContext());
    }

    private final int getBottomSpaceHeight() {
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        View viewFindViewById = ((Activity) context).findViewById(R.id.bottom_space);
        if (viewFindViewById != null) {
            return viewFindViewById.getMeasuredHeight();
        }
        return 0;
    }

    private final int getBtnBottomMargin() {
        if (this.a.LIZLLL()) {
            if (getMUIParam().LIZJ) {
                return 34;
            }
            return 73;
        }
        return 20;
    }

    private final int getTitleBarContainerHeight() {
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        View viewFindViewById = ((Activity) context).findViewById(R.id._2au_res_0x7f0ab82b);
        if (viewFindViewById != null) {
            return viewFindViewById.getMeasuredHeight();
        }
        return 0;
    }

    private final int getTopSpaceHeight() {
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
        View viewFindViewById = ((Activity) context).findViewById(R.id._00y_res_0x7f0aafb6);
        if (viewFindViewById != null) {
            return viewFindViewById.getMeasuredHeight();
        }
        return 0;
    }

    public void LJIIIZ() {
        LJII(getMNegativeBtn());
        LJII(getMPositiveBtn());
        LJIIIIZZ();
    }

    private final int getA() {
        int topSpaceHeight = getTopSpaceHeight();
        int bottomSpaceHeight = getBottomSpaceHeight();
        int titleBarContainerHeight = getTitleBarContainerHeight();
        int statusBarHeight = getStatusBarHeight();
        int bottomTabHeight = getBottomTabHeight();
        int iDip2Px = (int) UIUtils.dip2Px(getContext(), getBtnBottomMargin());
        int pagerViewMeasureHeight = this.a.getPagerViewMeasureHeight();
        if (pagerViewMeasureHeight == 0) {
            pagerViewMeasureHeight = UIUtils.getScreenHeight(getContext()) - bottomSpaceHeight;
        }
        int passBtnHeight = (((pagerViewMeasureHeight - iDip2Px) - getPassBtnHeight()) - getMUIParam().LIZ()) - titleBarContainerHeight;
        if (topSpaceHeight == 0 || bottomSpaceHeight == 0 || titleBarContainerHeight == 0) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("top_space_height", topSpaceHeight);
            eventMapBuilderNewBuilder.appendParam("bottom_space_height", bottomSpaceHeight);
            eventMapBuilderNewBuilder.appendParam("title_bar_height", titleBarContainerHeight);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_rec_pass_btn_height_0", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.feed.greet.AbsFeedCardView", "com.ss.android.ugc.aweme.im.sdk.feed.greet.AbsFeedCardView", "getA", "()I", "0");
            if (topSpaceHeight == 0) {
                passBtnHeight -= statusBarHeight;
            }
            if (bottomSpaceHeight == 0) {
                passBtnHeight -= bottomTabHeight;
            }
        }
        return passBtnHeight / 2;
    }

    public final void LJIIIIZZ() {
        CardView mCardView = getMCardView();
        ViewGroup.LayoutParams layoutParams = mCardView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = getLargeCardTopMargin();
        mCardView.getLayoutParams().height = getMUIParam().LIZ();
        if (getMUIParam().LIZJ) {
            mCardView.getLayoutParams().width = (int) (getMUIParam().LIZ() * 0.75d);
        }
        mCardView.requestLayout();
    }

    public int getLargeCardTopMargin() {
        int statusBarHeight;
        int a = getA();
        int titleBarContainerHeight = getTitleBarContainerHeight();
        int i = a + titleBarContainerHeight;
        int topSpaceHeight = getTopSpaceHeight();
        if (topSpaceHeight == 0) {
            statusBarHeight = getStatusBarHeight();
            i += statusBarHeight;
        } else {
            statusBarHeight = 0;
        }
        String mTag = getMTag();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("method=getLargeCardTopMargin(), a=");
        sb.append(a);
        sb.append(", titleBarContainerHeight=");
        sb.append(titleBarContainerHeight);
        sb.append(", topSpaceHeight=");
        sb.append(topSpaceHeight);
        sb.append(", statusBarHeight=");
        sb.append(statusBarHeight);
        sb.append(", result=");
        sb.append(i);
        CrashlyticsWrapper.log(mTag, StringBuilderCache.release(sb));
        return i;
    }

    public final void setCardContext(C0QNA c0qna) {
        this.c = c0qna;
    }

    @Override // X.InterfaceC2245031CnC
    public void setContext(C0QNA context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = context;
    }

    public void setMUIParam(C2244961Cn5 c2244961Cn5) {
        Intrinsics.checkNotNullParameter(c2244961Cn5, "<set-?>");
        this.b = c2244961Cn5;
    }

    @Override // X.InterfaceC2245031CnC
    public void LIZ(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        setMUIParam(new C2244961Cn5(context));
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.1Cn8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJIIIZ();
            }
        });
    }

    public final void LJII(View btn) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(btn, "btn");
        ViewGroup.LayoutParams layoutParams = btn.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.topMargin = UnitUtils.dp2px(getMUIParam().LIZLLL);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(btn, marginLayoutParams);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.f.gre.AbsFeedCardView", "com_ss_android_ugc_aweme_im_sdk_feed_greet_AbsFeedCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC2244971Cn6(Context context, InterfaceC2245011CnA mHelper) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mHelper, "mHelper");
        this.a = mHelper;
        setImportantForAccessibility(2);
        this.b = new C2244961Cn5(context);
    }
}
