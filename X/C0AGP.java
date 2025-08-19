package X;

import com.bytedance.android.live.base.model.vip.UserVipInfo__ProtoDecoder;

/* renamed from: X.0AGP, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AGP {
    public static InterfaceC21248117ym LIZIZ() {
        return UserVipInfo__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.live.base.model.vip.UserVipInfo LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.live.base.model.vip.UserVipInfo r2 = new com.bytedance.android.live.base.model.vip.UserVipInfo
            r2.<init>()
            X.0AGP r0 = com.bytedance.android.live.base.model.vip.UserVipInfo__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.live.base.model.vip.UserVipInfo__ProtoDecoder.meta_end_time
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L23
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.endTime = r0
        L23:
            X.17zR r1 = com.bytedance.android.live.base.model.vip.UserVipInfo__ProtoDecoder.meta_privileges
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lcc
            java.lang.Object r0 = r3.get(r1)
            java.util.Map r0 = (java.util.Map) r0
        L31:
            r2.privileges = r0
        L33:
            X.17zR r1 = com.bytedance.android.live.base.model.vip.UserVipInfo__ProtoDecoder.meta_start_time
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L47
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.startTime = r0
        L47:
            X.17zR r1 = com.bytedance.android.live.base.model.vip.UserVipInfo__ProtoDecoder.meta_badge
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L57
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.base.model.vip.VipBadge r0 = (com.bytedance.android.live.base.model.vip.VipBadge) r0
            r2.badges = r0
        L57:
            X.17zR r1 = com.bytedance.android.live.base.model.vip.UserVipInfo__ProtoDecoder.meta_total_consume
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L6b
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.totalConsume = r0
        L6b:
            X.17zR r1 = com.bytedance.android.live.base.model.vip.UserVipInfo__ProtoDecoder.meta_status
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L7f
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.status = r0
        L7f:
            X.17zR r1 = com.bytedance.android.live.base.model.vip.UserVipInfo__ProtoDecoder.meta_vip_level
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L93
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.level = r0
        L93:
            X.17zR r1 = com.bytedance.android.live.base.model.vip.UserVipInfo__ProtoDecoder.meta_vip_level_name
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto La3
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.name = r0
        La3:
            X.17zR r1 = com.bytedance.android.live.base.model.vip.UserVipInfo__ProtoDecoder.meta_remaining_days
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lb7
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.remainTime = r0
        Lb7:
            X.17zR r1 = com.bytedance.android.live.base.model.vip.UserVipInfo__ProtoDecoder.meta_target_consume
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lcb
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.needConsume = r0
        Lcb:
            return r2
        Lcc:
            java.util.Map<java.lang.Long, java.lang.Boolean> r0 = r2.privileges
            if (r0 != 0) goto L33
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0AGP.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.live.base.model.vip.UserVipInfo");
    }
}
