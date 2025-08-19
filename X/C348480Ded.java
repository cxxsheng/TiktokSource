package X;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ded, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C348480Ded extends FrameLayout implements InterfaceC349270Dfu, InterfaceC2161608Sd {
    public final int a;
    public boolean b;
    public int c;
    public int d;
    public int e;
    public int f;
    public final int g;
    public List<C348780Df7> h;
    public C348780Df7 i;
    public boolean j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC349090Dfc f1523m;
    public final SparseArray<List<View>> n;
    public final ArrayList<Integer> o;
    public C09AS p;

    @Override // X.InterfaceC349270Dfu
    public C348780Df7 getCheckedItemViewInfo() {
        return this.i;
    }

    public final C09AS getMGroupTitleLayout() {
        return this.p;
    }

    public final void setCheckedItemViewInfo(C348780Df7 c348780Df7) {
        this.i = c348780Df7;
    }

    public final void setMGroupTitleLayout(C09AS c09as) {
        this.p = c09as;
    }

    public final void setOnItemCheckedListener(InterfaceC349090Dfc onItemCheckedListener) {
        Intrinsics.checkNotNullParameter(onItemCheckedListener, "onItemCheckedListener");
        this.f1523m = onItemCheckedListener;
    }

    public final int LIZJ(float f) {
        return (int) UIUtils.dip2Px(getContext().getApplicationContext(), f);
    }

    public final void LJ(String str) {
        int childCount = getChildCount();
        for (int i = this.k; i < childCount; i++) {
            View childAt = getChildAt(i);
            Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type android.widget.TextView");
            TextView textView = (TextView) childAt;
            int i2 = i - this.k;
            if (i2 < this.h.size()) {
                LIZIZ(textView, this.h.get(i2), str);
            }
        }
    }

    public final void LJFF(String str) {
        int childCount = getChildCount();
        for (int i = this.k; i < childCount; i++) {
            View childAt = getChildAt(i);
            Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type com.bytedance.android.ec.common.impl.sku.view.SpecItemView");
            C348570Dem c348570Dem = (C348570Dem) childAt;
            int i2 = i - this.k;
            if (i2 < this.h.size()) {
                c348570Dem.LJIJJLI(this.h.get(i2), str);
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.com.im.sk.v.SpecItemLayout", "com_bytedance_android_ec_common_impl_sku_view_SpecItemLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setCheckedId(String itemId) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        for (C348780Df7 c348780Df7 : this.h) {
            if (TextUtils.equals(c348780Df7.LIZ, itemId)) {
                this.i = c348780Df7;
                this.j = false;
                LJ(itemId);
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    @Override // X.InterfaceC2161608Sd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C348780Df7 r5) {
        /*
            r4 = this;
            java.lang.String r0 = "itemViewInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            boolean r0 = r4.b
            if (r0 == 0) goto L30
            boolean r0 = r5.LJ
            if (r0 == 0) goto L30
            X.0Df7 r0 = r4.i
            if (r0 == 0) goto L31
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.String r1 = r0.LIZ
            java.lang.String r0 = r5.LIZ
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 == 0) goto L31
            r0 = 0
            r4.LJFF(r0)
            r4.i = r0
        L24:
            X.0Dfc r3 = r4.f1523m
            if (r3 == 0) goto L30
            int r2 = r4.l
            X.0Df7 r1 = r4.i
            r0 = 0
            r3.LIZLLL(r2, r1, r0)
        L30:
            return
        L31:
            boolean r0 = r5.LJ
            if (r0 == 0) goto L24
            java.lang.String r0 = r5.LIZ
            r4.LJFF(r0)
            r4.i = r5
            X.0Dfc r1 = r4.f1523m
            if (r1 == 0) goto L24
            int r0 = r4.l
            r1.LIZJ(r0)
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C348480Ded.LIZ(X.0Df7):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C348480Ded(Context context, boolean z) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = 4;
        this.b = z;
        this.h = CollectionsKt__CollectionsKt.emptyList();
        this.l = -1;
        this.n = new SparseArray<>();
        this.o = new ArrayList<>();
        this.g = LIZJ(12.0f);
        this.f = (int) UIUtils.dip2Px(context, 6.0f);
        PluginResourcesKt.color(context, R.color.__res_0x7f0608ab);
        this.d = LIZJ(8.0f);
        this.e = LIZJ(16.0f);
        this.c = LIZJ(8.0f);
    }

    public final C348780Df7 LIZLLL(String[] arrayOfStrings, C348490Dee c348490Dee) {
        boolean z;
        C348570Dem c348570Dem;
        Intrinsics.checkNotNullParameter(arrayOfStrings, "arrayOfStrings");
        if (c348490Dee == null) {
            return null;
        }
        Object[] objArrCopyOf = Arrays.copyOf(arrayOfStrings, arrayOfStrings.length);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
        String[] strArr = (String[]) objArrCopyOf;
        int size = this.h.size();
        for (int i = 0; i < size; i++) {
            C348780Df7 c348780Df7 = this.h.get(i);
            strArr[this.l] = c348780Df7.LIZ;
            if (c348490Dee.LIZ(strArr)) {
                z = true;
            } else {
                z = false;
            }
            c348780Df7.LJ = z;
            if (z) {
                View childAt = getChildAt(i + 1);
                if ((childAt instanceof C348570Dem) && (c348570Dem = (C348570Dem) childAt) != null) {
                    c348570Dem.LJIJJLI(c348780Df7, c348780Df7.LIZ);
                    this.i = c348780Df7;
                }
                return c348780Df7;
            }
        }
        return null;
    }

    public final void LJI(String[] checkIdArray, C348490Dee c348490Dee) {
        C348570Dem c348570Dem;
        Intrinsics.checkNotNullParameter(checkIdArray, "checkIdArray");
        Object[] objArrCopyOf = Arrays.copyOf(checkIdArray, checkIdArray.length);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
        String[] strArr = (String[]) objArrCopyOf;
        int childCount = getChildCount();
        for (int i = this.k; i < childCount; i++) {
            int i2 = i - this.k;
            if (c348490Dee != null && i2 < this.h.size()) {
                C348780Df7 c348780Df7 = this.h.get(i2);
                strArr[this.l] = c348780Df7.LIZ;
                c348780Df7.LJ = c348490Dee.LIZ(strArr);
                View childAt = getChildAt(i);
                String str = null;
                if (childAt instanceof C348570Dem) {
                    c348570Dem = (C348570Dem) childAt;
                } else {
                    c348570Dem = null;
                }
                if (TextUtils.equals(checkIdArray[this.l], c348780Df7.LIZ) && !c348780Df7.LJ) {
                    if (c348570Dem != null) {
                        c348570Dem.LJIJJLI(c348780Df7, null);
                    }
                    this.i = null;
                } else if (c348570Dem != null) {
                    C348780Df7 c348780Df72 = this.i;
                    if (c348780Df72 != null) {
                        str = c348780Df72.LIZ;
                    }
                    c348570Dem.LJIJJLI(c348780Df7, str);
                }
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        int childCount = getChildCount();
        if (childCount == 0) {
            return;
        }
        this.n.clear();
        this.o.clear();
        int iIntValue = 0;
        int measuredHeight = getChildAt(0).getMeasuredHeight();
        int measuredWidth = getMeasuredWidth();
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = this.k; i6 < childCount; i6++) {
            View childAt = getChildAt(i6);
            int measuredWidth2 = childAt.getMeasuredWidth();
            i3 += measuredWidth2;
            if (i4 > 0) {
                i3 += this.d;
            }
            if (i3 > measuredWidth) {
                i5++;
                i4 = 0;
                i3 = measuredWidth2;
            }
            List<View> arrayList = this.n.get(i5);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.n.put(i5, arrayList);
            }
            Intrinsics.checkNotNull(childAt);
            arrayList.add(childAt);
            i4++;
        }
        int size = this.n.size();
        for (int i7 = 0; i7 < size; i7++) {
            Iterator<View> it = this.n.get(i7).iterator();
            int iMax = 0;
            while (it.hasNext()) {
                iMax = Math.max(iMax, it.next().getMeasuredHeight());
            }
            this.o.add(Integer.valueOf(iMax));
        }
        Iterator<Integer> it2 = this.o.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        while (it2.hasNext()) {
            Integer next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            iIntValue += next.intValue();
        }
        setMeasuredDimension(measuredWidth, measuredHeight + this.g + iIntValue + ((this.n.size() - 1) * this.c));
    }

    public final void LIZIZ(TextView textView, C348780Df7 c348780Df7, String str) {
        if (this.b && c348780Df7.LJ) {
            if (this.i != null && TextUtils.equals(str, c348780Df7.LIZ)) {
                if (this.a == 4) {
                    textView.setBackgroundResource(R.drawable.__res_0x7f085a9f);
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    textView.setTextColor(PluginResourcesKt.color(context, R.color.__res_0x7f061a21));
                    return;
                }
                textView.setBackgroundResource(R.drawable.__res_0x7f085a8d);
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                textView.setTextColor(PluginResourcesKt.color(context2, R.color.__res_0x7f060800));
                return;
            }
            if (this.a == 4) {
                textView.setBackgroundResource(R.drawable.__res_0x7f085aa1);
                Context context3 = getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                textView.setTextColor(PluginResourcesKt.color(context3, R.color.__res_0x7f061a4e));
                return;
            }
            textView.setBackgroundResource(R.drawable.__res_0x7f085aa5);
            Context context4 = getContext();
            Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
            textView.setTextColor(PluginResourcesKt.color(context4, R.color.__res_0x7f0608ad));
            return;
        }
        if (this.a == 4) {
            textView.setBackgroundResource(R.drawable.__res_0x7f085aa1);
        } else {
            textView.setBackgroundResource(R.drawable.__res_0x7f085aa5);
        }
        Context context5 = getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        textView.setTextColor(PluginResourcesKt.color(context5, R.color.__res_0x7f061a50));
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
        int size = this.n.size();
        int i6 = 0;
        for (int i7 = 0; i7 < size; i7++) {
            List<View> list = this.n.get(i7);
            int size2 = list.size();
            if (i7 == 0) {
                iIntValue = this.g + measuredHeight;
            } else {
                iIntValue = this.o.get(i7 - 1).intValue() + this.c;
            }
            i6 += iIntValue;
            int i8 = 0;
            for (int i9 = 0; i9 < size2; i9++) {
                View view = list.get(i9);
                int measuredWidth2 = view.getMeasuredWidth();
                int measuredHeight2 = view.getMeasuredHeight();
                if (i9 > 0) {
                    i5 = (this.d * i9) + i8;
                } else {
                    i5 = 0;
                }
                view.layout(i5, i6, measuredWidth2 + i5, measuredHeight2 + i6);
                i8 += measuredWidth2;
            }
        }
    }
}
