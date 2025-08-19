package com.bytedance.android.live.revlink.link.biz.component;

import X.C20977616wF;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class MultiWindowBizComponent$attach$1 extends FunctionReferenceImpl implements Function1<C20977616wF, Unit> {
    public MultiWindowBizComponent$attach$1(Object obj) {
        super(1, obj, MultiWindowBizComponent.class, "refreshWindowBizImpl", "refreshWindowBizImpl(Lcom/bytedance/android/live/revlink/impl/multianchor/model/LayoutStatus;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C20977616wF c20977616wF) {
        invoke2(c20977616wF);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0083, code lost:
    
        r7 = new X.C20908916lA(r2.a, r9, r2.b, r2.c, r2.d);
        r7.LIZIZ();
        r3.add(r7);
     */
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke2(X.C20977616wF r14) {
        /*
            r13 = this;
            java.lang.Object r2 = r13.receiver
            com.bytedance.android.live.revlink.link.biz.component.MultiWindowBizComponent r2 = (com.bytedance.android.live.revlink.link.biz.component.MultiWindowBizComponent) r2
            r2.getClass()
            if (r14 == 0) goto Ld4
            java.util.List<X.16vG> r6 = r14.LIZ
            if (r6 == 0) goto Ld4
            java.util.List<X.16lA> r3 = r2.g
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r3, r0)
            int r1 = kotlin.collections.MapsKt.mapCapacity(r0)
            r0 = 16
            int r0 = kotlin.ranges.RangesKt.coerceAtLeast(r1, r0)
            r4.<init>(r0)
            java.util.Iterator r3 = r3.iterator()
        L28:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L38
            java.lang.Object r1 = r3.next()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r4.put(r1, r0)
            goto L28
        L38:
            java.util.Map r5 = kotlin.collections.MapsKt.toMutableMap(r4)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r6 = r6.iterator()
        L45:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L97
            java.lang.Object r0 = r6.next()
            X.16vG r0 = (X.C20971516vG) r0
            java.lang.String r0 = r0.LIZ
            if (r0 == 0) goto L5b
            java.lang.String r9 = X.C20889616i3.LIZIZ(r2, r0)
            if (r9 != 0) goto L5d
        L5b:
            java.lang.String r9 = ""
        L5d:
            java.util.List<X.16lA> r0 = r2.g
            java.util.Iterator r4 = r0.iterator()
        L63:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L83
            java.lang.Object r1 = r4.next()
            r0 = r1
            X.16lA r0 = (X.C20908916lA) r0
            java.lang.String r0 = r0.b
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r9)
            if (r0 == 0) goto L63
            if (r1 == 0) goto L83
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r5.put(r1, r0)
            r3.add(r1)
            goto L45
        L83:
            X.16lA r7 = new X.16lA
            X.16jz r8 = r2.a
            X.0ohL r10 = r2.b
            X.16s3 r11 = r2.c
            com.bytedance.android.live.revlink.link.domain.service.RevLinkDomainAnchorService r12 = r2.d
            r7.<init>(r8, r9, r10, r11, r12)
            r7.LIZIZ()
            r3.add(r7)
            goto L45
        L97:
            java.util.List<X.16lA> r0 = r2.g
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.Iterator r6 = r0.iterator()
        La2:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto Lbe
            java.lang.Object r4 = r6.next()
            java.lang.Object r1 = r5.get(r4)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r0 = r0 ^ 1
            if (r0 == 0) goto La2
            r7.add(r4)
            goto La2
        Lbe:
            java.util.Iterator r1 = r7.iterator()
        Lc2:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Ld2
            java.lang.Object r0 = r1.next()
            X.16lA r0 = (X.C20908916lA) r0
            r0.detach()
            goto Lc2
        Ld2:
            r2.g = r3
        Ld4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.link.biz.component.MultiWindowBizComponent$attach$1.invoke2(X.16wF):void");
    }
}
