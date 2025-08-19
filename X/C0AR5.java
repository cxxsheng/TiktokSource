package X;

import com.bytedance.android.live.base.model.FansClubMember__ProtoDecoder;

/* renamed from: X.0AR5, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AR5 {
    public static InterfaceC21248117ym LIZIZ() {
        return FansClubMember__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.live.base.model.FansClubMember LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.live.base.model.FansClubMember r2 = new com.bytedance.android.live.base.model.FansClubMember
            r2.<init>()
            X.0AR5 r0 = com.bytedance.android.live.base.model.FansClubMember__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.live.base.model.FansClubMember__ProtoDecoder.meta_prefer_data
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L30
            java.lang.Object r0 = r3.get(r1)
            java.util.Map r0 = (java.util.Map) r0
        L1d:
            r2.preferData = r0
        L1f:
            X.17zR r1 = com.bytedance.android.live.base.model.FansClubMember__ProtoDecoder.meta_data
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L2f
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.base.model.user.FansClubData r0 = (com.bytedance.android.live.base.model.user.FansClubData) r0
            r2.data = r0
        L2f:
            return r2
        L30:
            java.util.Map<java.lang.Integer, com.bytedance.android.live.base.model.user.FansClubData> r0 = r2.preferData
            if (r0 != 0) goto L1f
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0AR5.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.live.base.model.FansClubMember");
    }
}
