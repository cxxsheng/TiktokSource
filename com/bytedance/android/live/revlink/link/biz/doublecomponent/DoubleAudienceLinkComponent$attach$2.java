package com.bytedance.android.live.revlink.link.biz.doublecomponent;

import X.C20523015Cf;
import X.C20900316jm;
import X.C21223317um;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public /* synthetic */ class DoubleAudienceLinkComponent$attach$2 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public DoubleAudienceLinkComponent$attach$2(Object obj) {
        super(1, obj, DoubleAudienceLinkComponent.class, "onAudienceJoinGuestLink", "onAudienceJoinGuestLink(Ljava/lang/Boolean;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke2(bool);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Boolean bool) {
        DoubleAudienceLinkComponent doubleAudienceLinkComponent = (DoubleAudienceLinkComponent) this.receiver;
        doubleAudienceLinkComponent.getClass();
        Boolean bool2 = Boolean.TRUE;
        doubleAudienceLinkComponent.f = Intrinsics.areEqual(bool, bool2);
        String strLIZ = C20523015Cf.LIZ(doubleAudienceLinkComponent);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAudienceJoinGuestLink needAdjust: ");
        sb.append(bool);
        C21223317um.LIZ(strLIZ, StringBuilderCache.release(sb));
        doubleAudienceLinkComponent.LIZ();
        if (bool != null && !Intrinsics.areEqual(doubleAudienceLinkComponent.a.y().zN0().getValue(), bool2)) {
            C20900316jm.LJJLL(doubleAudienceLinkComponent).LJFF(C20900316jm.LJJLIIIIJ(doubleAudienceLinkComponent).LIZJ(), "with_audience_change");
        }
    }
}
