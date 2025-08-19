package com.bytedance.android.live.revlink.link.core.layoutstatus;

import X.C21223317um;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public /* synthetic */ class AnchorPositionSnapShot$attach$1 extends FunctionReferenceImpl implements Function2<List<? extends IAnchorLinkUser>, Integer, Unit> {
    public AnchorPositionSnapShot$attach$1(Object obj) {
        super(2, obj, AnchorPositionSnapShot.class, "onOnlineListChange", "onOnlineListChange(Ljava/util/List;I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends IAnchorLinkUser> list, Integer num) {
        invoke(list, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(List<? extends IAnchorLinkUser> p0, int i) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        AnchorPositionSnapShot anchorPositionSnapShot = (AnchorPositionSnapShot) this.receiver;
        anchorPositionSnapShot.getClass();
        C21223317um.LIZJ(4, "xuzr_position", p0.toString(), null);
        if (anchorPositionSnapShot.LIZJ(p0)) {
            anchorPositionSnapShot.b.requestLayout();
        }
    }
}
