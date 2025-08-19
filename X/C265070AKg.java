package X;

import com.bytedance.android.livesdk.message.model.RoomIntroMessage__ProtoDecoder;

/* renamed from: X.0AKg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265070AKg {
    public static InterfaceC21248117ym LIZIZ() {
        return RoomIntroMessage__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C265080AKh LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            X.0AKh r2 = new X.0AKh
            r2.<init>()
            X.0AKg r0 = com.bytedance.android.livesdk.message.model.RoomIntroMessage__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.message.model.RoomIntroMessage__ProtoDecoder.meta_user
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L1f
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.base.model.user.User r0 = (com.bytedance.android.live.base.model.user.User) r0
            r2.a = r0
        L1f:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.RoomIntroMessage__ProtoDecoder.meta_style
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L33
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            int r0 = r0.intValue()
            r2.b = r0
        L33:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.RoomIntroMessage__ProtoDecoder.meta_intro
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L43
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.c = r0
        L43:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.RoomIntroMessage__ProtoDecoder.meta_label
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Le2
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L51:
            r2.d = r0
        L53:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.RoomIntroMessage__ProtoDecoder.meta_intro_labels
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Ld8
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L61:
            r2.e = r0
        L63:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.RoomIntroMessage__ProtoDecoder.meta_intro_video_item_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L73
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            r2.g = r0
        L73:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.RoomIntroMessage__ProtoDecoder.meta_intro_video_title
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L83
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.h = r0
        L83:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.RoomIntroMessage__ProtoDecoder.meta_public_area_common
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L93
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.message.PublicAreaCommon r0 = (com.bytedance.android.livesdkapi.message.PublicAreaCommon) r0
            r2.j = r0
        L93:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.RoomIntroMessage__ProtoDecoder.meta_poi_enabled
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto La7
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.k = r0
        La7:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.RoomIntroMessage__ProtoDecoder.meta_appointment_info
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lb7
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.service.com.bytedance.android.livesdkapi.message.AppointmentInfo r0 = (com.bytedance.android.livesdkapi.service.com.bytedance.android.livesdkapi.message.AppointmentInfo) r0
            r2.l = r0
        Lb7:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.RoomIntroMessage__ProtoDecoder.meta_anchor_location_poi_info
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lc7
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.depend.model.live.AnchorLocationPoiInfo r0 = (com.bytedance.android.livesdkapi.depend.model.live.AnchorLocationPoiInfo) r0
            r2.p = r0
        Lc7:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.RoomIntroMessage__ProtoDecoder.meta_common
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Ld7
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.message.CommonMessageData r0 = (com.bytedance.android.livesdkapi.message.CommonMessageData) r0
            r2.baseMessage = r0
        Ld7:
            return r2
        Ld8:
            java.util.List<com.bytedance.android.livesdkapi.depend.model.live.RoomIntroLabel> r0 = r2.e
            if (r0 != 0) goto L63
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L61
        Le2:
            java.util.List<java.lang.String> r0 = r2.d
            if (r0 != 0) goto L53
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L51
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C265070AKg.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):X.0AKh");
    }
}
