package com.alibaba.android.vlayout.graduallyrender;

import X.C0XNL;
import android.content.Context;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.alibaba.android.vlayout.VLayoutALogger;
import com.alibaba.android.vlayout.graduallyrender.GraduallyRenderComponentLayoutParams;
import com.bytedance.android.replay.ReplayContext;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public class LinearGraduallyRenderLayout extends ViewGroup implements GraduallyRenderCard {
    public MeasureInfo measureInfo;
    public GraduallyRenderPipeline renderPipeline;
    public boolean shouldGraduallyRender;

    public static /* synthetic */ void getRenderState$annotations() {
    }

    @Override // com.alibaba.android.vlayout.graduallyrender.GraduallyRenderCard
    public void clearMeasureInfo() {
        this.measureInfo = null;
    }

    public boolean com_alibaba_android_vlayout_graduallyrender_LinearGraduallyRenderLayout__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_alibaba_android_vlayout_graduallyrender_LinearGraduallyRenderLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.alibaba.android.vlayout.graduallyrender.GraduallyRenderCard
    public boolean getShouldGraduallyRender() {
        return this.shouldGraduallyRender;
    }

    @Override // com.alibaba.android.vlayout.graduallyrender.GraduallyRenderCard
    public int getGraduallyLayoutDirection() {
        return this.renderPipeline.getLayoutDirection();
    }

    @Override // com.alibaba.android.vlayout.graduallyrender.GraduallyRenderCard
    public int getRenderState() {
        return this.renderPipeline.getRenderState();
    }

    @Override // com.alibaba.android.vlayout.graduallyrender.GraduallyRenderCard
    public void recycleViews() {
        this.renderPipeline.reset();
        setMeasuredDimension(0, 0);
    }

    @Override // com.alibaba.android.vlayout.graduallyrender.GraduallyRenderCard
    public int getClipScrollSpaceToGraduallyLayoutDirection() {
        if (getRenderState() != 1) {
            return 0;
        }
        if (getGraduallyLayoutDirection() == 1) {
            return getTotalSpaceToBottom();
        }
        return getTotalSpaceToTop();
    }

    private final int getTotalSpaceToBottom() {
        View view;
        int height;
        View view2 = this;
        int i = 0;
        while (!(view2 instanceof RecyclerView)) {
            Object parent = view2.getParent();
            if (!(parent instanceof View) || (view = (View) parent) == null) {
                break;
            }
            if (!(view instanceof RecyclerView)) {
                height = view.getHeight() - view2.getBottom();
            } else {
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                height = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
            }
            i += height;
            view2 = view;
        }
        return Math.max(i, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [android.view.View] */
    private final int getTotalSpaceToTop() {
        ?? r2;
        int top;
        LinearGraduallyRenderLayout linearGraduallyRenderLayout = this;
        int i = 0;
        while (!(linearGraduallyRenderLayout instanceof RecyclerView)) {
            Object parent = linearGraduallyRenderLayout.getParent();
            if (!(parent instanceof View) || (r2 = (View) parent) == 0) {
                break;
            }
            if (!(r2 instanceof RecyclerView)) {
                top = linearGraduallyRenderLayout.getTop();
            } else {
                ViewGroup.LayoutParams layoutParams = linearGraduallyRenderLayout.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                top = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
            }
            i += top;
            linearGraduallyRenderLayout = r2;
        }
        return Math.max(i, 0);
    }

    @Override // com.alibaba.android.vlayout.graduallyrender.GraduallyRenderCard
    public void detachAndScrapAttachedViews() {
        boolean z;
        int childCount = getChildCount();
        if (getGraduallyLayoutDirection() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            for (int i = childCount - 1; -1 < i; i--) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
                GraduallyRenderComponentLayoutParams.Companion companion = GraduallyRenderComponentLayoutParams.Companion;
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                companion.getGraduallyRenderComponentLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt).addFlags(256);
            }
        } else {
            for (int i2 = 0; i2 < childCount; i2++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i2);
                GraduallyRenderComponentLayoutParams.Companion companion2 = GraduallyRenderComponentLayoutParams.Companion;
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2);
                companion2.getGraduallyRenderComponentLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2).addFlags(256);
            }
        }
        detachAllViewsFromParent();
        this.renderPipeline.tmpDetach();
        setMeasuredDimension(0, 0);
    }

    @Override // com.alibaba.android.vlayout.graduallyrender.GraduallyRenderCard
    public void setMeasureInfo(MeasureInfo measureInfo) {
        this.measureInfo = measureInfo;
    }

    @Override // com.alibaba.android.vlayout.graduallyrender.GraduallyRenderCard
    public void setShouldGraduallyRender(boolean z) {
        this.shouldGraduallyRender = z;
    }

    @Override // com.alibaba.android.vlayout.graduallyrender.GraduallyRenderCard
    public void startRender(int i) {
        this.renderPipeline.start(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinearGraduallyRenderLayout(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.renderPipeline = new GraduallyRenderPipeline(this);
    }

    public final void attachComponent(GraduallyRenderComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        this.renderPipeline.registerComponent(component);
    }

    public final void removeDetachedView(View child) {
        Intrinsics.checkNotNullParameter(child, "child");
        GraduallyRenderComponentLayoutParams graduallyRenderComponentLayoutParams = GraduallyRenderComponentLayoutParams.Companion.getGraduallyRenderComponentLayoutParams(child);
        if (graduallyRenderComponentLayoutParams.isTmpDetached()) {
            removeDetachedView(child, false);
            graduallyRenderComponentLayoutParams.clearTmpDetachFlag();
        }
    }

    private final void addViewInternal(View view, int i) {
        GraduallyRenderComponentLayoutParams graduallyRenderComponentLayoutParams = GraduallyRenderComponentLayoutParams.Companion.getGraduallyRenderComponentLayoutParams(view);
        if (graduallyRenderComponentLayoutParams.isTmpDetached()) {
            graduallyRenderComponentLayoutParams.clearTmpDetachFlag();
            attachViewToParent(view, i, graduallyRenderComponentLayoutParams);
        } else {
            addView(view, i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinearGraduallyRenderLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.renderPipeline = new GraduallyRenderPipeline(this);
    }

    public static boolean com_alibaba_android_vlayout_graduallyrender_LinearGraduallyRenderLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(LinearGraduallyRenderLayout linearGraduallyRenderLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(linearGraduallyRenderLayout.com_alibaba_android_vlayout_graduallyrender_LinearGraduallyRenderLayout__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, linearGraduallyRenderLayout);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.alibaba.android.vlayout.graduallyrender.GraduallyRenderCard
    public void doPreRender(int i, int i2) {
        this.renderPipeline.startPreRender(i);
        MeasureInfo measureInfo = new MeasureInfo();
        measureInfo.available = UserPublishActiveness.INVALID_VALUE;
        setMeasureInfo(measureInfo);
        measure(View.MeasureSpec.makeMeasureSpec(i2, 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
        clearMeasureInfo();
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        boolean z;
        int i3;
        int i4;
        int i5;
        int paddingBottom;
        int paddingTop;
        int i6;
        int i7;
        View viewTryGetView;
        int i8;
        boolean z2 = false;
        if (getRenderState() == 3) {
            z = true;
        } else {
            z = false;
        }
        int childCount = getChildCount();
        int renderState = getRenderState();
        int childCount2 = getChildCount();
        int iCombineMeasuredStates = 0;
        int i9 = 0;
        int iMax = 0;
        int measuredHeight = 0;
        while (i9 < childCount2) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i9);
            GraduallyRenderComponentLayoutParams.Companion companion = GraduallyRenderComponentLayoutParams.Companion;
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
            GraduallyRenderComponentLayoutParams graduallyRenderComponentLayoutParams = companion.getGraduallyRenderComponentLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
            if (!Intrinsics.areEqual(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams(), graduallyRenderComponentLayoutParams)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, graduallyRenderComponentLayoutParams);
            }
            measureChildWithMargins(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, i, 0, View.MeasureSpec.makeMeasureSpec(z2 ? 1 : 0, z2 ? 1 : 0), 0);
            iCombineMeasuredStates = ViewGroup.combineMeasuredStates(iCombineMeasuredStates, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredState());
            iMax = Math.max(iMax, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) graduallyRenderComponentLayoutParams).leftMargin + ((ViewGroup.MarginLayoutParams) graduallyRenderComponentLayoutParams).rightMargin);
            measuredHeight += viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) graduallyRenderComponentLayoutParams).topMargin + ((ViewGroup.MarginLayoutParams) graduallyRenderComponentLayoutParams).bottomMargin;
            i9++;
            z2 = false;
        }
        if (getGraduallyLayoutDirection() == 1) {
            z2 = true;
        }
        int i10 = 2;
        int i11 = 8;
        Object obj = null;
        if (getRenderState() == -2) {
            int measuredHeight2 = measuredHeight;
            while (!this.renderPipeline.isEmpty()) {
                if (getShouldGraduallyRender()) {
                    GraduallyRenderComponent graduallyRenderComponentPeekNext = this.renderPipeline.peekNext();
                    if (graduallyRenderComponentPeekNext != null && (viewTryGetView = graduallyRenderComponentPeekNext.tryGetView()) != null) {
                        GraduallyRenderComponentLayoutParams graduallyRenderComponentLayoutParams2 = GraduallyRenderComponentLayoutParams.Companion.getGraduallyRenderComponentLayoutParams(viewTryGetView);
                        if (!Intrinsics.areEqual(viewTryGetView.getLayoutParams(), graduallyRenderComponentLayoutParams2)) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewTryGetView, graduallyRenderComponentLayoutParams2);
                        }
                        if (!graduallyRenderComponentLayoutParams2.isTmpDetached()) {
                            break;
                        }
                        this.renderPipeline.pollNext();
                        if (graduallyRenderComponentPeekNext.visibility() != i11) {
                            if (z2) {
                                i8 = 0;
                                addViewInternal$default(this, viewTryGetView, 0, i10, obj);
                            } else {
                                i8 = 0;
                                addViewInternal(viewTryGetView, 0);
                            }
                            measureChildWithMargins(viewTryGetView, i, 0, View.MeasureSpec.makeMeasureSpec(i8, i8), 0);
                            iCombineMeasuredStates = ViewGroup.combineMeasuredStates(iCombineMeasuredStates, viewTryGetView.getMeasuredState());
                            iMax = Math.max(iMax, viewTryGetView.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) graduallyRenderComponentLayoutParams2).leftMargin + ((ViewGroup.MarginLayoutParams) graduallyRenderComponentLayoutParams2).rightMargin);
                            measuredHeight2 += viewTryGetView.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) graduallyRenderComponentLayoutParams2).topMargin + ((ViewGroup.MarginLayoutParams) graduallyRenderComponentLayoutParams2).bottomMargin;
                            obj = null;
                            i10 = 2;
                        } else {
                            i10 = 2;
                            obj = null;
                            i11 = 8;
                        }
                    } else {
                        break;
                    }
                } else {
                    GraduallyRenderComponent graduallyRenderComponentPollNext = this.renderPipeline.pollNext();
                    if (graduallyRenderComponentPollNext == null) {
                        break;
                    }
                    View view = graduallyRenderComponentPollNext.getView();
                    GraduallyRenderComponentLayoutParams graduallyRenderComponentLayoutParams3 = GraduallyRenderComponentLayoutParams.Companion.getGraduallyRenderComponentLayoutParams(view);
                    if (!Intrinsics.areEqual(view.getLayoutParams(), graduallyRenderComponentLayoutParams3)) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, graduallyRenderComponentLayoutParams3);
                    }
                    graduallyRenderComponentLayoutParams3.setMComponent(graduallyRenderComponentPollNext);
                    if (graduallyRenderComponentPollNext.visibility() != i11) {
                        if (z2) {
                            i7 = 0;
                            addViewInternal$default(this, view, 0, 2, null);
                        } else {
                            i7 = 0;
                            addViewInternal(view, 0);
                        }
                        measureChildWithMargins(view, i, 0, View.MeasureSpec.makeMeasureSpec(i7, i7), 0);
                        iCombineMeasuredStates = ViewGroup.combineMeasuredStates(iCombineMeasuredStates, view.getMeasuredState());
                        iMax = Math.max(iMax, view.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) graduallyRenderComponentLayoutParams3).leftMargin + ((ViewGroup.MarginLayoutParams) graduallyRenderComponentLayoutParams3).rightMargin);
                        measuredHeight2 += view.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) graduallyRenderComponentLayoutParams3).topMargin + ((ViewGroup.MarginLayoutParams) graduallyRenderComponentLayoutParams3).bottomMargin;
                    }
                    i10 = 2;
                    obj = null;
                    i11 = 8;
                }
            }
            i5 = measuredHeight;
            measuredHeight = measuredHeight2;
        } else {
            int i12 = 2;
            if (!GraduallyRenderCardEx.rendering(this) && !z) {
                i5 = measuredHeight;
            } else {
                MeasureInfo measureInfo = this.measureInfo;
                if (measureInfo != null) {
                    i3 = measureInfo.available;
                } else {
                    i3 = UserPublishActiveness.INVALID_VALUE;
                }
                int i13 = measuredHeight;
                while (true) {
                    if ((getShouldGraduallyRender() && i3 <= 0) || this.renderPipeline.isEmpty()) {
                        break;
                    }
                    GraduallyRenderComponent graduallyRenderComponentPollNext2 = this.renderPipeline.pollNext();
                    if (graduallyRenderComponentPollNext2 != null) {
                        View view2 = graduallyRenderComponentPollNext2.getView();
                        GraduallyRenderComponentLayoutParams graduallyRenderComponentLayoutParams4 = GraduallyRenderComponentLayoutParams.Companion.getGraduallyRenderComponentLayoutParams(view2);
                        if (!Intrinsics.areEqual(view2.getLayoutParams(), graduallyRenderComponentLayoutParams4)) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, graduallyRenderComponentLayoutParams4);
                        }
                        graduallyRenderComponentLayoutParams4.setMComponent(graduallyRenderComponentPollNext2);
                        if (graduallyRenderComponentPollNext2.visibility() != 8) {
                            long jUptimeMillis = SystemClock.uptimeMillis();
                            graduallyRenderComponentPollNext2.bind();
                            graduallyRenderComponentPollNext2.getGraduallyRenderRecorder().onBindEnd(SystemClock.uptimeMillis() - jUptimeMillis, jUptimeMillis, z);
                            if (z2) {
                                i4 = 0;
                                addViewInternal$default(this, view2, 0, i12, null);
                            } else {
                                i4 = 0;
                                addViewInternal(view2, 0);
                            }
                            long jUptimeMillis2 = SystemClock.uptimeMillis();
                            measureChildWithMargins(view2, i, i4, View.MeasureSpec.makeMeasureSpec(i4, i4), i4);
                            graduallyRenderComponentPollNext2.getGraduallyRenderRecorder().onMeasureEnd(SystemClock.uptimeMillis() - jUptimeMillis2, jUptimeMillis2, z);
                            iCombineMeasuredStates = ViewGroup.combineMeasuredStates(iCombineMeasuredStates, view2.getMeasuredState());
                            iMax = Math.max(iMax, view2.getMeasuredWidth() + ((ViewGroup.MarginLayoutParams) graduallyRenderComponentLayoutParams4).leftMargin + ((ViewGroup.MarginLayoutParams) graduallyRenderComponentLayoutParams4).rightMargin);
                            int measuredHeight3 = view2.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) graduallyRenderComponentLayoutParams4).topMargin + ((ViewGroup.MarginLayoutParams) graduallyRenderComponentLayoutParams4).bottomMargin;
                            i13 += measuredHeight3;
                            i3 -= measuredHeight3;
                        }
                    }
                    i12 = 2;
                }
                i5 = measuredHeight;
                measuredHeight = i13;
            }
        }
        int paddingLeft = iMax + getPaddingLeft() + getPaddingRight();
        if (getGraduallyLayoutDirection() == 1) {
            paddingBottom = measuredHeight + getPaddingTop();
            if (this.renderPipeline.isEmpty()) {
                paddingTop = getPaddingBottom();
                paddingBottom += paddingTop;
            }
        } else {
            paddingBottom = measuredHeight + getPaddingBottom();
            if (this.renderPipeline.isEmpty()) {
                paddingTop = getPaddingTop();
                paddingBottom += paddingTop;
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this);
        sb.append(" onMeasure() called renderState=");
        sb.append(getRenderState());
        sb.append(" measure height=");
        sb.append(paddingBottom);
        sb.append(" renderPipeline.isEmpty=");
        sb.append(this.renderPipeline.isEmpty());
        sb.append(" childCount=");
        sb.append(getChildCount());
        sb.append(" available=");
        MeasureInfo measureInfo2 = this.measureInfo;
        if (measureInfo2 != null) {
            i6 = measureInfo2.available;
        } else {
            i6 = UserPublishActiveness.INVALID_VALUE;
        }
        sb.append(i6);
        sb.append("initialHeight=");
        sb.append(i5);
        sb.append(" initialChildCount=");
        sb.append(childCount);
        sb.append(" initialRenderState=");
        sb.append(renderState);
        sb.append(" isLayoutEnd=");
        sb.append(z2);
        VLayoutALogger.i("gradually_render_anr", sb.toString());
        setMeasuredDimension(ViewGroup.resolveSizeAndState(paddingLeft, i, iCombineMeasuredStates), ViewGroup.resolveSizeAndState(paddingBottom, i2, iCombineMeasuredStates << 16));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinearGraduallyRenderLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.renderPipeline = new GraduallyRenderPipeline(this);
    }

    public static /* synthetic */ void addViewInternal$default(LinearGraduallyRenderLayout linearGraduallyRenderLayout, View view, int i, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 2) != 0) {
                i = -1;
            }
            linearGraduallyRenderLayout.addViewInternal(view, i);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: addViewInternal");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        if (getGraduallyLayoutDirection() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        int childCount = getChildCount();
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        if (!z2) {
            int measuredHeight = getMeasuredHeight() - getPaddingBottom();
            for (int i5 = childCount - 1; -1 < i5; i5--) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i5);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() != 8) {
                    ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLayoutParams();
                    Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.alibaba.android.vlayout.graduallyrender.GraduallyRenderComponentLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    int measuredWidth = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredWidth();
                    int measuredHeight2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getMeasuredHeight();
                    int i6 = marginLayoutParams.leftMargin + paddingLeft;
                    int i7 = marginLayoutParams.bottomMargin;
                    int i8 = (measuredHeight - measuredHeight2) - i7;
                    int i9 = marginLayoutParams.topMargin + measuredHeight2 + i7;
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.layout(i6, i8, measuredWidth + i6, measuredHeight2 + i8);
                    measuredHeight -= i9;
                }
            }
            return;
        }
        for (int i10 = 0; i10 < childCount; i10++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i10);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getVisibility() != 8) {
                ViewGroup.LayoutParams layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type com.alibaba.android.vlayout.graduallyrender.GraduallyRenderComponentLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                int measuredWidth2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getMeasuredWidth();
                int measuredHeight3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.getMeasuredHeight();
                int i11 = marginLayoutParams2.leftMargin + paddingLeft;
                int i12 = marginLayoutParams2.topMargin;
                int i13 = paddingTop + i12;
                int i14 = i12 + measuredHeight3 + marginLayoutParams2.bottomMargin;
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2.layout(i11, i13, measuredWidth2 + i11, measuredHeight3 + i13);
                paddingTop += i14;
            }
        }
    }
}
