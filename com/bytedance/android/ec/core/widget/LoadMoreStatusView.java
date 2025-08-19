package com.bytedance.android.ec.core.widget;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncInflater;
import com.bytedance.android.ec.host.api.ui.IECStatusView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.loading.ECLoadMoreView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class LoadMoreStatusView extends FrameLayout implements IECStatusView {
    public static final Companion Companion = new Companion();
    public String a;
    public FrameLayout.LayoutParams b;
    public final FrameLayout.LayoutParams c;
    public int d;
    public int e;
    public Map<Integer, View> f;
    public int g;

    @Deprecated(message = "如无必要，不要传这个lottie文件名，默认会有加载更多的动画ECLoadMoreView")
    public static /* synthetic */ void getLottieFileName$annotations() {
    }

    @Deprecated(message = "如无必要，请使用默认的ECLoadMoreView")
    public static /* synthetic */ void getRepeatCount$annotations() {
    }

    @Deprecated(message = "如无必要，请使用默认的ECLoadMoreView")
    public static /* synthetic */ void getRepeatMode$annotations() {
    }

    public final FrameLayout.LayoutParams getLoadLayoutParams() {
        return this.b;
    }

    public final String getLottieFileName() {
        return this.a;
    }

    public final int getRepeatCount() {
        return this.e;
    }

    public final int getRepeatMode() {
        return this.d;
    }

    public final Map<Integer, View> getStatusViews() {
        return this.f;
    }

    @Override // com.bytedance.android.ec.host.api.ui.IECStatusView
    public void showECLoading() {
        setVisibility(0);
        setECStatus(0);
    }

    @Override // com.bytedance.android.ec.host.api.ui.IECStatusView
    public boolean isECReset() {
        if (this.g == -1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.ec.host.api.ui.IECStatusView
    public void showECEmpty() {
        setVisibility(0);
        setECStatus(1);
    }

    @Override // com.bytedance.android.ec.host.api.ui.IECStatusView
    public void showECError() {
        setVisibility(0);
        setECStatus(2);
    }

    @Override // com.bytedance.android.ec.host.api.ui.IECStatusView
    public void resetEC() {
        if (this.g == -1) {
            return;
        }
        setVisibility(8);
        View view = this.f.get(Integer.valueOf(this.g));
        if (view != null) {
            view.setVisibility(4);
        }
        this.g = -1;
    }

    public final void setStatusViews(Map<Integer, View> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.f = map;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LoadMoreStatusView(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.w.LoadMoreStatusView", "com_bytedance_android_ec_core_widget_LoadMoreStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.android.ec.host.api.ui.IECStatusView
    public void setECStatus(int i) {
        LottieAnimationView lottieAnimationView;
        View view;
        int i2 = this.g;
        if (i2 >= 0 && (view = this.f.get(Integer.valueOf(i2))) != null) {
            view.setVisibility(4);
        }
        View view2 = this.f.get(Integer.valueOf(i));
        if (view2 != null) {
            view2.setVisibility(0);
            this.g = i;
            if (i == 0 && this.a.length() > 0 && (lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ts__res_0x7f0a821f)) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(lottieAnimationView, this.b);
                lottieAnimationView.setVisibility(0);
                lottieAnimationView.setAnimation(this.a);
                lottieAnimationView.setRepeatMode(this.d);
                lottieAnimationView.setRepeatCount(this.e);
                lottieAnimationView.playAnimation();
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LoadMoreStatusView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.android.ec.host.api.ui.IECStatusView
    public void setEmptyViewAndErrorView(Context context, View view, View view2) {
        Intrinsics.checkNotNullParameter(context, "context");
        setViews(null, view, view2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadMoreStatusView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = "";
        this.b = new FrameLayout.LayoutParams(-2, -2);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.gravity = 17;
        this.c = layoutParams;
        this.d = 1;
        this.e = -1;
        this.f = new LinkedHashMap();
        this.g = -1;
        setViews(null, null, null);
    }

    public final void setViews(View view, View view2, View view3) {
        boolean z;
        View view4 = view;
        this.f.clear();
        Map<Integer, View> map = this.f;
        if (view4 == null) {
            if (this.a.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                view4 = new ECLoadMoreView(context, null, 0, 6, null);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view4, this.c);
                view4.setVisibility(0);
            } else {
                ShoppingAsyncInflater.Companion companion = ShoppingAsyncInflater.Companion;
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                view4 = companion.get(context2).getView(R.layout.__res_0x7f0d3478, this, false);
                LottieAnimationView lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.ts__res_0x7f0a821f);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(lottieAnimationView, this.b);
                lottieAnimationView.setVisibility(0);
                lottieAnimationView.setAnimation(this.a);
                lottieAnimationView.setRepeatMode(this.d);
                lottieAnimationView.setRepeatCount(this.e);
                lottieAnimationView.playAnimation();
            }
        }
        map.put(0, view4);
        this.f.put(1, view2);
        this.f.put(2, view3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        Iterator<Integer> it = this.f.keySet().iterator();
        while (it.hasNext()) {
            View view5 = this.f.get(Integer.valueOf(it.next().intValue()));
            if (view5 != null) {
                view5.setVisibility(4);
                addView(view5);
            }
        }
    }

    public static final class Companion {
        public static LoadMoreStatusView createLoadMoreStatusView$default(Companion companion, Context context, String lottieFileName, FrameLayout.LayoutParams loadLayoutParams, int i, int i2, int i3, Object obj) {
            if ((i3 & 8) != 0) {
                i = 1;
            }
            if ((i3 & 16) != 0) {
                i2 = -1;
            }
            companion.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(lottieFileName, "lottieFileName");
            Intrinsics.checkNotNullParameter(loadLayoutParams, "loadLayoutParams");
            LoadMoreStatusView loadMoreStatusView = new LoadMoreStatusView(context, null, 0);
            loadMoreStatusView.a = lottieFileName;
            loadMoreStatusView.b = loadLayoutParams;
            loadMoreStatusView.d = i;
            loadMoreStatusView.e = i2;
            return loadMoreStatusView;
        }
    }
}
