package com.bytedance.android.live.revlink.link.biz.component;

import X.C20523015Cf;
import X.C21041417Fp;
import X.C21041517Fq;
import X.C21223317um;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes39.dex */
public /* synthetic */ class RoomStateDispatchAnchorComponent$attach$3 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public RoomStateDispatchAnchorComponent$attach$3(Object obj) {
        super(1, obj, RoomStateDispatchAnchorComponent.class, "onBizEnd", "onBizEnd(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        RoomStateDispatchAnchorComponent roomStateDispatchAnchorComponent = (RoomStateDispatchAnchorComponent) this.receiver;
        roomStateDispatchAnchorComponent.getClass();
        if (i == 1) {
            C21041517Fq c21041517FqLIZ = C21041417Fp.LIZ(3, null, false, false, true, false, 0, false, false, null, 1996);
            roomStateDispatchAnchorComponent.a.y().cm0().setValue(c21041517FqLIZ);
            roomStateDispatchAnchorComponent.a.LLJJIJIL().Lo(c21041517FqLIZ);
            roomStateDispatchAnchorComponent.a.y().ES().setValue(0);
            String strLIZ = C20523015Cf.LIZ(roomStateDispatchAnchorComponent);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateRoomState onBizEnd with ");
            sb.append(c21041517FqLIZ);
            C21223317um.LIZJ(4, strLIZ, StringBuilderCache.release(sb), null);
        }
    }
}
