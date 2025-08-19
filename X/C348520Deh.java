package X;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Deh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C348520Deh extends FrameLayout implements InterfaceC349250Dfs, InterfaceC2161508Sc {
    public final boolean a;
    public final int b;
    public final int c;
    public final int d;
    public List<C348730Df2> e;
    public C348730Df2 f;
    public boolean g;
    public int h;
    public int i;
    public C348550Dek j;
    public InterfaceC349100Dfd k;
    public final SparseArray<List<View>> l;

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList<Integer> f1524m;

    @Override // X.InterfaceC349250Dfs
    public C348730Df2 getCheckedItemViewInfo() {
        return this.f;
    }

    public final void setOnItemCheckedListener(InterfaceC349100Dfd onItemCheckedListener) {
        Intrinsics.checkNotNullParameter(onItemCheckedListener, "onItemCheckedListener");
        this.k = onItemCheckedListener;
    }

    public final void LIZIZ(int i) {
        if (i == 0) {
            C348730Df2 c348730Df2 = this.f;
            if (c348730Df2 != null) {
                LIZ(c348730Df2);
                return;
            }
            return;
        }
        int i2 = i - 1;
        if (i2 >= this.e.size()) {
            return;
        }
        if (this.f != null && Intrinsics.areEqual(this.e.get(i2), this.f)) {
            return;
        }
        LIZ(this.e.get(i2));
    }

    public final void LIZJ(String str) {
        int childCount = getChildCount();
        for (int i = this.h; i < childCount; i++) {
            View childAt = getChildAt(i);
            Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type com.bytedance.android.ec.common.impl.sku.view.SpecItemOptimizeView");
            C348660Dev c348660Dev = (C348660Dev) childAt;
            int i2 = i - this.h;
            if (i2 < this.e.size()) {
                c348660Dev.D1(this.e.get(i2), str);
            }
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.sk.v.SpecItemOptimizeLayout", "com_bytedance_android_ec_common_impl_sku_view_SpecItemOptimizeLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setCheckedId(String itemId) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        for (C348730Df2 c348730Df2 : this.e) {
            if (TextUtils.equals(c348730Df2.LIZ, itemId)) {
                this.f = c348730Df2;
                this.g = false;
                LIZJ(itemId);
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0050  */
    @Override // X.InterfaceC2161508Sc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C348730Df2 r5) {
        /*
            r4 = this;
            java.lang.String r0 = "itemViewInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            boolean r0 = r4.a
            if (r0 == 0) goto L4f
            boolean r0 = r5.LJII
            if (r0 == 0) goto L4f
            X.0Df2 r0 = r4.f
            r3 = 0
            if (r0 == 0) goto L50
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r1 = r0.LIZ
            java.lang.String r0 = r5.LIZ
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L50
            r0 = 0
            r4.f = r0
            r4.g = r3
            r4.LIZJ(r0)
        L27:
            X.0Dek r0 = r4.j
            if (r0 == 0) goto L32
            android.widget.TextView r1 = r0.f
            r0 = 8
            r1.setVisibility(r0)
        L32:
            X.0Dfd r0 = r4.k
            if (r0 == 0) goto L39
            r0.LIZ()
        L39:
            X.0Dfd r2 = r4.k
            if (r2 == 0) goto L44
            int r1 = r4.i
            X.0Df2 r0 = r4.f
            r2.LIZLLL(r1, r0, r3)
        L44:
            X.0Df2 r0 = r4.f
            if (r0 == 0) goto L4f
            X.0Dfd r0 = r4.k
            if (r0 == 0) goto L4f
            r0.LIZIZ()
        L4f:
            return
        L50:
            boolean r0 = r5.LJII
            if (r0 == 0) goto L27
            r4.f = r5
            r0 = 1
            r4.g = r0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)
            java.lang.String r0 = r5.LIZ
            r4.LIZJ(r0)
            X.0Dfd r1 = r4.k
            if (r1 == 0) goto L27
            int r0 = r4.i
            r1.LIZJ(r0)
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C348520Deh.LIZ(X.0Df2):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C348520Deh(Context context, boolean z) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = z;
        this.e = CollectionsKt__CollectionsKt.emptyList();
        this.i = -1;
        this.l = new SparseArray<>();
        this.f1524m = new ArrayList<>();
        this.d = (int) UIUtils.dip2Px(getContext().getApplicationContext(), 0.0f);
        this.c = (int) UIUtils.dip2Px(getContext().getApplicationContext(), 4.0f);
        this.b = (int) UIUtils.dip2Px(getContext().getApplicationContext(), 4.0f);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int childCount = getChildCount();
        if (childCount == 0) {
            return;
        }
        this.l.clear();
        this.f1524m.clear();
        int iIntValue = 0;
        int measuredHeight = getChildAt(0).getMeasuredHeight();
        int measuredWidth = getMeasuredWidth();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = this.h; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            int measuredWidth2 = childAt.getMeasuredWidth();
            i3 += measuredWidth2;
            if (i4 > 0) {
                i3 += this.c;
            }
            if (i3 > measuredWidth) {
                i5++;
                i4 = 0;
                i3 = measuredWidth2;
            }
            List<View> arrayList = this.l.get(i5);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.l.put(i5, arrayList);
            }
            Intrinsics.checkNotNull(childAt);
            arrayList.add(childAt);
            i4++;
        }
        int size = this.l.size();
        for (int i7 = 0; i7 < size; i7++) {
            Iterator<View> it = this.l.get(i7).iterator();
            int iMax = 0;
            while (it.hasNext()) {
                iMax = Math.max(iMax, it.next().getMeasuredHeight());
            }
            this.f1524m.add(Integer.valueOf(iMax));
        }
        Iterator<Integer> it2 = this.f1524m.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Integer next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            iIntValue += next.intValue();
        }
        setMeasuredDimension(measuredWidth, measuredHeight + this.d + iIntValue + ((this.l.size() - 1) * this.b));
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int iIntValue;
        int i5;
        if (getChildCount() == 0) {
            return;
        }
        View childAt = getChildAt(0);
        int measuredWidth = childAt.getMeasuredWidth();
        int measuredHeight = childAt.getMeasuredHeight();
        childAt.layout(0, 0, measuredWidth, measuredHeight);
        int size = this.l.size();
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            List<View> list = this.l.get(i7);
            int size2 = list.size();
            if (i7 == 0) {
                iIntValue = this.d + measuredHeight;
            } else {
                iIntValue = this.f1524m.get(i7 - 1).intValue() + this.b;
            }
            i6 += iIntValue;
            int i8 = 0;
            for (int i9 = 0; i9 < size2; i9++) {
                View view = list.get(i9);
                int measuredWidth2 = view.getMeasuredWidth();
                int measuredHeight2 = view.getMeasuredHeight();
                if (i9 > 0) {
                    i5 = (this.c * i9) + i8;
                } else {
                    i5 = 0;
                }
                view.layout(i5, i6, measuredWidth2 + i5, measuredHeight2 + i6);
                i8 += measuredWidth2;
            }
        }
    }
}
