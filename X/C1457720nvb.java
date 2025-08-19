package X;

import com.bytedance.android.live.broadcast.floatview.datacontext.BroadcastFloatContext;

/* renamed from: X.0nvb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1457720nvb {
    public static final BroadcastFloatContext LIZ() {
        C1627510sLS c1627510sLSLJFF = C183P.LJFF("BroadcastFloatContext");
        if (!(c1627510sLSLJFF instanceof BroadcastFloatContext)) {
            c1627510sLSLJFF = null;
        }
        return (BroadcastFloatContext) c1627510sLSLJFF;
    }

    public static final BroadcastFloatContext.FloatStatus LIZIZ() {
        InterfaceC1162204Zt<BroadcastFloatContext.FloatStatus> interfaceC1162204ZtCl1;
        BroadcastFloatContext.FloatStatus value;
        BroadcastFloatContext broadcastFloatContextLIZ = LIZ();
        if (broadcastFloatContextLIZ == null || (interfaceC1162204ZtCl1 = broadcastFloatContextLIZ.cl1()) == null || (value = interfaceC1162204ZtCl1.getValue()) == null) {
            return BroadcastFloatContext.FloatStatus.NONE;
        }
        return value;
    }
}
