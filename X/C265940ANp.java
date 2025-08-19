package X;

import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerEnterContent__ProtoDecoder;

/* renamed from: X.0ANp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265940ANp {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkerEnterContent__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008c  */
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
    public static com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerEnterContent LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerEnterContent r2 = new com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerEnterContent
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r2.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.0ANp r0 = com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerEnterContent__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerEnterContent__ProtoDecoder.meta_version
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L2c
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.mVersion = r0
        L2c:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerEnterContent__ProtoDecoder.meta_linked_users
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Le9
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L3a:
            r2.mLinkUsers = r0
        L3c:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerEnterContent__ProtoDecoder.meta_user_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L50
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.mUserId = r0
        L50:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerEnterContent__ProtoDecoder.meta_apply_type
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L64
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.mApplyType = r0
        L64:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerEnterContent__ProtoDecoder.meta_pre_link_users
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Ldf
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L72:
            r2.preOnlineUsers = r0
        L74:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerEnterContent__ProtoDecoder.meta_match_effect
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L84
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.depend.model.live.linker.MatchEffect r0 = (com.bytedance.android.livesdkapi.depend.model.live.linker.MatchEffect) r0
            r2.mMatchEffect = r0
        L84:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerEnterContent__ProtoDecoder.meta_city_effect
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L94
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.depend.model.live.linker.CityEffect r0 = (com.bytedance.android.livesdkapi.depend.model.live.linker.CityEffect) r0
            r2.mCityEffect = r0
        L94:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerEnterContent__ProtoDecoder.meta_linker_content_map
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Ld5
            java.lang.Object r0 = r3.get(r1)
            java.util.Map r0 = (java.util.Map) r0
        La2:
            r2.mLinkerContentMap = r0
        La4:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerEnterContent__ProtoDecoder.meta_msg_board_item
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lb4
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.liveinteract.plantform.model.IMessageBoardInfo r0 = (com.bytedance.android.live.liveinteract.plantform.model.IMessageBoardInfo) r0
            r2.messageBoardInfo = r0
        Lb4:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerEnterContent__ProtoDecoder.meta_user_open_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lc4
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.mUserOpenId = r0
        Lc4:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerEnterContent__ProtoDecoder.meta_client_ui_info
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Ld4
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.depend.message.ClientUIInfo r0 = (com.bytedance.android.livesdkapi.depend.message.ClientUIInfo) r0
            r2.clientUIInfo = r0
        Ld4:
            return r2
        Ld5:
            java.util.Map<java.lang.Long, com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent> r0 = r2.mLinkerContentMap
            if (r0 != 0) goto La4
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            goto La2
        Ldf:
            java.util.List<com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser> r0 = r2.preOnlineUsers
            if (r0 != 0) goto L74
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L72
        Le9:
            java.util.List<com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser> r0 = r2.mLinkUsers
            if (r0 != 0) goto L3c
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L3a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C265940ANp.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerEnterContent");
    }
}
