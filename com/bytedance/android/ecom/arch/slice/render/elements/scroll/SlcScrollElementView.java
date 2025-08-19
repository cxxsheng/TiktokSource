package com.bytedance.android.ecom.arch.slice.render.elements.scroll;

import X.C0E4J;
import X.C0XNL;
import X.C10807044k;
import X.C1254720ieB;
import X.C1261570ipE;
import X.ViewOnClickListenerC303160Bnj;
import X.ViewOnClickListenerC823720WCx;
import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.OverScroller;
import com.GlobalProxyLancet;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.util.SlcViewExtensionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.douyin.IUITrackerService;
import com.bytedance.timon.douyin.service.UITrackerServiceImpl;
import com.bytedance.timon.douyin.uitracker.model.OnClickListenerDelegate;
import com.facebook.yoga.YogaDisplay;
import com.facebook.yoga.YogaEdge;
import com.facebook.yoga.YogaNode;
import com.ss.android.ugc.aweme.lancet.AdViewOnClickDelegate;
import com.ss.android.ugc.aweme.lancet.ViewClickLancet;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.lang.reflect.Field;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS562S0200000_37;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes32.dex */
public class SlcScrollElementView extends HorizontalScrollView {
    public static Field e;
    public static boolean f;
    public final C10807044k a;
    public YogaNode b;
    public boolean c;
    public ArrayList<Function4<Integer, Integer, Integer, Integer, Unit>> d;

    public final C10807044k getContentView() {
        return this.a;
    }

    public final boolean getFixScrollClick$slice_render_release() {
        return this.c;
    }

    public final YogaNode getYogaNode$slice_render_release() {
        return this.b;
    }

    @Override // android.view.View
    public final int computeHorizontalScrollExtent() {
        return super.computeHorizontalScrollExtent();
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final int computeHorizontalScrollOffset() {
        return super.computeHorizontalScrollOffset();
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public final int computeHorizontalScrollRange() {
        return super.computeHorizontalScrollRange();
    }

    public final OverScroller getOverScroller() {
        if (!f) {
            f = true;
            try {
                Field declaredField = HorizontalScrollView.class.getDeclaredField("mScroller");
                declaredField.setAccessible(true);
                e = declaredField;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.eco.arc.sl.ren.ele.scroll.SlcScrollElementView", "govescr7", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        Field field = e;
        if (field != null) {
            try {
                Object obj = field.get(this);
                if (!(obj instanceof OverScroller)) {
                    obj = null;
                }
                OverScroller overScroller = (OverScroller) obj;
                if (overScroller != null) {
                    return overScroller;
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.eco.arc.sl.ren.ele.scroll.SlcScrollElementView", "govescr7", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return null;
    }

    public final void setFixScrollClick$slice_render_release(boolean z) {
        this.c = z;
    }

    public final void setYogaNode$slice_render_release(YogaNode yogaNode) {
        this.b = yogaNode;
    }

    public final void setYogaNode(BaseSlcViewManager<?> baseSlcViewManager) {
        this.b = baseSlcViewManager.f;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        SlcViewExtensionsKt.LIZIZ(this, canvas, new ALambdaS562S0200000_37(this, canvas, 13));
    }

    @Override // android.view.View
    public final void forceHasOverlappingRendering(boolean z) {
        super.forceHasOverlappingRendering(z);
        if (Build.VERSION.SDK_INT >= 24) {
            forceHasOverlappingRendering(z);
        }
    }

    @Override // android.view.ViewGroup
    public void setClipChildren(boolean z) {
        super.setClipChildren(z);
        setClipChildren(z);
    }

    @Override // android.widget.HorizontalScrollView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.eco.arc.sl.ren.ele.scroll.SlcScrollElementView", "com_bytedance_android_ecom_arch_slice_render_elements_scroll_SlcScrollElementView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        View.OnClickListener onClickListenerDelegate;
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && C1261570ipE.LIZIZ()) {
            onClickListenerDelegate = new C0E4J(this, onClickListener);
        } else {
            onClickListenerDelegate = onClickListener;
        }
        IUITrackerService iUITrackerServiceLIZ = UITrackerServiceImpl.LIZ();
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && (iUITrackerServiceLIZ.enableClickHook() || ViewClickLancet.isUserMonkeyFunc(iUITrackerServiceLIZ))) {
            onClickListenerDelegate = new OnClickListenerDelegate(this, onClickListenerDelegate);
        }
        View.OnClickListener viewOnClickListenerC823720WCx = new ViewOnClickListenerC823720WCx(onClickListenerDelegate);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && LocalTest.get().isAdSnapShotInited()) {
            viewOnClickListenerC823720WCx = new AdViewOnClickDelegate(viewOnClickListenerC823720WCx);
        }
        if (C1254720ieB.LIZIZ) {
            viewOnClickListenerC823720WCx = new ViewOnClickListenerC303160Bnj(viewOnClickListenerC823720WCx);
        }
        super.setOnClickListener(viewOnClickListenerC823720WCx);
        if (this.c) {
            if (onClickListener != null) {
                final Context context = getContext();
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, new View.OnTouchListener(context) { // from class: X.0WUO
                    public int a;
                    public boolean b;
                    public final int c;

                    {
                        this.c = ViewConfiguration.get(context).getScaledTouchSlop();
                    }

                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view, MotionEvent motionEvent) {
                        int action = motionEvent.getAction();
                        boolean z = true;
                        if (action != 0) {
                            if (action != 1) {
                                if (action == 2) {
                                    int x = (int) motionEvent.getX();
                                    if (!this.b && Math.abs(x - this.a) >= this.c - 1) {
                                        this.b = true;
                                    }
                                }
                            } else {
                                int x2 = (int) motionEvent.getX();
                                if (!this.b && Math.abs(x2 - this.a) < this.c - 1) {
                                    view.performClick();
                                    return false;
                                }
                            }
                            return false;
                        }
                        this.a = (int) motionEvent.getX();
                        this.b = false;
                        OverScroller overScroller = this.d.getOverScroller();
                        if (overScroller == null || overScroller.isFinished()) {
                            z = false;
                        }
                        this.b = z;
                        return false;
                    }
                });
            } else {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this, null);
            }
        }
    }

    @Override // android.widget.HorizontalScrollView, android.view.ViewGroup
    public final void addView(View view, int i) {
        if (view != null && Intrinsics.areEqual(view, this.a)) {
            super.addView(view, i);
        }
    }

    @Override // android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        ArrayList<Function4<Integer, Integer, Integer, Integer, Unit>> arrayList = this.d;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                arrayList.get(size).invoke(Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.044k, android.view.View] */
    public SlcScrollElementView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        super(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
        ?? r0 = new ViewGroup(context) { // from class: X.044k
            @Override // android.view.ViewGroup, android.view.View
            public final void onLayout(boolean z, int i3, int i4, int i5, int i6) {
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
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.eco.arc.sl.ren.ele.scroll.SlcScrollContentView", "com_bytedance_android_ecom_arch_slice_render_elements_scroll_SlcScrollContentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            @Override // android.view.View
            public final void onMeasure(int i3, int i4) {
                super.onMeasure(i3, i4);
            }
        };
        this.a = r0;
        addView(r0);
    }

    @Override // android.widget.HorizontalScrollView, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        YogaNode childAt;
        float layoutX;
        YogaNode yogaNode = this.b;
        if (yogaNode != null) {
            int childCount = yogaNode.getChildCount() - 1;
            while (true) {
                if (childCount >= 0) {
                    childAt = yogaNode.getChildAt(childCount);
                    if (childAt != null && childAt.getDisplay() != YogaDisplay.NONE) {
                        break;
                    } else {
                        childCount--;
                    }
                } else {
                    childAt = null;
                    break;
                }
            }
            float layoutBorder = yogaNode.getLayoutBorder(YogaEdge.LEFT);
            if (childAt != null) {
                layoutX = childAt.getLayoutX() + childAt.getLayoutWidth() + childAt.getLayoutMargin(YogaEdge.RIGHT);
            } else {
                layoutX = 0.0f;
            }
            int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(Math.round((layoutX + yogaNode.getLayoutPadding(YogaEdge.RIGHT)) - layoutBorder), 0);
            int iRound = Math.round((yogaNode.getLayoutHeight() - layoutBorder) - layoutBorder);
            measure(View.MeasureSpec.makeMeasureSpec(iCoerceAtLeast, 1073741824), View.MeasureSpec.makeMeasureSpec(iRound, 1073741824));
            layout(Math.round(layoutBorder), Math.round(layoutBorder), iCoerceAtLeast + Math.round(layoutBorder), iRound + Math.round(layoutBorder));
            scrollTo(getScrollX(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this));
        }
    }
}
