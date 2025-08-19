package X;

import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerUpdateUserContent__ProtoDecoder;

/* renamed from: X.0AOE, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AOE {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkerUpdateUserContent__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerUpdateUserContent LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerUpdateUserContent r2 = new com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerUpdateUserContent
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r2.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.0AOE r0 = com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerUpdateUserContent__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerUpdateUserContent__ProtoDecoder.meta_version
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L2c
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.version = r0
        L2c:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerUpdateUserContent__ProtoDecoder.meta_update_info
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lea
            java.lang.Object r0 = r3.get(r1)
            java.util.Map r0 = (java.util.Map) r0
        L3a:
            r2.updateInfo = r0
        L3c:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerUpdateUserContent__ProtoDecoder.meta_linked_users
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Ldf
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L4a:
            r2.mLinkUsers = r0
        L4c:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerUpdateUserContent__ProtoDecoder.meta_extra
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L5c
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.extra = r0
        L5c:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerUpdateUserContent__ProtoDecoder.meta_from_open_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L6c
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.fromOpenId = r0
        L6c:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerUpdateUserContent__ProtoDecoder.meta_from_user_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L80
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.fromUserId = r0
        L80:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerUpdateUserContent__ProtoDecoder.meta_to_user_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L94
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.toUserId = r0
        L94:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerUpdateUserContent__ProtoDecoder.meta_linker_content_map
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Ld5
            java.lang.Object r0 = r3.get(r1)
            java.util.Map r0 = (java.util.Map) r0
        La2:
            r2.linkerContentMap = r0
        La4:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerUpdateUserContent__ProtoDecoder.meta_to_open_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lb4
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.toOpenId = r0
        Lb4:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerUpdateUserContent__ProtoDecoder.meta_ack_message
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lc4
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.ackMessage = r0
        Lc4:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerUpdateUserContent__ProtoDecoder.meta_client_ui_info
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Ld4
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.depend.message.ClientUIInfo r0 = (com.bytedance.android.livesdkapi.depend.message.ClientUIInfo) r0
            r2.clientUIInfo = r0
        Ld4:
            return r2
        Ld5:
            java.util.Map<java.lang.Long, com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent> r0 = r2.linkerContentMap
            if (r0 != 0) goto La4
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            goto La2
        Ldf:
            java.util.List<com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge> r0 = r2.mLinkUsers
            if (r0 != 0) goto L4c
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L4a
        Lea:
            java.util.Map<java.lang.String, java.lang.String> r0 = r2.updateInfo
            if (r0 != 0) goto L3c
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            goto L3a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0AOE.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerUpdateUserContent");
    }
}
