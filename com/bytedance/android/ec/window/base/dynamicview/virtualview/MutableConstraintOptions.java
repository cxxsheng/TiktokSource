package com.bytedance.android.ec.window.base.dynamicview.virtualview;

import X.C0O1Q;
import X.C0O1R;
import X.C605410Ni4;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes7.dex */
public final class MutableConstraintOptions extends C0O1Q {
    public static final List<C0O1R<? extends Object>> LJIIIIZZ;
    public static final Map<String, C0O1R<? extends Object>> LJIIIZ;

    static {
        List<C0O1R<? extends Object>> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new C0O1R[]{new C0O1R("horizontal_bias", AFLambdaS362S0000000_9.get$arr$(9), C0O1Q.LIZJ, new MutablePropertyReference1Impl() { // from class: com.bytedance.android.ec.window.base.dynamicview.virtualview.MutableConstraintOptions$Companion$supportedOptions$2
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Float.valueOf(((ConstraintLayout.LayoutParams) obj).horizontalBias);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ConstraintLayout.LayoutParams) obj).horizontalBias = ((Number) obj2).floatValue();
            }
        }), new C0O1R("vertical_bias", AFLambdaS362S0000000_9.get$arr$(10), C0O1Q.LIZLLL, new MutablePropertyReference1Impl() { // from class: com.bytedance.android.ec.window.base.dynamicview.virtualview.MutableConstraintOptions$Companion$supportedOptions$4
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Float.valueOf(((ConstraintLayout.LayoutParams) obj).verticalBias);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ConstraintLayout.LayoutParams) obj).verticalBias = ((Number) obj2).floatValue();
            }
        }), new C0O1R("horizontal_chain_style", AFLambdaS362S0000000_9.get$arr$(11), C0O1Q.LJ, new MutablePropertyReference1Impl() { // from class: com.bytedance.android.ec.window.base.dynamicview.virtualview.MutableConstraintOptions$Companion$supportedOptions$6
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((ConstraintLayout.LayoutParams) obj).horizontalChainStyle);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ConstraintLayout.LayoutParams) obj).horizontalChainStyle = ((Number) obj2).intValue();
            }
        }), new C0O1R("vertical_chain_style", AFLambdaS362S0000000_9.get$arr$(12), C0O1Q.LJFF, new MutablePropertyReference1Impl() { // from class: com.bytedance.android.ec.window.base.dynamicview.virtualview.MutableConstraintOptions$Companion$supportedOptions$8
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Integer.valueOf(((ConstraintLayout.LayoutParams) obj).verticalChainStyle);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ConstraintLayout.LayoutParams) obj).verticalChainStyle = ((Number) obj2).intValue();
            }
        }), new C0O1R("width_constrained", AFLambdaS362S0000000_9.get$arr$(13), C0O1Q.LJI, new MutablePropertyReference1Impl() { // from class: com.bytedance.android.ec.window.base.dynamicview.virtualview.MutableConstraintOptions$Companion$supportedOptions$10
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((ConstraintLayout.LayoutParams) obj).constrainedWidth);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ConstraintLayout.LayoutParams) obj).constrainedWidth = ((Boolean) obj2).booleanValue();
            }
        }), new C0O1R("height_constrained", AFLambdaS362S0000000_9.get$arr$(8), C0O1Q.LJII, new MutablePropertyReference1Impl() { // from class: com.bytedance.android.ec.window.base.dynamicview.virtualview.MutableConstraintOptions$Companion$supportedOptions$12
            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((ConstraintLayout.LayoutParams) obj).constrainedHeight);
            }

            @Override // kotlin.jvm.internal.MutablePropertyReference1Impl, kotlin.reflect.KMutableProperty1
            public void set(Object obj, Object obj2) {
                ((ConstraintLayout.LayoutParams) obj).constrainedHeight = ((Boolean) obj2).booleanValue();
            }
        })});
        LJIIIIZZ = listListOf;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10)), 16));
        for (Object obj : listListOf) {
            linkedHashMap.put(((C0O1R) obj).LIZ, obj);
        }
        LJIIIZ = linkedHashMap;
    }

    @Override // X.C0O1Q
    public final void LIZ(ConstraintLayout.LayoutParams lp) {
        Intrinsics.checkNotNullParameter(lp, "lp");
        for (C0O1R<? extends Object> c0o1r : LJIIIIZZ) {
            c0o1r.getClass();
            Intrinsics.checkNotNullParameter(this, "options");
            C605410Ni4<? extends Object> key = c0o1r.LIZJ;
            Intrinsics.checkNotNullParameter(key, "key");
            Object objLIZ = this.LIZ.LIZ(key);
            if (objLIZ != null) {
                c0o1r.LIZLLL.set(lp, objLIZ);
            }
        }
    }
}
