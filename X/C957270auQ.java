package X;

/* renamed from: X.0auQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C957270auQ {
    /* JADX WARN: Removed duplicated region for block: B:14:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.live.base.model.user.ProfileFansClub LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.live.base.model.user.ProfileFansClub r2 = new com.bytedance.android.live.base.model.user.ProfileFansClub
            r2.<init>()
            X.0auQ r0 = com.bytedance.android.live.base.model.user.ProfileFansClub__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.live.base.model.user.ProfileFansClub__ProtoDecoder.meta_data
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L1f
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.base.model.user.ProfileFansClubData r0 = (com.bytedance.android.live.base.model.user.ProfileFansClubData) r0
            r2.data = r0
        L1f:
            X.17zR r1 = com.bytedance.android.live.base.model.user.ProfileFansClub__ProtoDecoder.meta_total_fans_count
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L33
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.totalFansCount = r0
        L33:
            X.17zR r1 = com.bytedance.android.live.base.model.user.ProfileFansClub__ProtoDecoder.meta_prefer_data
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L64
            java.lang.Object r0 = r3.get(r1)
            java.util.Map r0 = (java.util.Map) r0
        L41:
            r2.preferData = r0
        L43:
            X.17zR r1 = com.bytedance.android.live.base.model.user.ProfileFansClub__ProtoDecoder.meta_total_fans_count_str
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L53
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.fansCountStr = r0
        L53:
            X.17zR r1 = com.bytedance.android.live.base.model.user.ProfileFansClub__ProtoDecoder.meta_total_fans_count_substr
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L63
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.fansCountSubStr = r0
        L63:
            return r2
        L64:
            java.util.Map<java.lang.Integer, com.bytedance.android.live.base.model.user.ProfileFansClubData> r0 = r2.preferData
            if (r0 != 0) goto L43
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            goto L41
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C957270auQ.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.live.base.model.user.ProfileFansClub");
    }
}
