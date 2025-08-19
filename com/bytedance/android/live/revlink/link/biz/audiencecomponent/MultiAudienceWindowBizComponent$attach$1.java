package com.bytedance.android.live.revlink.link.biz.audiencecomponent;

import X.C20977616wF;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class MultiAudienceWindowBizComponent$attach$1 extends FunctionReferenceImpl implements Function1<C20977616wF, Unit> {
    public MultiAudienceWindowBizComponent$attach$1(Object obj) {
        super(1, obj, MultiAudienceWindowBizComponent.class, "refreshWindowBizImpl", "refreshWindowBizImpl(Lcom/bytedance/android/live/revlink/impl/multianchor/model/LayoutStatus;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C20977616wF c20977616wF) {
        invoke2(c20977616wF);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0083, code lost:
    
        r6.add(new X.C20889716i4(r5.a, r3, r5.b));
     */
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke2(X.C20977616wF r9) {
        /*
            r8 = this;
            java.lang.Object r5 = r8.receiver
            com.bytedance.android.live.revlink.link.biz.audiencecomponent.MultiAudienceWindowBizComponent r5 = (com.bytedance.android.live.revlink.link.biz.audiencecomponent.MultiAudienceWindowBizComponent) r5
            r5.getClass()
            if (r9 == 0) goto Lcb
            java.util.List<X.16vG> r4 = r9.LIZ
            if (r4 == 0) goto Lcb
            java.util.List<X.16i4> r2 = r5.e
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r2, r0)
            int r1 = kotlin.collections.MapsKt.mapCapacity(r0)
            r0 = 16
            int r0 = kotlin.ranges.RangesKt.coerceAtLeast(r1, r0)
            r3.<init>(r0)
            java.util.Iterator r2 = r2.iterator()
        L28:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L38
            java.lang.Object r1 = r2.next()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r3.put(r1, r0)
            goto L28
        L38:
            java.util.Map r7 = kotlin.collections.MapsKt.toMutableMap(r3)
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r4 = r4.iterator()
        L45:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L90
            java.lang.Object r0 = r4.next()
            X.16vG r0 = (X.C20971516vG) r0
            java.lang.String r0 = r0.LIZ
            if (r0 == 0) goto L5b
            java.lang.String r3 = X.C20889616i3.LIZIZ(r5, r0)
            if (r3 != 0) goto L5d
        L5b:
            java.lang.String r3 = ""
        L5d:
            java.util.List<X.16i4> r0 = r5.e
            java.util.Iterator r2 = r0.iterator()
        L63:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L83
            java.lang.Object r1 = r2.next()
            r0 = r1
            X.16i4 r0 = (X.C20889716i4) r0
            java.lang.String r0 = r0.b
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r3)
            if (r0 == 0) goto L63
            if (r1 == 0) goto L83
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r7.put(r1, r0)
            r6.add(r1)
            goto L45
        L83:
            X.16i4 r2 = new X.16i4
            X.16jo r1 = r5.a
            X.16im r0 = r5.b
            r2.<init>(r1, r3, r0)
            r6.add(r2)
            goto L45
        L90:
            java.util.List<X.16i4> r0 = r5.e
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r3 = r0.iterator()
        L9b:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto Lb7
            java.lang.Object r2 = r3.next()
            java.lang.Object r1 = r7.get(r2)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r0 = r0 ^ 1
            if (r0 == 0) goto L9b
            r4.add(r2)
            goto L9b
        Lb7:
            java.util.Iterator r1 = r4.iterator()
        Lbb:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Lc9
            java.lang.Object r0 = r1.next()
            r0.getClass()
            goto Lbb
        Lc9:
            r5.e = r6
        Lcb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.link.biz.audiencecomponent.MultiAudienceWindowBizComponent$attach$1.invoke2(X.16wF):void");
    }
}
