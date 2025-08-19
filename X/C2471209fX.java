package X;

import com.bytedance.android.livesdk.message.model.AdminRecordMessage__ProtoDecoder;

/* renamed from: X.09fX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2471209fX {
    public static InterfaceC21248117ym LIZIZ() {
        return AdminRecordMessage__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdk.message.model.AdminRecordMessage LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdk.message.model.AdminRecordMessage r2 = new com.bytedance.android.livesdk.message.model.AdminRecordMessage
            r2.<init>()
            X.09fX r0 = com.bytedance.android.livesdk.message.model.AdminRecordMessage__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.message.model.AdminRecordMessage__ProtoDecoder.meta_item_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L23
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.item_id = r0
        L23:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.AdminRecordMessage__ProtoDecoder.meta_draft_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L37
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.draft_id = r0
        L37:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.AdminRecordMessage__ProtoDecoder.meta_video_text
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L47
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.videoText = r0
        L47:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.AdminRecordMessage__ProtoDecoder.meta_video_text_extra
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L78
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L55:
            r2.textDescInfos = r0
        L57:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.AdminRecordMessage__ProtoDecoder.meta_admin
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L67
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.depend.model.live.AdminRecordAdminInfo r0 = (com.bytedance.android.livesdkapi.depend.model.live.AdminRecordAdminInfo) r0
            r2.admin = r0
        L67:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.AdminRecordMessage__ProtoDecoder.meta_common
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L77
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.message.CommonMessageData r0 = (com.bytedance.android.livesdkapi.message.CommonMessageData) r0
            r2.baseMessage = r0
        L77:
            return r2
        L78:
            java.util.List<com.bytedance.android.livesdkapi.depend.model.live.PublishItemTextExtraInfo> r0 = r2.textDescInfos
            if (r0 != 0) goto L57
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L55
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2471209fX.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdk.message.model.AdminRecordMessage");
    }
}
