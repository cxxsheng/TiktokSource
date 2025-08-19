package com.bytedance.android.livesdk.interactivity.api;

import X.C0Q9S;
import X.C0XNL;
import X.InterfaceC672040QHn;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public class DragParentView extends FrameLayout implements C0Q9S {
    public View a;
    public final View b;
    public View c;
    public View d;
    public InterfaceC672040QHn e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public final int[] k;
    public final int[] l;

    /* renamed from: m, reason: collision with root package name */
    public final Rect f6570m;
    public final Rect n;
    public boolean o;
    public boolean p;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DragParentView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final int getMDragAreaMarginBottom() {
        return this.j;
    }

    public final int getMDragAreaMarginTop() {
        return this.h;
    }

    @Override // X.C0Q9S
    public void setDragCallback(InterfaceC672040QHn interfaceC672040QHn) {
        this.e = interfaceC672040QHn;
    }

    public final void setMDragAreaMarginBottom(int i) {
        this.j = i;
    }

    public final void setMDragAreaMarginTop(int i) {
        this.h = i;
    }

    @Override // X.C0Q9S
    public void LIZ(View dragView) {
        Intrinsics.checkNotNullParameter(dragView, "dragView");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.topMargin = this.f;
        layoutParams.leftMargin = this.g;
        addView(dragView, layoutParams);
        this.d = dragView;
    }

    @Override // X.InterfaceC672030QHm
    public final void LIZIZ(View draggingView) {
        Intrinsics.checkNotNullParameter(draggingView, "draggingView");
        LJIIJJI(8);
        InterfaceC672040QHn interfaceC672040QHn = this.e;
        if (interfaceC672040QHn != null) {
            interfaceC672040QHn.onDragFinish(this.o);
        }
        this.p = true;
    }

    @Override // X.InterfaceC672030QHm
    public final void LJ(View draggingView) {
        Intrinsics.checkNotNullParameter(draggingView, "draggingView");
        LJIIJJI(8);
        InterfaceC672040QHn interfaceC672040QHn = this.e;
        if (interfaceC672040QHn != null) {
            interfaceC672040QHn.onDragFinish(this.o);
        }
        this.p = true;
    }

    public final void LJIIJJI(int i) {
        this.b.setVisibility(i);
        View view = this.a;
        if (view != null) {
            view.setVisibility(i);
        }
        View view2 = this.c;
        if (view2 != null) {
            view2.setVisibility(i);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.api.DragParentView", "com_bytedance_android_livesdk_interactivity_api_DragParentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC672030QHm
    public final void LJIIIIZZ(View draggingView) {
        boolean zIntersect;
        Intrinsics.checkNotNullParameter(draggingView, "draggingView");
        View view = this.a;
        if (view == null) {
            zIntersect = false;
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(draggingView, this.l);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, this.k);
            LJIIJ(draggingView, this.n, this.l);
            LJIIJ(view, this.f6570m, this.k);
            zIntersect = this.n.intersect(this.f6570m);
        }
        Boolean boolValueOf = Boolean.valueOf(zIntersect);
        if (boolValueOf.booleanValue() != this.o) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            this.o = zBooleanValue;
            InterfaceC672040QHn interfaceC672040QHn = this.e;
            if (interfaceC672040QHn != null) {
                interfaceC672040QHn.g6(zBooleanValue);
            }
        }
        LJIIJJI(0);
        if (this.p) {
            InterfaceC672040QHn interfaceC672040QHn2 = this.e;
            if (interfaceC672040QHn2 != null) {
                interfaceC672040QHn2.LIZ();
            }
            this.p = false;
        }
    }

    @Override // X.C0Q9S
    public Pair LJIIIZ(DragContainer dragView) {
        int height;
        int height2;
        Intrinsics.checkNotNullParameter(dragView, "dragView");
        Float fValueOf = Float.valueOf(dragView.getX() / getWidth());
        float y = dragView.getY();
        View view = this.a;
        int height3 = 0;
        if (view != null) {
            height = view.getHeight();
        } else {
            height = 0;
        }
        float f = y - height;
        int height4 = getHeight();
        View view2 = this.a;
        if (view2 != null) {
            height2 = view2.getHeight();
        } else {
            height2 = 0;
        }
        int i = height4 - height2;
        View view3 = this.c;
        if (view3 != null) {
            height3 = view3.getHeight();
        }
        return TuplesKt.to(fValueOf, Float.valueOf(f / (i - height3)));
    }

    @Override // X.C0Q9S
    public final boolean LIZJ(float f, float f2) {
        if (f >= getLeft() + this.g && f + f2 <= getRight() - this.i) {
            return true;
        }
        return false;
    }

    @Override // X.C0Q9S
    public void LIZLLL(int i, View forbiddenView) {
        Intrinsics.checkNotNullParameter(forbiddenView, "forbiddenView");
        View view = this.c;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, view);
        }
        forbiddenView.setVisibility(8);
        addView(forbiddenView, new FrameLayout.LayoutParams(-1, i, 80));
        LayoutParamExtensionsKt.LJIIJJI(this.b, i);
        this.c = forbiddenView;
    }

    @Override // X.C0Q9S
    public void LJFF(int i, View deleteView) {
        Intrinsics.checkNotNullParameter(deleteView, "deleteView");
        View view = this.a;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, view);
        }
        deleteView.setVisibility(8);
        addView(deleteView, new FrameLayout.LayoutParams(-1, i));
        int iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(6) + i;
        View view2 = this.d;
        if (view2 != null) {
            LayoutParamExtensionsKt.LJIILJJIL(iLJIIJ, view2);
        }
        this.f = iLJIIJ;
        LayoutParamExtensionsKt.LJIILJJIL(i, this.b);
        this.a = deleteView;
    }

    @Override // X.C0Q9S
    public boolean LJI(float f, float f2) {
        int height;
        if (f < getTop() + this.h) {
            return false;
        }
        float f3 = f + f2;
        int bottom = getBottom();
        View view = this.c;
        if (view != null) {
            height = view.getHeight();
        } else {
            height = 0;
        }
        if (f3 > (bottom - height) - this.j) {
            return false;
        }
        return true;
    }

    @Override // X.C0Q9S
    public final void LJII(int i, int i2, int i3) {
        this.g = i;
        this.h = i2;
        this.i = i3;
        this.j = 0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DragParentView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.k = new int[2];
        this.l = new int[2];
        this.f6570m = new Rect();
        this.n = new Rect();
        this.p = true;
        View view = new View(context);
        view.setVisibility(8);
        view.setBackgroundResource(R.drawable.__res_0x7f086198);
        this.b = view;
        addView(view, -1, -1);
    }

    public static void LJIIJ(View view, Rect rect, int[] iArr) {
        int measuredWidth;
        int measuredHeight = 0;
        int i = iArr[0];
        rect.left = i;
        rect.top = iArr[1];
        if (view != null) {
            measuredWidth = view.getMeasuredWidth();
        } else {
            measuredWidth = 0;
        }
        rect.right = i + measuredWidth;
        int i2 = rect.top;
        if (view != null) {
            measuredHeight = view.getMeasuredHeight();
        }
        rect.bottom = i2 + measuredHeight;
    }

    public /* synthetic */ DragParentView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }
}
