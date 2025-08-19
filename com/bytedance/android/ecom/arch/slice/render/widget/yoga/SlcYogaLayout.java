package com.bytedance.android.ecom.arch.slice.render.widget.yoga;

import X.C0XNL;
import X.C1870860yfx;
import X.C1870910yg2;
import X.C362380E2n;
import Y.AComparatorS816S0100000_37;
import android.content.Context;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewGroupKt;
import com.GlobalProxyLancet;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.render.util.SlcViewExtensionsKt;
import com.bytedance.android.ecom.arch.slice.render.widget.drawchild.ISlcDrawChild;
import com.bytedance.android.ecom.arch.slice.render.widget.drawchild.SlcDrawChildHelper;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.yoga.YogaEdge;
import com.facebook.yoga.YogaNode;
import com.facebook.yoga.YogaUnit;
import com.ss.android.ugc.aweme.lancet.RemoveViewLancet;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.TypeCastException;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS562S0200000_37;

/* loaded from: classes32.dex */
public abstract class SlcYogaLayout extends ViewGroup implements ISlcDrawChild.ISlcDrawChildProvider {
    public YogaNode a;
    public SlcDrawChildHelper b;
    public View c;
    public boolean d;

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C362380E2n();
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.widget.drawchild.ISlcDrawChild.ISlcDrawChildProvider
    public ISlcDrawChild getSlcDrawChild() {
        if (this.b == null) {
            this.b = new SlcDrawChildHelper(this);
        }
        return this.b;
    }

    private final View[] getChildren() {
        ArrayList arrayList = new ArrayList();
        Iterator<View> it = ViewGroupKt.getChildren(this).iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        Object[] array = arrayList.toArray(new View[0]);
        if (array != null) {
            return (View[]) array;
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
    }

    public final ArrayList<View> LIZIZ() {
        int childCount = getChildCount();
        if (childCount > 1) {
            int childCount2 = getChildCount();
            int i = 0;
            for (int i2 = 0; i2 < childCount2; i2++) {
                View childAt = getChildAt(i2);
                if (childAt != null && childAt.getZ() != 0.0f) {
                    ArrayList<View> arrayList = new ArrayList<>(childCount);
                    boolean zIsChildrenDrawingOrderEnabled = isChildrenDrawingOrderEnabled();
                    do {
                        View childAt2 = getChildAt(LJ(childCount, i, zIsChildrenDrawingOrderEnabled));
                        if (childAt2 != null) {
                            float z = childAt2.getZ();
                            int i3 = i;
                            while (i3 > 0 && arrayList.get(i3 - 1).getZ() > z) {
                                i3--;
                            }
                            arrayList.add(i3, childAt2);
                        }
                        i++;
                    } while (i < childCount);
                    return arrayList;
                }
            }
            return null;
        }
        return null;
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C362380E2n;
    }

    @Override // android.view.ViewGroup
    public void setChildrenDrawingOrderEnabled(boolean z) {
        super.setChildrenDrawingOrderEnabled(z);
    }

    public SlcYogaLayout(Context context) {
        this(context, null, 0);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new C362380E2n(layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
        this.d = z;
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        SlcViewExtensionsKt.LIZIZ(this, canvas, new ALambdaS562S0200000_37(this, canvas, 17));
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (!getClipChildren() && motionEvent != null) {
            try {
                return LIZJ(motionEvent);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.eco.arc.sl.ren.w.yoga.SlcYogaLayout", "dis2toe", "java/lang/Throwable", ProfileManager.VERSION);
                SlcDebug.assertNotPossible(th, AFLambdaS335S0000000_37.get$arr$(62));
            }
        }
        return super.dispatchTouchEvent(motionEvent);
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
                CatcherTrace.reportThrowable(e, "c.b.a.eco.arc.sl.ren.w.yoga.SlcYogaLayout", "com_bytedance_android_ecom_arch_slice_render_widget_yoga_SlcYogaLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        SlcDrawChildHelper slcDrawChildHelper = this.b;
        if (slcDrawChildHelper != null && view != null) {
            slcDrawChildHelper.LIZJ().remove(view);
            slcDrawChildHelper.LIZ = null;
            ViewGroup viewGroup = slcDrawChildHelper.LIZJ;
            if (viewGroup instanceof SlcYogaLayout) {
                ((SlcYogaLayout) viewGroup).setChildrenDrawingOrderEnabled(!slcDrawChildHelper.LIZJ().isEmpty());
            }
        }
        RemoveViewLancet.addHookInfoIfEnabled(this, view);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public void removeViewAt(int i) {
        View childAt;
        SlcDrawChildHelper slcDrawChildHelper = this.b;
        if (slcDrawChildHelper != null && (childAt = getChildAt(i)) != null) {
            slcDrawChildHelper.LIZJ().remove(childAt);
            slcDrawChildHelper.LIZ = null;
            ViewGroup viewGroup = slcDrawChildHelper.LIZJ;
            if (viewGroup instanceof SlcYogaLayout) {
                ((SlcYogaLayout) viewGroup).setChildrenDrawingOrderEnabled(!slcDrawChildHelper.LIZJ().isEmpty());
            }
        }
        RemoveViewLancet.addHookInfoIfEnabled(this);
        super.removeViewAt(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:80:0x00f7 A[PHI: r2 r16
      0x00f7: PHI (r2v4 boolean) = (r2v5 boolean), (r2v9 boolean) binds: [B:63:0x00cb, B:61:0x00c7] A[DONT_GENERATE, DONT_INLINE]
      0x00f7: PHI (r16v1 android.view.View) = (r16v2 android.view.View), (r16v5 android.view.View) binds: [B:63:0x00cb, B:61:0x00c7] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZJ(android.view.MotionEvent r19) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ecom.arch.slice.render.widget.yoga.SlcYogaLayout.LIZJ(android.view.MotionEvent):boolean");
    }

    public SlcYogaLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i) {
        super.addView(view, i);
        SlcDrawChildHelper slcDrawChildHelper = this.b;
        if (slcDrawChildHelper != null) {
            slcDrawChildHelper.LIZ = null;
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        YogaNode yogaNode = this.a;
        if (yogaNode != null && yogaNode.getOwner() == null) {
            C1870860yfx.LIZLLL(i, i2, yogaNode);
            setMeasuredDimension(Math.round(yogaNode.getLayoutWidth()), Math.round(yogaNode.getLayoutHeight()));
        } else {
            super.onMeasure(i, i2);
        }
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i, int i2) {
        Integer orNull;
        SlcDrawChildHelper slcDrawChildHelper = this.b;
        if (slcDrawChildHelper != null) {
            if (slcDrawChildHelper.LIZ == null) {
                ArrayList arrayList = new ArrayList();
                for (int i3 = 0; i3 < i; i3++) {
                    View childAt = slcDrawChildHelper.LIZJ.getChildAt(i3);
                    if (childAt != null) {
                        arrayList.add(childAt);
                    }
                }
                CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS816S0100000_37(slcDrawChildHelper, 1));
                int[] iArr = new int[i];
                for (int i4 = 0; i4 < i; i4++) {
                    iArr[i4] = slcDrawChildHelper.LIZJ.indexOfChild((View) CollectionsKt___CollectionsKt.getOrNull(arrayList, i4));
                }
                slcDrawChildHelper.LIZ = iArr;
            }
            int[] iArr2 = slcDrawChildHelper.LIZ;
            if (iArr2 != null && (orNull = ArraysKt___ArraysKt.getOrNull(iArr2, i2)) != null && orNull.intValue() >= 0) {
                return orNull.intValue();
            }
            return i2;
        }
        return super.getChildDrawingOrder(i, i2);
    }

    public SlcYogaLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public final int LJ(int i, int i2, boolean z) {
        if (z && (i2 = getChildDrawingOrder(i, i2)) >= i) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getChildDrawingOrder() returned invalid index ");
            sb.append(i2);
            sb.append(" (child count is ");
            sb.append(i);
            sb.append(")");
            throw new IndexOutOfBoundsException(StringBuilderCache.release(sb));
        }
        return i2;
    }

    public final boolean LIZLLL(boolean z, View view, MotionEvent motionEvent) {
        boolean zDispatchTouchEvent;
        boolean zDispatchTouchEvent2;
        int action = motionEvent.getAction();
        if (!z && action != 3) {
            MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
            if (view == null) {
                zDispatchTouchEvent2 = super.dispatchTouchEvent(motionEventObtain);
            } else {
                motionEventObtain.offsetLocation(getScrollX() - view.getLeft(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(this) - view.getTop());
                zDispatchTouchEvent2 = view.dispatchTouchEvent(motionEventObtain);
            }
            motionEventObtain.recycle();
            return zDispatchTouchEvent2;
        }
        motionEvent.setAction(3);
        if (view != null) {
            zDispatchTouchEvent = view.dispatchTouchEvent(motionEvent);
        } else {
            zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        }
        motionEvent.setAction(action);
        return zDispatchTouchEvent;
    }

    public final boolean LJFF(float f, float f2, View view) {
        if (!SlcViewExtensionsKt.LIZ(view)) {
            return false;
        }
        if ((view instanceof ViewGroup) && !getClipChildren()) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt != null && SlcViewExtensionsKt.LIZ(childAt)) {
                    if (childAt instanceof ViewGroup) {
                        if (SlcViewExtensionsKt.LJFF(f, f2, childAt)) {
                            return true;
                        }
                        if (!((ViewGroup) childAt).getClipChildren() && LJFF(f, f2, childAt)) {
                            return true;
                        }
                    } else if (SlcViewExtensionsKt.LJFF(f, f2, childAt)) {
                        return true;
                    }
                }
            }
        }
        if (!SlcViewExtensionsKt.LJFF(f, f2, view)) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public void setPadding(int i, int i2, int i3, int i4) {
        YogaNode yogaNode = this.a;
        if (yogaNode != null) {
            yogaNode.setPadding(YogaEdge.LEFT, i);
            yogaNode.setPadding(YogaEdge.TOP, i2);
            yogaNode.setPadding(YogaEdge.RIGHT, i3);
            yogaNode.setPadding(YogaEdge.BOTTOM, i4);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        YogaUnit yogaUnit;
        YogaNode yogaNode = this.a;
        if (yogaNode != null && yogaNode.getOwner() == null) {
            C1870910yg2 width = yogaNode.getWidth();
            if (width == null || (yogaUnit = width.LIZIZ) == YogaUnit.AUTO || yogaUnit == YogaUnit.UNDEFINED) {
                C1870860yfx.LIZLLL(View.MeasureSpec.makeMeasureSpec(i3 - i, 1073741824), View.MeasureSpec.makeMeasureSpec(i4 - i2, 1073741824), yogaNode);
            }
            C1870860yfx.LIZ(yogaNode);
        }
    }
}
