package com.bytedance.android.live.revlink.link.biz.component;

import X.C20977616wF;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public /* synthetic */ class MultiRoomStateDispatchAnchorComponent$attach$2 extends FunctionReferenceImpl implements Function2<List<? extends IAnchorLinkUser>, Integer, Unit> {
    public MultiRoomStateDispatchAnchorComponent$attach$2(Object obj) {
        super(2, obj, MultiRoomStateDispatchAnchorComponent.class, "onOnlineListChange", "onOnlineListChange(Ljava/util/List;I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends IAnchorLinkUser> list, Integer num) {
        invoke(list, num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(List<? extends IAnchorLinkUser> p0, int i) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        MultiRoomStateDispatchAnchorComponent multiRoomStateDispatchAnchorComponent = (MultiRoomStateDispatchAnchorComponent) this.receiver;
        C20977616wF value = multiRoomStateDispatchAnchorComponent.a.W1().getValue();
        if (value != null) {
            multiRoomStateDispatchAnchorComponent.LIZ(value);
        }
    }
}
