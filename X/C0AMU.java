package X;

import com.bytedance.android.livesdkapi.depend.model.live.TeamTaskConfig__ProtoDecoder;

/* renamed from: X.0AMU, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AMU {
    public static InterfaceC21248117ym LIZIZ() {
        return TeamTaskConfig__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C0AMV LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            X.0AMV r2 = new X.0AMV
            r2.<init>()
            X.0AMU r0 = com.bytedance.android.livesdkapi.depend.model.live.TeamTaskConfig__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.TeamTaskConfig__ProtoDecoder.meta_period_config
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L48
            java.lang.Object r0 = r3.get(r1)
            java.util.Map r0 = (java.util.Map) r0
        L1d:
            r2.LIZ = r0
        L1f:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.TeamTaskConfig__ProtoDecoder.meta_reward_buff_multiple
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L33
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.LIZIZ = r0
        L33:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.TeamTaskConfig__ProtoDecoder.meta_task_type
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L47
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            long r0 = r0.longValue()
            r2.LIZJ = r0
        L47:
            return r2
        L48:
            java.util.Map<java.lang.Long, X.0AMX> r0 = r2.LIZ
            if (r0 != 0) goto L1f
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0AMU.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):X.0AMV");
    }
}
