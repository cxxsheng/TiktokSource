package com.bytedance.android.live.revlink.link.biz.doublecomponent;

import X.AbstractC20930516oe;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class DoubleNativeComponent$attach$1 extends FunctionReferenceImpl implements Function1<AbstractC20930516oe, Unit> {
    public DoubleNativeComponent$attach$1(Object obj) {
        super(1, obj, DoubleNativeComponent.class, "onPkStateChange", "onPkStateChange(Lcom/bytedance/android/live/revlink/impl/mergepk/pkbase/statemachine/PkBaseStateMachine$State;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AbstractC20930516oe abstractC20930516oe) {
        invoke2(abstractC20930516oe);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x008b  */
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke2(X.AbstractC20930516oe r6) {
        /*
            r5 = this;
            java.lang.Object r4 = r5.receiver
            com.bytedance.android.live.revlink.link.biz.doublecomponent.DoubleNativeComponent r4 = (com.bytedance.android.live.revlink.link.biz.doublecomponent.DoubleNativeComponent) r4
            r3 = 1
            r2 = 0
            if (r6 == 0) goto L8b
            r4.getClass()
            boolean r0 = r6.LIZ()
            if (r0 != r3) goto L8b
            java.util.List<java.lang.String> r1 = r4.j
            java.util.List<java.lang.String> r0 = r4.h
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L4b
            com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext r0 = r4.d
            X.16mB r0 = r0.f6074Y
            boolean r0 = r0 instanceof X.C20918416mh
            if (r0 == 0) goto L4b
            r4.LIZ()
            java.util.List<java.lang.String> r0 = r4.h
            r4.j = r0
        L2a:
            if (r6 == 0) goto L92
            boolean r0 = r6.LIZ()
            if (r0 != r3) goto L92
            boolean r0 = r4.p
            if (r0 != 0) goto L4a
            X.16sq r0 = X.C20956516sq.LIZ
            boolean r0 = r0.LIZ()
            if (r0 == 0) goto L4a
            java.lang.String r0 = "pk_hybrid"
            r4.G6(r0)
            java.lang.String r0 = "pve_bar"
            r4.G6(r0)
            r4.p = r3
        L4a:
            return
        L4b:
            java.util.List<java.lang.String> r1 = r4.j
            java.util.List<java.lang.String> r0 = r4.i
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L65
            com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext r0 = r4.d
            X.16mB r0 = r0.f6074Y
            boolean r0 = r0 instanceof X.C20915316mC
            if (r0 == 0) goto L65
            r4.LIZ()
            java.util.List<java.lang.String> r0 = r4.i
            r4.j = r0
            goto L2a
        L65:
            java.util.List<java.lang.String> r1 = r4.j
            java.util.List<java.lang.String> r0 = r4.g
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L2a
            com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext r0 = r4.d
            com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext$PKModType r1 = r0.pB0()
            com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext$PKModType r0 = com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext.PKModType.Default
            if (r1 == r0) goto L83
            com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext r0 = r4.d
            com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext$PKModType r1 = r0.pB0()
            com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext$PKModType r0 = com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext.PKModType.SeasonRank
            if (r1 != r0) goto L2a
        L83:
            r4.LIZ()
            java.util.List<java.lang.String> r0 = r4.g
            r4.j = r0
            goto L2a
        L8b:
            r0 = 0
            r4.j = r0
            r4.LIZ()
            goto L2a
        L92:
            r4.p = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.link.biz.doublecomponent.DoubleNativeComponent$attach$1.invoke2(X.16oe):void");
    }
}
