package com.bytedance.android.live.revlink.impl.multianchor.dynamic.context;

import X.C20971016vB;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final /* synthetic */ class RevLinkOldDynamicDataContext$attach$6 extends FunctionReferenceImpl implements Function2<List<? extends IAnchorLinkUser>, Integer, Unit> {
    public RevLinkOldDynamicDataContext$attach$6(Object obj) {
        super(2, obj, C20971016vB.class, "onOnlineListChange", "onOnlineListChange(Ljava/util/List;I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends IAnchorLinkUser> list, Integer num) {
        invoke(list, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(List<? extends IAnchorLinkUser> p0, int i) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((C20971016vB) this.receiver).v.setValue(p0);
    }
}
