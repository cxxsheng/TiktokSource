package X;

import com.bytedance.android.live.base.model.user.FansClubData__ProtoDecoder;

/* renamed from: X.0AR4, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AR4 {
    public static InterfaceC21248117ym LIZIZ() {
        return FansClubData__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.live.base.model.user.FansClubData LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.live.base.model.user.FansClubData r2 = new com.bytedance.android.live.base.model.user.FansClubData
            r2.<init>()
            X.0AR4 r0 = com.bytedance.android.live.base.model.user.FansClubData__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.live.base.model.user.FansClubData__ProtoDecoder.meta_guard_expired_time
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L23
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.guardExpiredTime = r0
        L23:
            X.17zR r1 = com.bytedance.android.live.base.model.user.FansClubData__ProtoDecoder.meta_anchor_open_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L33
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.anchorOpenId = r0
        L33:
            X.17zR r1 = com.bytedance.android.live.base.model.user.FansClubData__ProtoDecoder.meta_available_gift_ids
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lb4
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L41:
            r2.availableGiftIds = r0
        L43:
            X.17zR r1 = com.bytedance.android.live.base.model.user.FansClubData__ProtoDecoder.meta_anchor_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L57
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.anchorId = r0
        L57:
            X.17zR r1 = com.bytedance.android.live.base.model.user.FansClubData__ProtoDecoder.meta_user_guard_status
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L6b
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.userGuardStatus = r0
        L6b:
            X.17zR r1 = com.bytedance.android.live.base.model.user.FansClubData__ProtoDecoder.meta_club_name
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L7b
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.clubName = r0
        L7b:
            X.17zR r1 = com.bytedance.android.live.base.model.user.FansClubData__ProtoDecoder.meta_level
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L8f
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.level = r0
        L8f:
            X.17zR r1 = com.bytedance.android.live.base.model.user.FansClubData__ProtoDecoder.meta_user_fans_club_status
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto La3
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.userFansClubStatus = r0
        La3:
            X.17zR r1 = com.bytedance.android.live.base.model.user.FansClubData__ProtoDecoder.meta_badge
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lb3
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.base.model.user.FansClubData$UserBadge r0 = (com.bytedance.android.live.base.model.user.FansClubData.UserBadge) r0
            r2.badge = r0
        Lb3:
            return r2
        Lb4:
            java.util.List<java.lang.Long> r0 = r2.availableGiftIds
            if (r0 != 0) goto L43
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L41
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0AR4.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.live.base.model.user.FansClubData");
    }
}
