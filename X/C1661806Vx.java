package X;

import Y.AComparatorS790S0100000_3;
import android.content.Context;
import android.graphics.Canvas;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Vx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1661806Vx extends LinearLayout {
    public final List<View> a;
    public final List<View> b;
    public int c;
    public boolean d;
    public int e;
    public Map<View, Integer> f;
    public Set<C1661906Vy> g;
    public Map<View, String> h;
    public Map<String, View> i;
    public InterfaceC1661506Vu j;

    public final boolean getAutoDismissChildViewWhenWidthLimit() {
        return this.d;
    }

    public final InterfaceC1661506Vu getChangeListener() {
        return this.j;
    }

    public final Map<String, View> getIdentifyToViewMap() {
        return this.i;
    }

    public final int getMaxVisibleCount() {
        return this.c;
    }

    public final Set<C1661906Vy> getMutexPairSet() {
        return this.g;
    }

    public final Map<View, Integer> getPriorityMap() {
        return this.f;
    }

    public final int getSpaceMargin() {
        return this.e;
    }

    public final Map<View, String> getViewToIdentifyMap() {
        return this.h;
    }

    public final void LIZIZ() {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (this.c == -1) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.a);
        ((ArrayList) this.b).clear();
        ((ArrayList) this.a).clear();
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = super.getChildAt(i);
            if (childAt.getMeasuredWidth() > 0 && childAt.getMeasuredHeight() > 0) {
                Intrinsics.checkNotNull(childAt);
                if (LIZ(childAt)) {
                    ((ArrayList) this.a).add(childAt);
                }
            }
        }
        ArrayList arrayList2 = (ArrayList) this.a;
        if (arrayList2.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList2, new AComparatorS790S0100000_3(this, 0));
        }
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            String str = this.h.get(next);
            Intrinsics.checkNotNull(str);
            for (C1661906Vy c1661906Vy : this.g) {
                if (Intrinsics.areEqual(c1661906Vy.LIZIZ, str)) {
                    View view = this.i.get(c1661906Vy.LIZ);
                    if (CollectionsKt___CollectionsKt.contains(this.a, view)) {
                        Integer num = this.f.get(view);
                        Intrinsics.checkNotNull(num);
                        int iIntValue = num.intValue();
                        Integer num2 = this.f.get(next);
                        Intrinsics.checkNotNull(num2);
                        if (iIntValue > num2.intValue()) {
                            it.remove();
                        }
                    }
                }
            }
        }
        while (((ArrayList) this.a).size() > this.c) {
            ArrayList arrayList3 = (ArrayList) this.a;
            arrayList3.remove(arrayList3.size() - 1);
        }
        if (this.d) {
            Iterator it2 = ((ArrayList) this.a).iterator();
            int measuredWidth = 0;
            while (it2.hasNext()) {
                View view2 = (View) it2.next();
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null && (measuredWidth = measuredWidth + view2.getMeasuredWidth() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin) > getWidth()) {
                    it2.remove();
                }
            }
        }
        ((ArrayList) this.b).addAll(this.a);
        int childCount2 = getChildCount();
        for (int i2 = 0; i2 < childCount2; i2++) {
            View childAt2 = super.getChildAt(i2);
            if (!((ArrayList) this.b).contains(childAt2)) {
                List<View> list = this.b;
                Intrinsics.checkNotNull(childAt2);
                ((ArrayList) list).add(childAt2);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            Object next2 = it3.next();
            if (!((ArrayList) this.a).contains(next2)) {
                arrayList4.add(next2);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        Iterator it4 = ((ArrayList) this.a).iterator();
        while (it4.hasNext()) {
            Object next3 = it4.next();
            if (!arrayList.contains(next3)) {
                arrayList5.add(next3);
            }
        }
        InterfaceC1661506Vu interfaceC1661506Vu = this.j;
        if (interfaceC1661506Vu != null) {
            interfaceC1661506Vu.LIZ(this.a, arrayList4, arrayList5);
        }
        int size = ((ArrayList) this.a).size();
        for (int i3 = 0; i3 < size; i3++) {
            View childAt3 = getChildAt(i3);
            if (childAt3 != null) {
                ViewGroup.LayoutParams layoutParams2 = childAt3.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) layoutParams2;
                if (getOrientation() == 1) {
                    if (i3 == 0) {
                        if (layoutParams3.topMargin != 0) {
                            layoutParams3.topMargin = 0;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(childAt3, layoutParams3);
                        }
                    } else if (layoutParams3.topMargin == 0) {
                        layoutParams3.topMargin = this.e;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(childAt3, layoutParams3);
                    }
                } else if (i3 == 0) {
                    if (layoutParams3.leftMargin != 0) {
                        layoutParams3.leftMargin = 0;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(childAt3, layoutParams3);
                    }
                } else if (layoutParams3.leftMargin == 0) {
                    layoutParams3.leftMargin = this.e;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(childAt3, layoutParams3);
                }
            }
        }
    }

    public final void setAutoDismissChildViewWhenWidthLimit(boolean z) {
        this.d = z;
    }

    public final void setChangeListener(InterfaceC1661506Vu interfaceC1661506Vu) {
        this.j = interfaceC1661506Vu;
    }

    public final void setMaxVisibleCount(int i) {
        this.c = i;
    }

    public final void setSpaceMargin(int i) {
        this.e = i;
    }

    public final void setIdentifyToViewMap(Map<String, View> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.i = map;
    }

    public final void setMutexPairSet(Set<C1661906Vy> set) {
        Intrinsics.checkNotNullParameter(set, "<set-?>");
        this.g = set;
    }

    public final void setPriorityMap(Map<View, Integer> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.f = map;
    }

    public final void setViewToIdentifyMap(Map<View, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.h = map;
    }

    public final void setMutexList(Set<C1661906Vy> mutexSet) {
        Intrinsics.checkNotNullParameter(mutexSet, "mutexSet");
        this.g = mutexSet;
        invalidate();
    }

    @Override // android.view.ViewGroup
    public final View getChildAt(int i) {
        if (this.c != -1 && i < ((ArrayList) this.b).size()) {
            return (View) ((ArrayList) this.b).get(i);
        }
        return super.getChildAt(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1661806Vx(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ArrayList();
        this.b = new ArrayList();
        this.c = -1;
        this.f = new LinkedHashMap();
        this.g = SetsKt__SetsKt.emptySet();
        this.h = new LinkedHashMap();
        this.i = new LinkedHashMap();
    }

    public static boolean LIZ(View view) {
        if (!(view instanceof ViewGroup)) {
            if (view.getVisibility() == 0) {
                return true;
            }
            return false;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.getVisibility() != 0) {
            return false;
        }
        if (viewGroup.getChildCount() == 0) {
            return true;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt.getVisibility() == 0) {
                Intrinsics.checkNotNull(childAt);
                if (LIZ(childAt)) {
                    return true;
                }
            }
        }
        return false;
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.co.tet.lay1.co.tet.pri7.PriorityLinearLayout", "com_bytedance_android_live_core_tetris_layer_core_tetris_priority_PriorityLinearLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = 0;
        if (getOrientation() == 1) {
            int mode = View.MeasureSpec.getMode(i);
            int mode2 = View.MeasureSpec.getMode(i2);
            int size = View.MeasureSpec.getSize(i);
            int size2 = View.MeasureSpec.getSize(i2);
            int size3 = ((ArrayList) this.b).size();
            for (int i4 = 0; i4 < size3; i4++) {
                measureChildWithMargins((View) ((ArrayList) this.b).get(i4), i, 0, i2, 0);
            }
            LIZIZ();
            int size4 = ((ArrayList) this.a).size();
            int measuredHeight = 0;
            int measuredWidth = 0;
            while (i3 < size4) {
                View view = (View) ((ArrayList) this.a).get(i3);
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                measuredHeight += view.getMeasuredHeight() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
                if (measuredWidth < view.getMeasuredWidth()) {
                    measuredWidth = view.getMeasuredWidth();
                }
                i3++;
            }
            int paddingTop = measuredHeight + getPaddingTop() + getPaddingBottom();
            int paddingRight = measuredWidth + getPaddingRight() + getPaddingLeft();
            if (mode2 != 1073741824) {
                size2 = paddingTop;
            }
            if (mode != 1073741824) {
                size = paddingRight;
            }
            setMeasuredDimension(size, size2);
            return;
        }
        int mode3 = View.MeasureSpec.getMode(i);
        int mode4 = View.MeasureSpec.getMode(i2);
        int size5 = View.MeasureSpec.getSize(i);
        int size6 = View.MeasureSpec.getSize(i2);
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            measureChildWithMargins(super.getChildAt(i5), i, 0, i2, 0);
        }
        LIZIZ();
        int size7 = ((ArrayList) this.a).size();
        int measuredWidth2 = 0;
        int measuredHeight2 = 0;
        while (i3 < size7) {
            View view2 = (View) ((ArrayList) this.a).get(i3);
            ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
            measuredWidth2 += view2.getMeasuredWidth() + marginLayoutParams2.leftMargin + marginLayoutParams2.rightMargin;
            if (measuredHeight2 < view2.getMeasuredHeight()) {
                measuredHeight2 = view2.getMeasuredHeight();
            }
            i3++;
        }
        int paddingLeft = measuredWidth2 + getPaddingLeft() + getPaddingRight();
        int paddingTop2 = measuredHeight2 + getPaddingTop() + getPaddingBottom();
        if (mode4 != 1073741824) {
            size6 = paddingTop2;
        }
        if (mode3 != 1073741824) {
            size5 = paddingLeft;
        }
        setMeasuredDimension(size5, size6);
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (!CollectionsKt___CollectionsKt.contains(this.a, view)) {
            return false;
        }
        return super.drawChild(canvas, view, j);
    }
}
