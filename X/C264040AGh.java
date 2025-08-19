package X;

import com.bytedance.android.livesdkapi.depend.model.live.SimpleAnnouncementInfo__ProtoDecoder;

/* renamed from: X.0AGh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C264040AGh {
    public static InterfaceC21248117ym LIZIZ() {
        return SimpleAnnouncementInfo__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdkapi.depend.model.live.SimpleAnnouncementInfo LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdkapi.depend.model.live.SimpleAnnouncementInfo r2 = new com.bytedance.android.livesdkapi.depend.model.live.SimpleAnnouncementInfo
            r2.<init>()
            X.0AGh r0 = com.bytedance.android.livesdkapi.depend.model.live.SimpleAnnouncementInfo__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.SimpleAnnouncementInfo__ProtoDecoder.meta_scheduled_time_text
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L1f
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.scheduledTimeText = r0
        L1f:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.SimpleAnnouncementInfo__ProtoDecoder.meta_appointment_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L33
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.appointmentId = r0
        L33:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.SimpleAnnouncementInfo__ProtoDecoder.meta_scheduled_date
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L47
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.scheduleDate = r0
        L47:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.SimpleAnnouncementInfo__ProtoDecoder.meta_content
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L57
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.content = r0
        L57:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.SimpleAnnouncementInfo__ProtoDecoder.meta_subscribed
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L6b
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.subscribed = r0
        L6b:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.SimpleAnnouncementInfo__ProtoDecoder.meta_scheduled_weekdays
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L90
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L79:
            r2.scheduleWeekdays = r0
        L7b:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.SimpleAnnouncementInfo__ProtoDecoder.meta_scheduled_time
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L8f
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.scheduleTime = r0
        L8f:
            return r2
        L90:
            java.util.List<java.lang.Integer> r0 = r2.scheduleWeekdays
            if (r0 != 0) goto L7b
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L79
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C264040AGh.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdkapi.depend.model.live.SimpleAnnouncementInfo");
    }
}
