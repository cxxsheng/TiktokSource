package com.bytedance.android.ec.core.gallery2;

import X.C0XNL;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ui.ec.widget.photodraweeview.IIndicatorView;
import com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionPagerAdapter;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class TitleIndicator extends AppCompatTextView implements IIndicatorView {
    public List<String> a;
    public int b;

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.IIndicatorView
    public final void onDataChanged(TransitionPagerAdapter<?> adapter) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
    public final void onTransitionChanged(int i, float f) {
    }

    public final int getCurrentPos() {
        return this.b;
    }

    public final List<String> getData() {
        return this.a;
    }

    public final void LJIJJ() {
        String str;
        List<String> list = this.a;
        if (list != null && !list.isEmpty()) {
            setVisibility(0);
            List<String> list2 = this.a;
            if (list2 != null) {
                str = (String) CollectionsKt___CollectionsKt.getOrNull(list2, this.b);
            } else {
                str = null;
            }
            setText(str);
            return;
        }
        setVisibility(8);
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.IIndicatorView
    public final void onPageSelected(int i) {
        setCurrentPos(i);
    }

    public final void setCurrentPos(int i) {
        this.b = i;
        LJIJJ();
    }

    public final void setData(List<String> list) {
        this.a = list;
        LJIJJ();
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
    public final void onTransitionBegin(int i) {
        if (i != 0 && i != 3) {
            return;
        }
        setVisibility(8);
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.transition.TransitionListener
    public final void onTransitionEnd(int i) {
        List<String> list;
        if ((i != 0 && i != 1) || (list = this.a) == null || list.isEmpty()) {
            return;
        }
        setVisibility(0);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.gallery2.TitleIndicator", "com_bytedance_android_ec_core_gallery2_TitleIndicator_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.IIndicatorView
    public final void onAttach(int i, TransitionPagerAdapter<?> transitionPagerAdapter) {
        IIndicatorView.DefaultImpls.onAttach(this, i, transitionPagerAdapter);
    }

    @Override // com.bytedance.android.ui.ec.widget.photodraweeview.IIndicatorView
    public final void onDetach(int i, TransitionPagerAdapter<?> transitionPagerAdapter) {
        IIndicatorView.DefaultImpls.onDetach(this, i, transitionPagerAdapter);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TitleIndicator(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setTextSize(17.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        setPadding(DimensUtilKt.getDp(10), 0, DimensUtilKt.getDp(10), 0);
        layoutParams.bottomMargin = DimensUtilKt.getDp(16);
        layoutParams.leftMargin = DimensUtilKt.getDp(60);
        layoutParams.rightMargin = DimensUtilKt.getDp(60);
        layoutParams.gravity = 81;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
        setMaxHeight(DimensUtilKt.getDp(106));
        setEllipsize(TextUtils.TruncateAt.END);
        setTextColor(-1);
        setBackgroundResource(R.drawable.__res_0x7f085a68);
    }
}
