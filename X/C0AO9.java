package X;

import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerLeaveContent__ProtoDecoder;

/* renamed from: X.0AO9, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AO9 {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkerLeaveContent__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerLeaveContent LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerLeaveContent r2 = new com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerLeaveContent
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r2.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.0AO9 r0 = com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerLeaveContent__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerLeaveContent__ProtoDecoder.meta_version
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L2c
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.version = r0
        L2c:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerLeaveContent__ProtoDecoder.meta_user_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L40
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.mUserId = r0
        L40:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerLeaveContent__ProtoDecoder.meta_open_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L50
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.openUserId = r0
        L50:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerLeaveContent__ProtoDecoder.meta_linked_users
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lb9
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L5e:
            r2.mLinkUsers = r0
        L60:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerLeaveContent__ProtoDecoder.meta_pre_link_users
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Laf
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L6e:
            r2.preOnlineUsers = r0
        L70:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerLeaveContent__ProtoDecoder.meta_linker_content_map
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto La5
            java.lang.Object r0 = r3.get(r1)
            java.util.Map r0 = (java.util.Map) r0
        L7e:
            r2.linkerContentMap = r0
        L80:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerLeaveContent__ProtoDecoder.meta_leave_source
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L94
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            long r0 = r0.longValue()
            r2.leaveSource = r0
        L94:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerLeaveContent__ProtoDecoder.meta_client_ui_info
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto La4
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.depend.message.ClientUIInfo r0 = (com.bytedance.android.livesdkapi.depend.message.ClientUIInfo) r0
            r2.clientUIInfo = r0
        La4:
            return r2
        La5:
            java.util.Map<java.lang.Long, com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent> r0 = r2.linkerContentMap
            if (r0 != 0) goto L80
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            goto L7e
        Laf:
            java.util.List<com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser> r0 = r2.preOnlineUsers
            if (r0 != 0) goto L70
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L6e
        Lb9:
            java.util.List<com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser> r0 = r2.mLinkUsers
            if (r0 != 0) goto L60
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L5e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0AO9.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerLeaveContent");
    }
}
