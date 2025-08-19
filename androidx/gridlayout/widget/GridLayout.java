package androidx.gridlayout.widget;

import X.AbstractC2351801Gv1;
import X.C0XNL;
import X.C1GHV;
import X.C2351751Guw;
import X.C2351761Gux;
import X.C2351781Guz;
import X.C2351811Gv2;
import X.C2351831Gv4;
import X.C2351851Gv6;
import X.C2351861Gv7;
import X.C2351871Gv8;
import X.C2351881Gv9;
import X.C2351891GvA;
import X.C2351901GvB;
import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.LogPrinter;
import android.util.Pair;
import android.util.Printer;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.gridlayout.widget.GridLayout;
import androidx.legacy.widget.Space;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.memoryx.StringBuilderCache;
import defpackage.v2;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;

/* loaded from: classes48.dex */
public class GridLayout extends ViewGroup {
    public static final Printer i = new LogPrinter(3, GridLayout.class.getName());
    public static final C2351901GvB j = new Printer() { // from class: X.1GvB
        @Override // android.util.Printer
        public final void println(String str) {
        }
    };
    public static final int k = 3;
    public static final int l = 4;

    /* renamed from: m, reason: collision with root package name */
    public static final int f5093m = 1;
    public static final int n = 6;
    public static final int o = 5;
    public static final int p = 2;
    public static final C2351861Gv7 q = new AbstractC2351801Gv1() { // from class: X.1Gv7
        @Override // X.AbstractC2351801Gv1
        public final int LIZ(int i2, int i3, View view) {
            return Integer.MIN_VALUE;
        }

        @Override // X.AbstractC2351801Gv1
        public final String LIZJ() {
            return "UNDEFINED";
        }

        @Override // X.AbstractC2351801Gv1
        public final int LIZLLL(int i2, View view) {
            return Integer.MIN_VALUE;
        }
    };
    public static final C2351871Gv8 r;
    public static final C2351881Gv9 s;

    /* renamed from: t, reason: collision with root package name */
    public static final C2351871Gv8 f5094t;
    public static final C2351881Gv9 u;
    public static final C2351811Gv2 v;
    public static final C2351811Gv2 w;
    public static final C2351851Gv6 x;
    public static final C2351831Gv4 y;
    public static final C2351891GvA z;
    public final C2351751Guw a;
    public final C2351751Guw b;
    public int c;
    public boolean d;
    public int e;
    public final int f;
    public int g;
    public Printer h;

    public int getAlignmentMode() {
        return this.e;
    }

    public int getOrientation() {
        return this.c;
    }

    public Printer getPrinter() {
        return this.h;
    }

    public boolean getUseDefaultMargins() {
        return this.d;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams();
    }

    public int getColumnCount() {
        return this.a.LJFF();
    }

    public int getRowCount() {
        return this.b.LJFF();
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        super.requestLayout();
        LJII();
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams {
        public static final int LIZIZ = 1;
        public Spec LIZ;
        public Spec columnSpec;

        public final int hashCode() {
            return (this.LIZ.hashCode() * 31) + this.columnSpec.hashCode();
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LayoutParams() {
            super(-2, -2);
            Spec spec = Spec.UNDEFINED;
            this.LIZ = spec;
            this.columnSpec = spec;
            setMargins(Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);
            this.LIZ = spec;
            this.columnSpec = spec;
        }

        public LayoutParams(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            Spec spec = Spec.UNDEFINED;
            this.LIZ = spec;
            this.columnSpec = spec;
        }

        public void setGravity(int i) {
            this.LIZ = this.LIZ.copyWriteAlignment(GridLayout.LIZLLL(i, false));
            this.columnSpec = this.columnSpec.copyWriteAlignment(GridLayout.LIZLLL(i, true));
        }

        public LayoutParams(LayoutParams layoutParams) {
            super((ViewGroup.MarginLayoutParams) layoutParams);
            Spec spec = Spec.UNDEFINED;
            this.LIZ = spec;
            this.columnSpec = spec;
            this.LIZ = layoutParams.LIZ;
            this.columnSpec = layoutParams.columnSpec;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            LayoutParams layoutParams = (LayoutParams) obj;
            if (this.columnSpec.equals(layoutParams.columnSpec) && this.LIZ.equals(layoutParams.LIZ)) {
                return true;
            }
            return false;
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            Spec spec = Spec.UNDEFINED;
            this.LIZ = spec;
            this.columnSpec = spec;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            Spec spec = Spec.UNDEFINED;
            this.LIZ = spec;
            this.columnSpec = spec;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.layout_width, R.attr.layout_height, R.attr.layout_margin, R.attr.layout_marginLeft, R.attr.layout_marginTop, R.attr.layout_marginRight, R.attr.layout_marginBottom, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407e2, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407e3, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407e4, com.ss.android.ugc.aweme.R.attr.__res_0x7f040802, com.ss.android.ugc.aweme.R.attr.__res_0x7f040808, com.ss.android.ugc.aweme.R.attr.__res_0x7f040809, com.ss.android.ugc.aweme.R.attr.__res_0x7f04080a});
            try {
                int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, Integer.MIN_VALUE);
                ((ViewGroup.MarginLayoutParams) this).leftMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, dimensionPixelSize);
                ((ViewGroup.MarginLayoutParams) this).topMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, dimensionPixelSize);
                ((ViewGroup.MarginLayoutParams) this).rightMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, dimensionPixelSize);
                ((ViewGroup.MarginLayoutParams) this).bottomMargin = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, dimensionPixelSize);
                typedArrayObtainStyledAttributes.recycle();
                typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.layout_width, R.attr.layout_height, R.attr.layout_margin, R.attr.layout_marginLeft, R.attr.layout_marginTop, R.attr.layout_marginRight, R.attr.layout_marginBottom, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407e2, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407e3, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407e4, com.ss.android.ugc.aweme.R.attr.__res_0x7f040802, com.ss.android.ugc.aweme.R.attr.__res_0x7f040808, com.ss.android.ugc.aweme.R.attr.__res_0x7f040809, com.ss.android.ugc.aweme.R.attr.__res_0x7f04080a});
                try {
                    int i = typedArrayObtainStyledAttributes.getInt(10, 0);
                    int i2 = typedArrayObtainStyledAttributes.getInt(7, Integer.MIN_VALUE);
                    int i3 = LIZIZ;
                    this.columnSpec = GridLayout.LJIIJJI(i2, typedArrayObtainStyledAttributes.getInt(8, i3), GridLayout.LIZLLL(i, true), typedArrayObtainStyledAttributes.getFloat(9, 0.0f));
                    this.LIZ = GridLayout.LJIIJJI(typedArrayObtainStyledAttributes.getInt(11, Integer.MIN_VALUE), typedArrayObtainStyledAttributes.getInt(12, i3), GridLayout.LIZLLL(i, false), typedArrayObtainStyledAttributes.getFloat(13, 0.0f));
                } finally {
                }
            } finally {
            }
        }

        @Override // android.view.ViewGroup.LayoutParams
        public final void setBaseAttributes(TypedArray typedArray, int i, int i2) {
            ((ViewGroup.MarginLayoutParams) this).width = typedArray.getLayoutDimension(i, -2);
            ((ViewGroup.MarginLayoutParams) this).height = typedArray.getLayoutDimension(i2, -2);
        }
    }

    public static class Spec {
        public static final Spec UNDEFINED = GridLayout.LJIIJJI(Integer.MIN_VALUE, 1, GridLayout.q, 0.0f);
        public final AbstractC2351801Gv1 alignment;
        public final C2351781Guz span;
        public final boolean startDefined;
        public final float weight;

        public int hashCode() {
            return (this.span.hashCode() * 31) + this.alignment.hashCode();
        }

        public final int getFlexibility() {
            if (this.alignment == GridLayout.q && this.weight == 0.0f) {
                return 0;
            }
            return 2;
        }

        public final Spec copyWriteAlignment(AbstractC2351801Gv1 abstractC2351801Gv1) {
            return new Spec(this.startDefined, this.span, abstractC2351801Gv1, this.weight);
        }

        public final Spec copyWriteSpan(C2351781Guz c2351781Guz) {
            return new Spec(this.startDefined, c2351781Guz, this.alignment, this.weight);
        }

        public AbstractC2351801Gv1 getAbsoluteAlignment(boolean z) {
            AbstractC2351801Gv1 abstractC2351801Gv1 = this.alignment;
            if (abstractC2351801Gv1 != GridLayout.q) {
                return abstractC2351801Gv1;
            }
            if (this.weight == 0.0f) {
                if (z) {
                    return GridLayout.f5094t;
                }
                return GridLayout.y;
            }
            return GridLayout.z;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            Spec spec = (Spec) obj;
            if (this.alignment.equals(spec.alignment) && this.span.equals(spec.span)) {
                return true;
            }
            return false;
        }

        public Spec(boolean z, C2351781Guz c2351781Guz, AbstractC2351801Gv1 abstractC2351801Gv1, float f) {
            this.startDefined = z;
            this.span = c2351781Guz;
            this.alignment = abstractC2351801Gv1;
            this.weight = f;
        }

        public Spec(boolean z, int i, int i2, AbstractC2351801Gv1 abstractC2351801Gv1, float f) {
            this(z, new C2351781Guz(i, i2 + i), abstractC2351801Gv1, f);
        }
    }

    /* loaded from: classes47.dex */
    public static final class Assoc<K, V> extends ArrayList<Pair<K, V>> {
        public final Class<K> keyType;
        public final Class<V> valueType;

        public C1GHV<K, V> pack() {
            int size = size();
            Object[] objArr = (Object[]) Array.newInstance((Class<?>) this.keyType, size);
            Object[] objArr2 = (Object[]) Array.newInstance((Class<?>) this.valueType, size);
            for (int i = 0; i < size; i++) {
                objArr[i] = get(i).first;
                objArr2[i] = get(i).second;
            }
            return new C1GHV<>(objArr, objArr2);
        }

        public Assoc(Class<K> cls, Class<V> cls2) {
            this.keyType = cls;
            this.valueType = cls2;
        }

        public static <K, V> Assoc<K, V> of(Class<K> cls, Class<V> cls2) {
            return new Assoc<>(cls, cls2);
        }

        public void put(K k, V v) {
            add(Pair.create(k, v));
        }
    }

    public final int LIZIZ() {
        int childCount = getChildCount();
        int iHashCode = 1;
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() != 8) {
                iHashCode = (iHashCode * 31) + ((LayoutParams) childAt.getLayoutParams()).hashCode();
            }
        }
        return iHashCode;
    }

    public final void LJII() {
        this.g = 0;
        C2351751Guw c2351751Guw = this.a;
        if (c2351751Guw != null) {
            c2351751Guw.LJIIJJI();
        }
        C2351751Guw c2351751Guw2 = this.b;
        if (c2351751Guw2 != null) {
            c2351751Guw2.LJIIJJI();
        }
        C2351751Guw c2351751Guw3 = this.a;
        if (c2351751Guw3 != null && this.b != null) {
            c2351751Guw3.LJIIL();
            this.b.LJIIL();
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.1Gv2] */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.1Gv6] */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.1Gv4] */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.1GvA] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.1GvB] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.1Gv7] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.1Gv2] */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.1Gv1, X.1Gv9] */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.1Gv1, X.1Gv8] */
    static {
        final ?? r2 = new AbstractC2351801Gv1() { // from class: X.1Gv8
            @Override // X.AbstractC2351801Gv1
            public final int LIZ(int i2, int i3, View view) {
                return 0;
            }

            @Override // X.AbstractC2351801Gv1
            public final String LIZJ() {
                return "LEADING";
            }

            @Override // X.AbstractC2351801Gv1
            public final int LIZLLL(int i2, View view) {
                return 0;
            }
        };
        final ?? r1 = new AbstractC2351801Gv1() { // from class: X.1Gv9
            @Override // X.AbstractC2351801Gv1
            public final int LIZ(int i2, int i3, View view) {
                return i2;
            }

            @Override // X.AbstractC2351801Gv1
            public final String LIZJ() {
                return "TRAILING";
            }

            @Override // X.AbstractC2351801Gv1
            public final int LIZLLL(int i2, View view) {
                return i2;
            }
        };
        r = r2;
        s = r1;
        f5094t = r2;
        u = r1;
        v = new AbstractC2351801Gv1() { // from class: X.1Gv2
            @Override // X.AbstractC2351801Gv1
            public final String LIZJ() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SWITCHING[L:");
                sb.append(r2.LIZJ());
                sb.append(", R:");
                sb.append(r1.LIZJ());
                sb.append("]");
                return StringBuilderCache.release(sb);
            }

            @Override // X.AbstractC2351801Gv1
            public final int LIZLLL(int i2, View view) {
                AbstractC2351801Gv1 abstractC2351801Gv1;
                if (ViewCompat.getLayoutDirection(view) == 1) {
                    abstractC2351801Gv1 = r1;
                } else {
                    abstractC2351801Gv1 = r2;
                }
                return abstractC2351801Gv1.LIZLLL(i2, view);
            }

            @Override // X.AbstractC2351801Gv1
            public final int LIZ(int i2, int i3, View view) {
                AbstractC2351801Gv1 abstractC2351801Gv1;
                if (ViewCompat.getLayoutDirection(view) == 1) {
                    abstractC2351801Gv1 = r1;
                } else {
                    abstractC2351801Gv1 = r2;
                }
                return abstractC2351801Gv1.LIZ(i2, i3, view);
            }
        };
        w = new AbstractC2351801Gv1() { // from class: X.1Gv2
            @Override // X.AbstractC2351801Gv1
            public final String LIZJ() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SWITCHING[L:");
                sb.append(r1.LIZJ());
                sb.append(", R:");
                sb.append(r2.LIZJ());
                sb.append("]");
                return StringBuilderCache.release(sb);
            }

            @Override // X.AbstractC2351801Gv1
            public final int LIZLLL(int i2, View view) {
                AbstractC2351801Gv1 abstractC2351801Gv1;
                if (ViewCompat.getLayoutDirection(view) == 1) {
                    abstractC2351801Gv1 = r2;
                } else {
                    abstractC2351801Gv1 = r1;
                }
                return abstractC2351801Gv1.LIZLLL(i2, view);
            }

            @Override // X.AbstractC2351801Gv1
            public final int LIZ(int i2, int i3, View view) {
                AbstractC2351801Gv1 abstractC2351801Gv1;
                if (ViewCompat.getLayoutDirection(view) == 1) {
                    abstractC2351801Gv1 = r2;
                } else {
                    abstractC2351801Gv1 = r1;
                }
                return abstractC2351801Gv1.LIZ(i2, i3, view);
            }
        };
        x = new AbstractC2351801Gv1() { // from class: X.1Gv6
            @Override // X.AbstractC2351801Gv1
            public final int LIZ(int i2, int i3, View view) {
                return i2 >> 1;
            }

            @Override // X.AbstractC2351801Gv1
            public final String LIZJ() {
                return "CENTER";
            }

            @Override // X.AbstractC2351801Gv1
            public final int LIZLLL(int i2, View view) {
                return i2 >> 1;
            }
        };
        y = new AbstractC2351801Gv1() { // from class: X.1Gv4
            @Override // X.AbstractC2351801Gv1
            public final String LIZJ() {
                return "BASELINE";
            }

            @Override // X.AbstractC2351801Gv1
            public final int LIZLLL(int i2, View view) {
                return 0;
            }

            @Override // X.AbstractC2351801Gv1
            public final C2351761Gux LIZIZ() {
                return new C2351761Gux() { // from class: X.1Gv3
                    public int LIZLLL;

                    @Override // X.C2351761Gux
                    public final void LIZJ() {
                        super.LIZJ();
                        this.LIZLLL = Integer.MIN_VALUE;
                    }

                    @Override // X.C2351761Gux
                    public final int LIZLLL(boolean z2) {
                        return Math.max(super.LIZLLL(z2), this.LIZLLL);
                    }

                    @Override // X.C2351761Gux
                    public final void LIZIZ(int i2, int i3) {
                        super.LIZIZ(i2, i3);
                        this.LIZLLL = Math.max(this.LIZLLL, i2 + i3);
                    }

                    @Override // X.C2351761Gux
                    public final int LIZ(GridLayout gridLayout, View view, AbstractC2351801Gv1 abstractC2351801Gv1, int i2, boolean z2) {
                        return Math.max(0, super.LIZ(gridLayout, view, abstractC2351801Gv1, i2, z2));
                    }
                };
            }

            @Override // X.AbstractC2351801Gv1
            public final int LIZ(int i2, int i3, View view) {
                if (view.getVisibility() == 8) {
                    return 0;
                }
                int baseline = view.getBaseline();
                if (baseline == -1) {
                    return Integer.MIN_VALUE;
                }
                return baseline;
            }
        };
        z = new AbstractC2351801Gv1() { // from class: X.1GvA
            @Override // X.AbstractC2351801Gv1
            public final int LIZ(int i2, int i3, View view) {
                return Integer.MIN_VALUE;
            }

            @Override // X.AbstractC2351801Gv1
            public final String LIZJ() {
                return "FILL";
            }

            @Override // X.AbstractC2351801Gv1
            public final int LIZLLL(int i2, View view) {
                return 0;
            }

            @Override // X.AbstractC2351801Gv1
            public final int LJ(int i2, int i3) {
                return i3;
            }
        };
    }

    public final void LIZJ() {
        boolean z2;
        C2351751Guw c2351751Guw;
        Spec spec;
        Spec spec2;
        int iMin;
        int i2 = this.g;
        if (i2 == 0) {
            if (this.c == 0) {
                z2 = true;
                c2351751Guw = this.a;
            } else {
                z2 = false;
                c2351751Guw = this.b;
            }
            int i3 = c2351751Guw.LIZIZ;
            if (i3 == Integer.MIN_VALUE) {
                i3 = 0;
            }
            int[] iArr = new int[i3];
            int childCount = getChildCount();
            int i4 = 0;
            int i5 = 0;
            for (int i6 = 0; i6 < childCount; i6++) {
                LayoutParams layoutParams = (LayoutParams) getChildAt(i6).getLayoutParams();
                if (z2) {
                    spec = layoutParams.LIZ;
                } else {
                    spec = layoutParams.columnSpec;
                }
                C2351781Guz c2351781Guz = spec.span;
                boolean z3 = spec.startDefined;
                int i7 = c2351781Guz.LIZIZ;
                int i8 = c2351781Guz.LIZ;
                int i9 = i7 - i8;
                if (z3) {
                    i4 = i8;
                }
                if (z2) {
                    spec2 = layoutParams.columnSpec;
                } else {
                    spec2 = layoutParams.LIZ;
                }
                C2351781Guz c2351781Guz2 = spec2.span;
                boolean z4 = spec2.startDefined;
                int i10 = c2351781Guz2.LIZIZ;
                int i11 = c2351781Guz2.LIZ;
                int iMin2 = i10 - i11;
                if (i3 != 0) {
                    if (z4) {
                        iMin = Math.min(i11, i3);
                    } else {
                        iMin = 0;
                    }
                    iMin2 = Math.min(iMin2, i3 - iMin);
                }
                if (z4) {
                    i5 = c2351781Guz2.LIZ;
                }
                if (i3 != 0) {
                    if (!z3 || !z4) {
                        while (true) {
                            int i12 = i5 + iMin2;
                            if (i12 <= i3) {
                                for (int i13 = i5; i13 < i12; i13++) {
                                    if (iArr[i13] <= i4) {
                                    }
                                }
                                break;
                            }
                            if (z4) {
                                i4++;
                            } else if (i12 <= i3) {
                                i5++;
                            } else {
                                i4++;
                                i5 = 0;
                            }
                        }
                    }
                    Arrays.fill(iArr, Math.min(i5, i3), Math.min(i5 + iMin2, i3), i4 + i9);
                }
                if (z2) {
                    LJIIJ(layoutParams, i4, i9, i5, iMin2);
                } else {
                    LJIIJ(layoutParams, i5, iMin2, i4, i9);
                }
                i5 += iMin2;
            }
            this.g = LIZIZ();
            return;
        }
        if (i2 != LIZIZ()) {
            this.h.println("The fields of some layout parameters were modified in between layout operations. Check the javadoc for GridLayout.LayoutParams#rowSpec.");
            LJII();
            LIZJ();
        }
    }

    public GridLayout(Context context) {
        this(context, null);
    }

    public void setAlignmentMode(int i2) {
        this.e = i2;
        requestLayout();
    }

    public void setPrinter(Printer printer) {
        if (printer == null) {
            printer = j;
        }
        this.h = printer;
    }

    public void setUseDefaultMargins(boolean z2) {
        this.d = z2;
        requestLayout();
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (!(layoutParams instanceof LayoutParams)) {
            return false;
        }
        LayoutParams layoutParams2 = (LayoutParams) layoutParams;
        LIZ(layoutParams2, true);
        LIZ(layoutParams2, false);
        return true;
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    public void setColumnCount(int i2) {
        this.a.LJIILIIL(i2);
        LJII();
        requestLayout();
    }

    public void setColumnOrderPreserved(boolean z2) {
        C2351751Guw c2351751Guw = this.a;
        c2351751Guw.LJIJJ = z2;
        c2351751Guw.LJIIJJI();
        LJII();
        requestLayout();
    }

    public void setOrientation(int i2) {
        if (this.c != i2) {
            this.c = i2;
            LJII();
            requestLayout();
        }
    }

    public void setRowCount(int i2) {
        this.b.LJIILIIL(i2);
        LJII();
        requestLayout();
    }

    public void setRowOrderPreserved(boolean z2) {
        C2351751Guw c2351751Guw = this.b;
        c2351751Guw.LJIJJ = z2;
        c2351751Guw.LJIIJJI();
        LJII();
        requestLayout();
    }

    public static void LJI(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(". ");
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof LayoutParams) {
            return new LayoutParams((LayoutParams) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new LayoutParams((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new LayoutParams(layoutParams);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                }
            } catch (Exception unused) {
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public GridLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static AbstractC2351801Gv1 LIZLLL(int i2, boolean z2) {
        int i3;
        int i4;
        if (z2) {
            i3 = 7;
            i4 = 0;
        } else {
            i3 = 112;
            i4 = 4;
        }
        int i5 = (i2 & i3) >> i4;
        if (i5 != 1) {
            if (i5 != 3) {
                if (i5 != 5) {
                    if (i5 != 7) {
                        if (i5 != 8388611) {
                            if (i5 != 8388613) {
                                return q;
                            }
                            return u;
                        }
                        return f5094t;
                    }
                    return z;
                }
                if (z2) {
                    return w;
                }
                return s;
            }
            if (z2) {
                return v;
            }
            return r;
        }
        return x;
    }

    public final void LIZ(LayoutParams layoutParams, boolean z2) {
        String str;
        Spec spec;
        C2351751Guw c2351751Guw;
        if (z2) {
            str = "column";
            spec = layoutParams.columnSpec;
        } else {
            str = "row";
            spec = layoutParams.LIZ;
        }
        C2351781Guz c2351781Guz = spec.span;
        int i2 = c2351781Guz.LIZ;
        if (i2 != Integer.MIN_VALUE && i2 < 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(" indices must be positive");
            LJI(StringBuilderCache.release(sb));
            throw null;
        }
        if (z2) {
            c2351751Guw = this.a;
        } else {
            c2351751Guw = this.b;
        }
        int i3 = c2351751Guw.LIZIZ;
        if (i3 != Integer.MIN_VALUE) {
            int i4 = c2351781Guz.LIZIZ;
            if (i4 <= i3) {
                if (i4 - i2 > i3) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str);
                    sb2.append(" span mustn't exceed the ");
                    sb2.append(str);
                    sb2.append(" count");
                    LJI(StringBuilderCache.release(sb2));
                    throw null;
                }
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(str);
            sb3.append(" indices (start + span) mustn't exceed the ");
            sb3.append(str);
            sb3.append(" count");
            LJI(StringBuilderCache.release(sb3));
            throw null;
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i2, int i3) {
        int iLJIIIZ;
        int iLJIIIZ2;
        LIZJ();
        C2351751Guw c2351751Guw = this.a;
        if (c2351751Guw != null && this.b != null) {
            c2351751Guw.LJIIL();
            this.b.LJIIL();
        }
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize((-paddingLeft) + i2), View.MeasureSpec.getMode(i2));
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize((-paddingTop) + i3), View.MeasureSpec.getMode(i3));
        LJIIIZ(iMakeMeasureSpec, iMakeMeasureSpec2, true);
        if (this.c == 0) {
            iLJIIIZ2 = this.a.LJIIIZ(iMakeMeasureSpec);
            LJIIIZ(iMakeMeasureSpec, iMakeMeasureSpec2, false);
            iLJIIIZ = this.b.LJIIIZ(iMakeMeasureSpec2);
        } else {
            iLJIIIZ = this.b.LJIIIZ(iMakeMeasureSpec2);
            LJIIIZ(iMakeMeasureSpec, iMakeMeasureSpec2, false);
            iLJIIIZ2 = this.a.LJIIIZ(iMakeMeasureSpec);
        }
        setMeasuredDimension(View.resolveSizeAndState(Math.max(iLJIIIZ2 + paddingLeft, getSuggestedMinimumWidth()), i2, 0), View.resolveSizeAndState(Math.max(iLJIIIZ + paddingTop, getSuggestedMinimumHeight()), i3, 0));
    }

    public static Spec spec(int i2, int i3, float f) {
        return LJIIJJI(i2, i3, q, f);
    }

    public final int LJ(View view, boolean z2, boolean z3) {
        C2351751Guw c2351751Guw;
        int[] iArr;
        Spec spec;
        int i2;
        if (this.e == 1) {
            return LJFF(view, z2, z3);
        }
        if (z2) {
            c2351751Guw = this.a;
        } else {
            c2351751Guw = this.b;
        }
        if (z3) {
            if (c2351751Guw.LJIIIZ == null) {
                c2351751Guw.LJIIIZ = new int[c2351751Guw.LJFF() + 1];
            }
            if (!c2351751Guw.LJIIJ) {
                c2351751Guw.LIZJ(true);
                c2351751Guw.LJIIJ = true;
            }
            iArr = c2351751Guw.LJIIIZ;
        } else {
            if (c2351751Guw.LJIIJJI == null) {
                c2351751Guw.LJIIJJI = new int[c2351751Guw.LJFF() + 1];
            }
            if (!c2351751Guw.LJIIL) {
                c2351751Guw.LIZJ(false);
                c2351751Guw.LJIIL = true;
            }
            iArr = c2351751Guw.LJIIJJI;
        }
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (z2) {
            spec = layoutParams.columnSpec;
        } else {
            spec = layoutParams.LIZ;
        }
        C2351781Guz c2351781Guz = spec.span;
        if (z3) {
            i2 = c2351781Guz.LIZ;
        } else {
            i2 = c2351781Guz.LIZIZ;
        }
        return iArr[i2];
    }

    public final int LJFF(View view, boolean z2, boolean z3) {
        int i2;
        C2351751Guw c2351751Guw;
        LayoutParams layoutParams = (LayoutParams) view.getLayoutParams();
        if (z2) {
            if (z3) {
                i2 = ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
            } else {
                i2 = ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
            }
        } else if (z3) {
            i2 = ((ViewGroup.MarginLayoutParams) layoutParams).topMargin;
        } else {
            i2 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        }
        if (i2 == Integer.MIN_VALUE) {
            if (this.d) {
                if (z2) {
                    c2351751Guw = this.a;
                } else {
                    c2351751Guw = this.b;
                }
                if (!z2 || ViewCompat.getLayoutDirection(this) != 1 ? !z3 : z3) {
                    c2351751Guw.LJFF();
                }
                if (view.getClass() != Space.class && view.getClass() != android.widget.Space.class) {
                    return this.f / 2;
                }
                return 0;
            }
            return 0;
        }
        return i2;
    }

    public final void LJIIIZ(int i2, int i3, boolean z2) {
        boolean z3;
        Spec spec;
        C2351751Guw c2351751Guw;
        int childCount = getChildCount();
        for (int i4 = 0; i4 < childCount; i4++) {
            View childAt = getChildAt(i4);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                if (z2) {
                    LJIIIIZZ(childAt, i2, i3, ((ViewGroup.MarginLayoutParams) layoutParams).width, ((ViewGroup.MarginLayoutParams) layoutParams).height);
                } else {
                    if (this.c == 0) {
                        z3 = true;
                        spec = layoutParams.columnSpec;
                    } else {
                        z3 = false;
                        spec = layoutParams.LIZ;
                    }
                    if (spec.getAbsoluteAlignment(z3) == z) {
                        C2351781Guz c2351781Guz = spec.span;
                        if (z3) {
                            c2351751Guw = this.a;
                        } else {
                            c2351751Guw = this.b;
                        }
                        int[] iArrLJII = c2351751Guw.LJII();
                        int iLJ = (iArrLJII[c2351781Guz.LIZIZ] - iArrLJII[c2351781Guz.LIZ]) - (LJ(childAt, z3, true) + LJ(childAt, z3, false));
                        if (z3) {
                            LJIIIIZZ(childAt, i2, i3, iLJ, ((ViewGroup.MarginLayoutParams) layoutParams).height);
                        } else {
                            LJIIIIZZ(childAt, i2, i3, ((ViewGroup.MarginLayoutParams) layoutParams).width, iLJ);
                        }
                    }
                }
            }
        }
    }

    public GridLayout(Context context, AttributeSet attributeSet, int i2) {
        super(context, attributeSet, i2);
        this.a = new C2351751Guw(this, true);
        this.b = new C2351751Guw(this, false);
        this.c = 0;
        this.d = false;
        this.e = 1;
        this.g = 0;
        this.h = i;
        this.f = context.getResources().getDimensionPixelOffset(com.ss.android.ugc.aweme.R.dimen.__res_0x7f07033b);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{com.ss.android.ugc.aweme.R.attr.__res_0x7f04011c, com.ss.android.ugc.aweme.R.attr.__res_0x7f0403d3, com.ss.android.ugc.aweme.R.attr.__res_0x7f0403d4, com.ss.android.ugc.aweme.R.attr.__res_0x7f0407f1, com.ss.android.ugc.aweme.R.attr.__res_0x7f040b46, com.ss.android.ugc.aweme.R.attr.__res_0x7f040b48, com.ss.android.ugc.aweme.R.attr.__res_0x7f040cfa});
        try {
            setRowCount(typedArrayObtainStyledAttributes.getInt(l, Integer.MIN_VALUE));
            setColumnCount(typedArrayObtainStyledAttributes.getInt(f5093m, Integer.MIN_VALUE));
            setOrientation(typedArrayObtainStyledAttributes.getInt(k, 0));
            setUseDefaultMargins(typedArrayObtainStyledAttributes.getBoolean(n, false));
            setAlignmentMode(typedArrayObtainStyledAttributes.getInt(0, 1));
            setRowOrderPreserved(typedArrayObtainStyledAttributes.getBoolean(o, true));
            setColumnOrderPreserved(typedArrayObtainStyledAttributes.getBoolean(p, true));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static Spec LJIIJJI(int i2, int i3, AbstractC2351801Gv1 abstractC2351801Gv1, float f) {
        boolean z2;
        if (i2 != Integer.MIN_VALUE) {
            z2 = true;
        } else {
            z2 = false;
        }
        return new Spec(z2, i2, i3, abstractC2351801Gv1, f);
    }

    public static void LJIIJ(LayoutParams layoutParams, int i2, int i3, int i4, int i5) {
        layoutParams.LIZ = layoutParams.LIZ.copyWriteSpan(new C2351781Guz(i2, i3 + i2));
        layoutParams.columnSpec = layoutParams.columnSpec.copyWriteSpan(new C2351781Guz(i4, i5 + i4));
    }

    public final void LJIIIIZZ(View view, int i2, int i3, int i4, int i5) {
        view.measure(ViewGroup.getChildMeasureSpec(i2, LJ(view, true, true) + LJ(view, true, false), i4), ViewGroup.getChildMeasureSpec(i3, LJ(view, false, true) + LJ(view, false, false), i5));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z2, int i2, int i3, int i4, int i5) {
        int i6;
        LIZJ();
        int i7 = i4 - i2;
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingRight = getPaddingRight();
        int paddingBottom = getPaddingBottom();
        C2351751Guw c2351751Guw = this.a;
        int i8 = (i7 - paddingLeft) - paddingRight;
        c2351751Guw.LJIJJLI.LIZ = i8;
        c2351751Guw.LJIL.LIZ = -i8;
        boolean z3 = false;
        c2351751Guw.LJIILLIIL = false;
        c2351751Guw.LJII();
        C2351751Guw c2351751Guw2 = this.b;
        int i9 = ((i5 - i3) - paddingTop) - paddingBottom;
        c2351751Guw2.LJIJJLI.LIZ = i9;
        c2351751Guw2.LJIL.LIZ = -i9;
        c2351751Guw2.LJIILLIIL = false;
        c2351751Guw2.LJII();
        int[] iArrLJII = this.a.LJII();
        int[] iArrLJII2 = this.b.LJII();
        int childCount = getChildCount();
        int i10 = 0;
        while (i10 < childCount) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() != 8) {
                LayoutParams layoutParams = (LayoutParams) childAt.getLayoutParams();
                Spec spec = layoutParams.columnSpec;
                Spec spec2 = layoutParams.LIZ;
                C2351781Guz c2351781Guz = spec.span;
                C2351781Guz c2351781Guz2 = spec2.span;
                int i11 = iArrLJII[c2351781Guz.LIZ];
                int i12 = iArrLJII2[c2351781Guz2.LIZ];
                int i13 = iArrLJII[c2351781Guz.LIZIZ] - i11;
                int i14 = iArrLJII2[c2351781Guz2.LIZIZ] - i12;
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                AbstractC2351801Gv1 absoluteAlignment = spec.getAbsoluteAlignment(true);
                AbstractC2351801Gv1 absoluteAlignment2 = spec2.getAbsoluteAlignment(z3);
                C1GHV<Spec, C2351761Gux> c1ghvLJI = this.a.LJI();
                C2351761Gux c2351761Gux = c1ghvLJI.LIZJ[c1ghvLJI.LIZ[i10]];
                C1GHV<Spec, C2351761Gux> c1ghvLJI2 = this.b.LJI();
                C2351761Gux c2351761Gux2 = c1ghvLJI2.LIZJ[c1ghvLJI2.LIZ[i10]];
                int iLIZLLL = absoluteAlignment.LIZLLL(i13 - c2351761Gux.LIZLLL(true), childAt);
                int iLIZLLL2 = absoluteAlignment2.LIZLLL(i14 - c2351761Gux2.LIZLLL(true), childAt);
                int iLJ = LJ(childAt, true, true);
                int iLJ2 = LJ(childAt, false, true);
                int iLJ3 = LJ(childAt, true, false);
                int i15 = iLJ + iLJ3;
                int iLJ4 = iLJ2 + LJ(childAt, false, false);
                int iLIZ = c2351761Gux.LIZ(this, childAt, absoluteAlignment, measuredWidth + i15, true);
                int iLIZ2 = c2351761Gux2.LIZ(this, childAt, absoluteAlignment2, measuredHeight + iLJ4, false);
                int iLJ5 = absoluteAlignment.LJ(measuredWidth, i13 - i15);
                int iLJ6 = absoluteAlignment2.LJ(measuredHeight, i14 - iLJ4);
                int i16 = i11 + iLIZLLL + iLIZ;
                if (ViewCompat.getLayoutDirection(this) == 1) {
                    i6 = (((i7 - iLJ5) - paddingRight) - iLJ3) - i16;
                } else {
                    i6 = paddingLeft + iLJ + i16;
                }
                int i17 = paddingTop + i12 + iLIZLLL2 + iLIZ2 + iLJ2;
                if (iLJ5 != childAt.getMeasuredWidth() || iLJ6 != childAt.getMeasuredHeight()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(iLJ5, 1073741824), View.MeasureSpec.makeMeasureSpec(iLJ6, 1073741824));
                }
                childAt.layout(i6, i17, iLJ5 + i6, iLJ6 + i17);
            }
            i10++;
            z3 = false;
        }
    }
}
