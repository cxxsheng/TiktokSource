package com.bytedance.android.live.draggablecomponent;

import X.C06O4;
import X.C06O6;
import X.C0XNL;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.draggablecomponent.DraggableConstraintLayout;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;

/* loaded from: classes34.dex */
public final class DraggableConstraintLayout extends FrameLayout {
    public WeakReference<LiveVerticalViewPager> a;
    public float b;
    public float c;
    public float d;
    public float e;
    public C06O6 f;
    public final GestureDetector g;
    public boolean h;
    public boolean i;
    public final Rect j;
    public final int k;

    public static boolean LIZ(C06O6 c06o6) {
        C06O4 draggableConfig;
        if (c06o6 != null && (draggableConfig = c06o6.getDraggableConfig()) != null) {
            if (draggableConfig.LJI >= 0 || draggableConfig.LJ >= 0 || draggableConfig.LIZLLL >= 0 || draggableConfig.LJFF >= 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static ViewGroup LIZIZ(View view) {
        if (view instanceof LiveVerticalViewPager) {
            return (ViewGroup) view;
        }
        Object parent = view.getParent();
        if (parent instanceof View) {
            return LIZIZ((View) parent);
        }
        return null;
    }

    public static List LIZJ(View view) {
        ViewGroup viewGroup;
        Sequence<View> sequenceLJII;
        ArrayList arrayList = new ArrayList();
        if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null && (sequenceLJII = UtilityKotlinExtentionsKt.LJII(viewGroup)) != null) {
            for (View view2 : sequenceLJII) {
                arrayList.add(view2);
                arrayList.addAll(LIZJ(view2));
            }
        }
        return arrayList;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent;
        if (this.f == null) {
            zOnTouchEvent = super.onTouchEvent(motionEvent);
        } else {
            GestureDetector gestureDetector = this.g;
            Intrinsics.checkNotNull(motionEvent);
            zOnTouchEvent = gestureDetector.onTouchEvent(motionEvent);
        }
        Boolean boolValueOf = Boolean.valueOf(zOnTouchEvent);
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.draggablecomponent.DraggableConstraintLayout", "com_bytedance_android_live_draggablecomponent_DraggableConstraintLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x012f  */
    @Override // android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptTouchEvent(android.view.MotionEvent r12) {
        /*
            Method dump skipped, instructions count: 411
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.draggablecomponent.DraggableConstraintLayout.onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraggableConstraintLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = Float.MIN_VALUE;
        this.c = Float.MIN_VALUE;
        this.d = Float.MIN_VALUE;
        this.e = Float.MIN_VALUE;
        this.g = new GestureDetector(getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: X.06O7
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                if (this.a.getChildCount() <= 0) {
                    return super.onDown(e);
                }
                this.a.b = e.getX();
                this.a.c = e.getY();
                if (DraggableConstraintLayout.LIZ(this.a.f)) {
                    return true;
                }
                return super.onDown(e);
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                if (this.a.getChildCount() <= 0) {
                    return super.onScroll(motionEvent, e2, f, f2);
                }
                DraggableConstraintLayout draggableConstraintLayout = this.a;
                C06O6 c06o6 = draggableConstraintLayout.f;
                if (c06o6 != null) {
                    int i = c06o6.getDraggableConfig().LJ;
                    int i2 = 0;
                    if (i < 0) {
                        i = 0;
                    }
                    int height = c06o6.getDraggableConfig().LJI;
                    if (height > draggableConstraintLayout.getHeight()) {
                        height = draggableConstraintLayout.getHeight();
                    }
                    int i3 = c06o6.getDraggableConfig().LIZLLL;
                    if (i3 >= 0) {
                        i2 = i3;
                    }
                    int width = c06o6.getDraggableConfig().LJFF;
                    if (width > draggableConstraintLayout.getWidth()) {
                        width = draggableConstraintLayout.getWidth();
                    }
                    if (c06o6.getDraggableConfig().LJ >= 0 || c06o6.getDraggableConfig().LJI >= 0) {
                        float f3 = height;
                        if (c06o6.getMView().getY() + c06o6.getMView().getHeight() + (e2.getY() - draggableConstraintLayout.c) <= f3 && c06o6.getMView().getY() + (e2.getY() - draggableConstraintLayout.c) >= i) {
                            c06o6.getMView().setY(c06o6.getMView().getY() + (e2.getY() - draggableConstraintLayout.c));
                            draggableConstraintLayout.c = e2.getY();
                        } else if (c06o6.getMView().getY() + c06o6.getMView().getHeight() + (e2.getY() - draggableConstraintLayout.c) >= f3) {
                            c06o6.getMView().setY(f3 - c06o6.getMView().getHeight());
                            draggableConstraintLayout.c = e2.getY();
                        } else {
                            float f4 = i;
                            if (c06o6.getMView().getY() + (e2.getY() - draggableConstraintLayout.c) <= f4) {
                                c06o6.getMView().setY(f4);
                            }
                        }
                    }
                    if (c06o6.getDraggableConfig().LIZLLL >= 0 || c06o6.getDraggableConfig().LJFF >= 0) {
                        float f5 = width;
                        if (c06o6.getMView().getX() + c06o6.getMView().getWidth() + (e2.getX() - draggableConstraintLayout.b) <= f5 && c06o6.getMView().getX() + (e2.getX() - draggableConstraintLayout.b) >= i2) {
                            c06o6.getMView().setX(c06o6.getMView().getX() + (e2.getX() - draggableConstraintLayout.b));
                            draggableConstraintLayout.b = e2.getX();
                        } else if (c06o6.getMView().getX() + c06o6.getMView().getWidth() + (e2.getX() - draggableConstraintLayout.b) >= f5) {
                            c06o6.getMView().setX(f5 - c06o6.getMView().getWidth());
                            draggableConstraintLayout.b = e2.getX();
                        } else {
                            float f6 = i2;
                            if (c06o6.getMView().getX() + (e2.getX() - draggableConstraintLayout.b) <= f6) {
                                c06o6.getMView().setX(f6);
                                draggableConstraintLayout.b = e2.getX();
                            }
                        }
                    }
                }
                if (DraggableConstraintLayout.LIZ(this.a.f)) {
                    C06O6 c06o62 = this.a.f;
                    if (c06o62 != null) {
                        c06o62.getMView().getX();
                        c06o62.getMView().getY();
                        c06o62.LIZ();
                        return true;
                    }
                    return true;
                }
                return super.onScroll(motionEvent, e2, f, f2);
            }
        });
        this.j = new Rect();
        int scaledTouchSlop = ViewConfiguration.get(getContext()).getScaledTouchSlop();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("touchSlop:");
        sb.append(scaledTouchSlop);
        ALogger.d("DraggableConstraintLayout", StringBuilderCache.release(sb));
        this.k = scaledTouchSlop;
    }
}
