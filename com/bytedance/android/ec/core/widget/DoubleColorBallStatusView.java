package com.bytedance.android.ec.core.widget;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.loading.ECDuxLoadingAnimationView;
import com.bytedance.android.ui.ec.widget.loading.ECLoadingConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class DoubleColorBallStatusView extends FrameLayout {
    public Map<Integer, View> a;
    public int b;

    public final Map<Integer, View> getStatusViews() {
        return this.a;
    }

    public final void showLoading() {
        setVisibility(0);
        setECStatus(0);
    }

    public final void reset() {
        if (this.b == -1) {
            return;
        }
        setVisibility(8);
        View view = this.a.get(Integer.valueOf(this.b));
        if (view != null) {
            view.setVisibility(4);
        }
        this.b = -1;
    }

    public final void setStatusViews(Map<Integer, View> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.a = map;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DoubleColorBallStatusView(Context context) {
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.w.DoubleColorBallStatusView", "com_bytedance_android_ec_core_widget_DoubleColorBallStatusView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setECStatus(int i) {
        ECDuxLoadingAnimationView eCDuxLoadingAnimationView;
        View view;
        int i2 = this.b;
        if (i2 >= 0 && (view = this.a.get(Integer.valueOf(i2))) != null) {
            view.setVisibility(4);
        }
        View view2 = this.a.get(Integer.valueOf(i));
        if (view2 != null) {
            view2.setVisibility(0);
            this.b = i;
            if (i == 0 && (eCDuxLoadingAnimationView = (ECDuxLoadingAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.x_l_res_0x7f0a9e8d)) != null && (!eCDuxLoadingAnimationView.isAnimating())) {
                eCDuxLoadingAnimationView.startAnimate();
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DoubleColorBallStatusView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DoubleColorBallStatusView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.a = linkedHashMap;
        this.b = -1;
        linkedHashMap.clear();
        Map<Integer, View> map = this.a;
        ECLoadingConfig eCLoadingConfig = ECLoadingConfig.INSTANCE;
        if (!eCLoadingConfig.isDecided()) {
            eCLoadingConfig.decideUsePersistentCache(ECSettingKeys.getEC_LOADING_PERSISTENT_CACHE());
        }
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        View viewInflate = PluginResourcesKt.inflate(context2, R.layout.__res_0x7f0d3466, this, false);
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        if (eCAppInfoService.isAweme()) {
            ((ECDuxLoadingAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.x_l_res_0x7f0a9e8d)).setVisibility(0);
        } else if (eCAppInfoService.isSaas()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.x_4_res_0x7f0a9e50).setVisibility(0);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.x_e);
            RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
            rotateAnimation.setInterpolator(new LinearInterpolator());
            rotateAnimation.setDuration(1000L);
            rotateAnimation.setRepeatCount(-1);
            rotateAnimation.setFillAfter(true);
            rotateAnimation.setStartOffset(0L);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.startAnimation(rotateAnimation);
        }
        map.put(0, viewInflate);
        this.a.put(1, null);
        this.a.put(2, null);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        Iterator<Integer> it = this.a.keySet().iterator();
        while (it.hasNext()) {
            View view = this.a.get(Integer.valueOf(it.next().intValue()));
            if (view != null) {
                view.setVisibility(4);
                addView(view);
            }
        }
    }
}
