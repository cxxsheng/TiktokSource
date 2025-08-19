package com.bytedance.android.live.revlink.link.biz.component;

import X.C20900316jm;
import X.InterfaceC20912116lg;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public /* synthetic */ class MultiSwitchToPkImplV2$attach$4 extends FunctionReferenceImpl implements Function2<List<? extends IAnchorLinkUser>, Integer, Unit> {
    public MultiSwitchToPkImplV2$attach$4(Object obj) {
        super(2, obj, MultiSwitchToPkImplV2.class, "onOnlineListChange", "onOnlineListChange(Ljava/util/List;I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends IAnchorLinkUser> list, Integer num) {
        invoke(list, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(List<? extends IAnchorLinkUser> p0, int i) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        MultiSwitchToPkImplV2 multiSwitchToPkImplV2 = (MultiSwitchToPkImplV2) this.receiver;
        multiSwitchToPkImplV2.getClass();
        if (p0.size() >= 3) {
            multiSwitchToPkImplV2.LIZ(7, false);
            return;
        }
        InterfaceC20912116lg interfaceC20912116lgLJJL = C20900316jm.LJJL(multiSwitchToPkImplV2);
        if (interfaceC20912116lgLJJL == null || !interfaceC20912116lgLJJL.OQ0()) {
            return;
        }
        multiSwitchToPkImplV2.LIZ(1, false);
    }
}
