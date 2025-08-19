package X;

import com.bytedance.android.live.base.model.user.BroadcastConfig__ProtoDecoder;

/* renamed from: X.1IFt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2384461IFt {
    public static InterfaceC21248117ym LIZIZ() {
        return BroadcastConfig__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.live.base.model.user.BroadcastConfig LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.live.base.model.user.BroadcastConfig r2 = new com.bytedance.android.live.base.model.user.BroadcastConfig
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r2.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.1IFt r0 = com.bytedance.android.live.base.model.user.BroadcastConfig__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.live.base.model.user.BroadcastConfig__ProtoDecoder.meta_scheduled_notice_switch_display
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L2c
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.scheduledNoticeSwitchDisplay = r0
        L2c:
            X.17zR r1 = com.bytedance.android.live.base.model.user.BroadcastConfig__ProtoDecoder.meta_next_scheduled_time
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L40
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.nextScheduledTime = r0
        L40:
            X.17zR r1 = com.bytedance.android.live.base.model.user.BroadcastConfig__ProtoDecoder.meta_scheduled_notice_switch
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L54
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.scheduledNoticeSwitch = r0
        L54:
            X.17zR r1 = com.bytedance.android.live.base.model.user.BroadcastConfig__ProtoDecoder.meta_scheduled_profile_switch
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L68
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.scheduledProfileSwitch = r0
        L68:
            X.17zR r1 = com.bytedance.android.live.base.model.user.BroadcastConfig__ProtoDecoder.meta_subscribe_status
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L7c
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.subscribeStatus = r0
        L7c:
            X.17zR r1 = com.bytedance.android.live.base.model.user.BroadcastConfig__ProtoDecoder.meta_scheduled_days
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L90
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.scheduledDays = r0
        L90:
            X.17zR r1 = com.bytedance.android.live.base.model.user.BroadcastConfig__ProtoDecoder.meta_scheduled_time_text
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto La0
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.scheduledTimeText = r0
        La0:
            X.17zR r1 = com.bytedance.android.live.base.model.user.BroadcastConfig__ProtoDecoder.meta_appointment_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lb4
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.appointmentId = r0
        Lb4:
            X.17zR r1 = com.bytedance.android.live.base.model.user.BroadcastConfig__ProtoDecoder.meta_scheduled_time
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lc4
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.scheduledTime = r0
        Lc4:
            X.17zR r1 = com.bytedance.android.live.base.model.user.BroadcastConfig__ProtoDecoder.meta_scheduled_week_days
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Le9
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        Ld2:
            r2.scheduledWeekDays = r0
        Ld4:
            X.17zR r1 = com.bytedance.android.live.base.model.user.BroadcastConfig__ProtoDecoder.meta_scheduled_master_switch
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Le8
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.scheduledMasterSwitch = r0
        Le8:
            return r2
        Le9:
            java.util.List<java.lang.Integer> r0 = r2.scheduledWeekDays
            if (r0 != 0) goto Ld4
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto Ld2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2384461IFt.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.live.base.model.user.BroadcastConfig");
    }
}
