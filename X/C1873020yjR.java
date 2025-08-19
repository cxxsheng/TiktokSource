package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.tempo2.view.holder.NodeViewHolder;
import com.bytedance.locallife.tempo2.widget.BounceDirection;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yjR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1873020yjR extends ViewGroup {
    public LinearLayout a;
    public View b;
    public View c;
    public View d;
    public View e;
    public C1873220yjl f;

    public final View getBottomBounceView() {
        return this.e;
    }

    public final C1873220yjl getContentPosition() {
        return this.f;
    }

    public final View getLeftBounceView() {
        return this.b;
    }

    public final LinearLayout getLinearLayout() {
        return this.a;
    }

    public final View getRightBounceView() {
        return this.c;
    }

    public final View getTopBounceView() {
        return this.d;
    }

    public final void setBottomBounceView(View view) {
        this.e = view;
    }

    public final void setContentPosition(C1873220yjl c1873220yjl) {
        this.f = c1873220yjl;
    }

    public final void setLeftBounceView(View view) {
        this.b = view;
    }

    public final void setLinearLayout(LinearLayout linearLayout) {
        this.a = linearLayout;
    }

    public final void setRightBounceView(View view) {
        this.c = view;
    }

    public final void setTopBounceView(View view) {
        this.d = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1873020yjR(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        setClipToPadding(false);
        setClipChildren(false);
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
                CatcherTrace.reportThrowable(e, "c.b.lo.tempo2.v.ScrollContentViewGroup", "com_bytedance_locallife_tempo2_view_ScrollContentViewGroup_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int measuredWidth;
        int measuredHeight;
        int measuredHeight2;
        int measuredWidth2;
        int measuredWidth3;
        int measuredWidth4;
        C1871220ygX c1871220ygX;
        BounceDirection bounceDirection;
        measureChildren(i, i2);
        int childCount = getChildCount();
        int measuredHeight3 = 0;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = getChildAt(i3);
            if (childAt instanceof LinearLayout) {
                this.a = (LinearLayout) childAt;
            } else if (childAt instanceof InterfaceC1871030ygE) {
                NodeViewHolder viewHolder = ((InterfaceC1871030ygE) childAt).getViewHolder();
                if ((viewHolder instanceof C1871220ygX) && (c1871220ygX = (C1871220ygX) viewHolder) != null && (bounceDirection = c1871220ygX.LJIILLIIL) != null) {
                    int i4 = C1871280ygd.LIZ[bounceDirection.ordinal()];
                    if (i4 != 1) {
                        if (i4 != 2) {
                            if (i4 != 3) {
                                if (i4 == 4) {
                                    this.c = childAt;
                                }
                            } else {
                                this.b = childAt;
                            }
                        } else {
                            this.e = childAt;
                        }
                    } else {
                        this.d = childAt;
                    }
                }
            }
        }
        LinearLayout linearLayout = this.a;
        if (linearLayout != null && linearLayout.getOrientation() == 0) {
            LinearLayout linearLayout2 = this.a;
            if (linearLayout2 != null) {
                measuredWidth2 = linearLayout2.getMeasuredWidth();
            } else {
                measuredWidth2 = 0;
            }
            View view = this.b;
            if (view != null) {
                measuredWidth3 = view.getMeasuredWidth();
            } else {
                measuredWidth3 = 0;
            }
            int i5 = measuredWidth2 + measuredWidth3;
            View view2 = this.c;
            if (view2 != null) {
                measuredWidth4 = view2.getMeasuredWidth();
            } else {
                measuredWidth4 = 0;
            }
            measuredWidth = i5 + measuredWidth4;
        } else {
            LinearLayout linearLayout3 = this.a;
            if (linearLayout3 != null) {
                measuredWidth = linearLayout3.getMeasuredWidth();
            } else {
                measuredWidth = 0;
            }
        }
        LinearLayout linearLayout4 = this.a;
        if (linearLayout4 != null && linearLayout4.getOrientation() == 1) {
            LinearLayout linearLayout5 = this.a;
            if (linearLayout5 != null) {
                measuredHeight = linearLayout5.getMeasuredHeight();
            } else {
                measuredHeight = 0;
            }
            View view3 = this.d;
            if (view3 != null) {
                measuredHeight2 = view3.getMeasuredHeight();
            } else {
                measuredHeight2 = 0;
            }
            int i6 = measuredHeight + measuredHeight2;
            View view4 = this.e;
            if (view4 != null) {
                measuredHeight3 = view4.getMeasuredHeight();
            }
            measuredHeight3 += i6;
        } else {
            LinearLayout linearLayout6 = this.a;
            if (linearLayout6 != null) {
                measuredHeight3 = linearLayout6.getMeasuredHeight();
            }
        }
        setMeasuredDimension(measuredWidth, measuredHeight3);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0099  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLayout(boolean r9, int r10, int r11, int r12, int r13) {
        /*
            r8 = this;
            android.view.View r7 = r8.b
            android.view.View r2 = r8.d
            android.view.View r5 = r8.c
            android.view.View r3 = r8.e
            android.widget.LinearLayout r0 = r8.a
            r6 = 1
            r4 = 0
            if (r0 == 0) goto L99
            int r0 = r0.getOrientation()
            if (r0 != 0) goto L99
            if (r7 == 0) goto L23
            int r1 = r7.getMeasuredWidth()
            int r1 = r1 + r10
            int r0 = r7.getMeasuredHeight()
            int r0 = r0 + r11
            r7.layout(r10, r11, r1, r0)
        L23:
            if (r5 == 0) goto L33
            int r0 = r5.getMeasuredWidth()
            int r1 = r12 - r0
            int r0 = r5.getMeasuredHeight()
            int r0 = r0 + r11
            r5.layout(r1, r11, r12, r0)
        L33:
            if (r7 == 0) goto L99
            int r5 = r7.getMeasuredWidth()
        L39:
            android.widget.LinearLayout r0 = r8.a
            if (r0 == 0) goto L97
            int r0 = r0.getOrientation()
            if (r0 != r6) goto L97
            if (r3 == 0) goto L53
            int r0 = r3.getMeasuredHeight()
            int r1 = r13 - r0
            int r0 = r3.getMeasuredWidth()
            int r0 = r0 + r10
            r3.layout(r10, r1, r0, r13)
        L53:
            if (r2 == 0) goto L97
            int r1 = r2.getMeasuredWidth()
            int r1 = r1 + r10
            int r0 = r2.getMeasuredHeight()
            int r0 = r0 + r11
            r2.layout(r10, r11, r1, r0)
            int r3 = r2.getMeasuredHeight()
        L66:
            android.widget.LinearLayout r2 = r8.a
            if (r2 == 0) goto L7b
            int r1 = r2.getMeasuredWidth()
            int r1 = r1 + r5
            android.widget.LinearLayout r0 = r8.a
            if (r0 == 0) goto L77
            int r4 = r0.getMeasuredHeight()
        L77:
            int r4 = r4 + r3
            r2.layout(r5, r3, r1, r4)
        L7b:
            android.widget.LinearLayout r0 = r8.a
            if (r0 == 0) goto L96
            X.0yjl r4 = new X.0yjl
            int r3 = r0.getLeft()
            int r2 = r0.getTop()
            int r1 = r0.getRight()
            int r0 = r0.getBottom()
            r4.<init>(r3, r2, r1, r0)
            r8.f = r4
        L96:
            return
        L97:
            r3 = 0
            goto L66
        L99:
            r5 = 0
            goto L39
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1873020yjR.onLayout(boolean, int, int, int, int):void");
    }
}
