package com.bytedance.android.ec.window.base.dynamicview.common;

import X.AbstractC616910O1m;
import X.AbstractC616920O1n;
import X.C0O1B;
import X.C0O1G;
import X.C0O1H;
import X.C0O1I;
import X.C0O1T;
import X.C0O1V;
import X.C0O1Z;
import X.C611810NsO;
import X.C616930O1o;
import X.InterfaceC616940O1p;
import X.InterfaceC616950O1q;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes7.dex */
public abstract class ViewHandler {
    public abstract List<C0O1B<? extends View>> LIZJ();

    public final Map<String, Function4<String, String, C0O1Z, AbstractC616910O1m, AbstractC616920O1n<?, ?>>> LIZ() {
        List<C0O1B<? extends View>> listLIZJ = LIZJ();
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZJ, 10)), 16));
        Iterator<T> it = listLIZJ.iterator();
        while (it.hasNext()) {
            C0O1B c0o1b = (C0O1B) it.next();
            final String str = c0o1b.LIZ;
            final InterfaceC616950O1q<V> interfaceC616950O1q = c0o1b.LIZIZ;
            Pair pair = TuplesKt.to(str, new Function4<String, String, C0O1Z, AbstractC616910O1m, C616930O1o<View, ViewGroup.LayoutParams>>() { // from class: com.bytedance.android.ec.window.base.dynamicview.common.ViewHandler$getCreators$1$elementCreator$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(4);
                }

                /* JADX WARN: Type inference failed for: r1v0, types: [X.0O1o, X.0O1o<android.view.View, android.view.ViewGroup$LayoutParams>] */
                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ C616930O1o<View, ViewGroup.LayoutParams> invoke(String str2, String str3, C0O1Z c0o1z, AbstractC616910O1m abstractC616910O1m) {
                    String uniqueId = str2;
                    String scene = str3;
                    C0O1Z uiParam = c0o1z;
                    AbstractC616910O1m layoutParams = abstractC616910O1m;
                    Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
                    Intrinsics.checkNotNullParameter(scene, "scene");
                    Intrinsics.checkNotNullParameter(uiParam, "uiParam");
                    Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
                    this.this$0.getClass();
                    InterfaceC616940O1p interfaceC616940O1pLIZIZ = ViewHandler.LIZIZ(layoutParams);
                    int iLIZ = C611810NsO.LIZ(scene, uniqueId);
                    String str4 = str;
                    InterfaceC616950O1q<? extends View> interfaceC616950O1q2 = interfaceC616950O1q;
                    Intrinsics.checkNotNull(interfaceC616950O1q2, "null cannot be cast to non-null type com.bytedance.android.ec.window.base.dynamicview.viewmaker.ViewMaker<android.view.View>");
                    Intrinsics.checkNotNull(interfaceC616940O1pLIZIZ, "null cannot be cast to non-null type com.bytedance.android.ec.window.base.dynamicview.virtualview.LayoutParamFiller<android.view.ViewGroup.LayoutParams, kotlin.Any>");
                    return new AbstractC616920O1n<V, LP>(uniqueId, iLIZ, uiParam, str4, interfaceC616950O1q2, interfaceC616940O1pLIZIZ) { // from class: X.0O1o
                        public final /* synthetic */ InterfaceC616950O1q<V> LJI;

                        @Override // X.InterfaceC616950O1q
                        public final Object LIZ(Context context) {
                            Intrinsics.checkNotNullParameter(context, "context");
                            return this.LJI.LIZ(context);
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(uniqueId, iLIZ, uiParam, str4, interfaceC616940O1pLIZIZ);
                            Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
                            Intrinsics.checkNotNullParameter(uiParam, "uiParam");
                            Intrinsics.checkNotNullParameter(str4, "viewType");
                            Intrinsics.checkNotNullParameter(interfaceC616950O1q2, "viewMaker");
                            Intrinsics.checkNotNullParameter(interfaceC616940O1pLIZIZ, "filler");
                            this.LJI = interfaceC616950O1q2;
                        }
                    };
                }
            });
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }

    public static InterfaceC616940O1p LIZIZ(AbstractC616910O1m abstractC616910O1m) {
        if (abstractC616910O1m instanceof C0O1T) {
            final C0O1T c0o1t = (C0O1T) abstractC616910O1m;
            return new InterfaceC616940O1p<ConstraintLayout.LayoutParams, Object>(c0o1t) { // from class: X.0O1P
                public final C0O1T LIZ;

                {
                    Intrinsics.checkNotNullParameter(c0o1t, "constraintLp");
                    this.LIZ = c0o1t;
                }

                @Override // X.InterfaceC616940O1p
                public final ViewGroup.LayoutParams LIZJ(C0O1Z uiParam) {
                    Intrinsics.checkNotNullParameter(uiParam, "uiParam");
                    ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(uiParam.LIZ, uiParam.LIZIZ);
                    layoutParams.constrainedWidth = true;
                    layoutParams.constrainedHeight = true;
                    layoutParams.horizontalChainStyle = 2;
                    layoutParams.verticalChainStyle = 2;
                    C0O0M.LIZIZ(uiParam.LJFF, layoutParams);
                    return layoutParams;
                }

                /* JADX WARN: Removed duplicated region for block: B:27:0x0062 A[SYNTHETIC] */
                /* JADX WARN: Removed duplicated region for block: B:29:0x0014 A[SYNTHETIC] */
                @Override // X.InterfaceC616940O1p
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZIZ(java.lang.Object r7, android.view.ViewGroup.LayoutParams r8, java.util.List r9) {
                    /*
                        r6 = this;
                        androidx.constraintlayout.widget.ConstraintLayout$LayoutParams r8 = (androidx.constraintlayout.widget.ConstraintLayout.LayoutParams) r8
                        java.lang.String r0 = "lp"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                        java.lang.String r0 = "allElements"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                        X.0O1T r0 = r6.LIZ
                        java.util.List<X.0O1Y> r0 = r0.LIZ
                        java.util.Iterator r5 = r0.iterator()
                    L14:
                        boolean r0 = r5.hasNext()
                        if (r0 == 0) goto L74
                        java.lang.Object r4 = r5.next()
                        X.0O1Y r4 = (X.C0O1Y) r4
                        java.lang.String r1 = r4.LIZ
                        java.lang.String r0 = "parent"
                        boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        r0 = 0
                        if (r1 == 0) goto L3b
                        java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                    L2f:
                        if (r1 == 0) goto L5e
                        com.bytedance.android.ec.window.base.dynamicview.virtualview.ConstraintOp r0 = r4.LIZJ
                        kotlin.reflect.KMutableProperty1 r0 = r0.getTargetField()
                        r0.set(r8, r1)
                        goto L14
                    L3b:
                        java.util.Iterator r3 = r9.iterator()
                    L3f:
                        boolean r0 = r3.hasNext()
                        r2 = 0
                        if (r0 == 0) goto L53
                        java.lang.Object r2 = r3.next()
                        r0 = r2
                        X.0O1n r0 = (X.AbstractC616920O1n) r0
                        int r1 = r0.LIZIZ
                        int r0 = r4.LIZIZ
                        if (r1 != r0) goto L3f
                    L53:
                        X.0O1n r2 = (X.AbstractC616920O1n) r2
                        if (r2 == 0) goto L5e
                        int r0 = r2.LIZIZ
                        java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                        goto L2f
                    L5e:
                        boolean r0 = X.C0O03.LIZ
                        if (r0 != 0) goto L14
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "fillConstraint: viewId not found for constraint target "
                        r1.append(r0)
                        java.lang.String r0 = r4.LIZ
                        r1.append(r0)
                        com.bytedance.memoryx.StringBuilderCache.release(r1)
                        goto L14
                    L74:
                        X.0O1T r0 = r6.LIZ
                        X.0O1Q r0 = r0.LIZIZ
                        r0.LIZ(r8)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0O1P.LIZIZ(java.lang.Object, android.view.ViewGroup$LayoutParams, java.util.List):void");
                }
            };
        }
        if (abstractC616910O1m instanceof C0O1V) {
            final C0O1V c0o1v = (C0O1V) abstractC616910O1m;
            return new InterfaceC616940O1p<ConstraintLayout.LayoutParams, C0O1H>(c0o1v) { // from class: X.0O1F
                public final C0O1V LIZ;

                {
                    Intrinsics.checkNotNullParameter(c0o1v, "lp");
                    this.LIZ = c0o1v;
                }

                @Override // X.InterfaceC616940O1p
                public final ViewGroup.LayoutParams LIZJ(C0O1Z uiParam) {
                    Intrinsics.checkNotNullParameter(uiParam, "uiParam");
                    ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(uiParam.LIZ, uiParam.LIZIZ);
                    layoutParams.constrainedWidth = true;
                    layoutParams.constrainedHeight = true;
                    layoutParams.horizontalChainStyle = 2;
                    layoutParams.verticalChainStyle = 2;
                    C0O0M.LIZIZ(uiParam.LJFF, layoutParams);
                    return layoutParams;
                }

                /* JADX WARN: Removed duplicated region for block: B:41:0x00a3  */
                @Override // X.InterfaceC616940O1p
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZIZ(X.C0O1H r7, android.view.ViewGroup.LayoutParams r8, java.util.List r9) {
                    /*
                        r6 = this;
                        X.0O1H r7 = (X.C0O1H) r7
                        androidx.constraintlayout.widget.ConstraintLayout$LayoutParams r8 = (androidx.constraintlayout.widget.ConstraintLayout.LayoutParams) r8
                        java.lang.String r0 = "lp"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                        java.lang.String r0 = "allElements"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                        X.0O1V r0 = r6.LIZ
                        java.util.List<java.lang.String> r0 = r0.LIZ
                        java.util.Iterator r5 = r0.iterator()
                    L16:
                        boolean r0 = r5.hasNext()
                        if (r0 == 0) goto La5
                        java.lang.Object r3 = r5.next()
                        java.lang.String r3 = (java.lang.String) r3
                        r2 = 0
                        if (r7 == 0) goto La3
                        boolean r0 = r7.LIZ()
                        r1 = 1
                        r0 = r0 ^ 1
                        if (r0 != r1) goto La3
                    L2e:
                        r4 = 1056964608(0x3f000000, float:0.5)
                        if (r1 == 0) goto L6a
                        int r1 = r3.hashCode()
                        r0 = -1383228885(0xffffffffad8d9a2b, float:-1.6098308E-11)
                        if (r1 == r0) goto L5f
                        r0 = -348726240(0xffffffffeb36dc20, float:-2.2106401E26)
                        if (r1 == r0) goto L50
                        r0 = 115029(0x1c155, float:1.6119E-40)
                        if (r1 != r0) goto L16
                        java.lang.String r0 = "top"
                        boolean r0 = r3.equals(r0)
                        if (r0 == 0) goto L16
                        r8.topToTop = r2
                        goto L16
                    L50:
                        java.lang.String r0 = "center_vertical"
                        boolean r0 = r3.equals(r0)
                        if (r0 == 0) goto L16
                        r8.verticalBias = r4
                        r8.topToTop = r2
                        r8.bottomToBottom = r2
                        goto L16
                    L5f:
                        java.lang.String r0 = "bottom"
                        boolean r0 = r3.equals(r0)
                        if (r0 == 0) goto L16
                        r8.bottomToBottom = r2
                        goto L16
                    L6a:
                        int r1 = r3.hashCode()
                        r0 = 3317767(0x32a007, float:4.649182E-39)
                        if (r1 == r0) goto L97
                        r0 = 108511772(0x677c21c, float:4.6598146E-35)
                        if (r1 == r0) goto L8c
                        r0 = 1063616078(0x3f657e4e, float:0.8964585)
                        if (r1 != r0) goto L16
                        java.lang.String r0 = "center_horizontal"
                        boolean r0 = r3.equals(r0)
                        if (r0 == 0) goto L16
                        r8.horizontalBias = r4
                        r8.leftToLeft = r2
                        r8.rightToRight = r2
                        goto L16
                    L8c:
                        java.lang.String r0 = "right"
                        boolean r0 = r3.equals(r0)
                        if (r0 == 0) goto L16
                        r8.rightToRight = r2
                        goto L16
                    L97:
                        java.lang.String r0 = "left"
                        boolean r0 = r3.equals(r0)
                        if (r0 == 0) goto L16
                        r8.leftToLeft = r2
                        goto L16
                    La3:
                        r1 = 0
                        goto L2e
                    La5:
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0O1F.LIZIZ(java.lang.Object, android.view.ViewGroup$LayoutParams, java.util.List):void");
                }
            };
        }
        if (abstractC616910O1m instanceof C0O1I) {
            final C0O1I c0o1i = (C0O1I) abstractC616910O1m;
            return new InterfaceC616940O1p<FrameLayout.LayoutParams, Object>(c0o1i) { // from class: X.0O1E
                public static final Map<String, Integer> LIZIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("left", 3), TuplesKt.to("top", 48), TuplesKt.to("right", 5), TuplesKt.to("bottom", 80), TuplesKt.to("center_vertical", 16), TuplesKt.to("center_horizontal", 1));
                public final C0O1I LIZ;

                {
                    Intrinsics.checkNotNullParameter(c0o1i, "frameLp");
                    this.LIZ = c0o1i;
                }

                @Override // X.InterfaceC616940O1p
                public final ViewGroup.LayoutParams LIZJ(C0O1Z uiParam) {
                    Intrinsics.checkNotNullParameter(uiParam, "uiParam");
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(uiParam.LIZ, uiParam.LIZIZ);
                    C0O0M.LIZIZ(uiParam.LJFF, layoutParams);
                    return layoutParams;
                }

                @Override // X.InterfaceC616940O1p
                public final void LIZIZ(Object obj, ViewGroup.LayoutParams layoutParams, List allElements) {
                    FrameLayout.LayoutParams lp = (FrameLayout.LayoutParams) layoutParams;
                    Intrinsics.checkNotNullParameter(lp, "lp");
                    Intrinsics.checkNotNullParameter(allElements, "allElements");
                    List<String> list = this.LIZ.LIZ;
                    ArrayList arrayList = new ArrayList();
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        Integer num = LIZIZ.get(it.next());
                        if (num != null) {
                            arrayList.add(num);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        Iterator it2 = arrayList.iterator();
                        if (it2.hasNext()) {
                            Object next = it2.next();
                            while (it2.hasNext()) {
                                next = Integer.valueOf(((Number) next).intValue() | ((Number) it2.next()).intValue());
                            }
                            lp.gravity = ((Number) next).intValue();
                            return;
                        }
                        throw new UnsupportedOperationException("Empty collection can't be reduced.");
                    }
                }
            };
        }
        return C0O1G.LIZ;
    }
}
