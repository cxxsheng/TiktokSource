package X;

import com.bytedance.android.live.liveinteract.multianchor.model.OpenGameInfo__ProtoDecoder;

/* renamed from: X.0A2j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C260420A2j {
    public static InterfaceC21248117ym LIZIZ() {
        return OpenGameInfo__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.live.liveinteract.multianchor.model.OpenGameInfo LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.live.liveinteract.multianchor.model.OpenGameInfo r2 = new com.bytedance.android.live.liveinteract.multianchor.model.OpenGameInfo
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r2.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.0A2j r0 = com.bytedance.android.live.liveinteract.multianchor.model.OpenGameInfo__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.live.liveinteract.multianchor.model.OpenGameInfo__ProtoDecoder.meta_app_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L28
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.appId = r0
        L28:
            X.17zR r1 = com.bytedance.android.live.liveinteract.multianchor.model.OpenGameInfo__ProtoDecoder.meta_game_type
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L3c
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.gameType = r0
        L3c:
            X.17zR r1 = com.bytedance.android.live.liveinteract.multianchor.model.OpenGameInfo__ProtoDecoder.meta_game_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L50
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.game_id = r0
        L50:
            X.17zR r1 = com.bytedance.android.live.liveinteract.multianchor.model.OpenGameInfo__ProtoDecoder.meta_link_game_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L64
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.link_game_id = r0
        L64:
            X.17zR r1 = com.bytedance.android.live.liveinteract.multianchor.model.OpenGameInfo__ProtoDecoder.meta_linker_extra
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L74
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.linkExtra = r0
        L74:
            X.17zR r1 = com.bytedance.android.live.liveinteract.multianchor.model.OpenGameInfo__ProtoDecoder.meta_anchor_open_game_role_infos
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto La5
            java.lang.Object r0 = r3.get(r1)
            java.util.Map r0 = (java.util.Map) r0
        L82:
            r2.roleInfos = r0
        L84:
            X.17zR r1 = com.bytedance.android.live.liveinteract.multianchor.model.OpenGameInfo__ProtoDecoder.meta_stream_url
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L94
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.depend.model.live.StreamUrl r0 = (com.bytedance.android.livesdkapi.depend.model.live.StreamUrl) r0
            r2.streamUrl = r0
        L94:
            X.17zR r1 = com.bytedance.android.live.liveinteract.multianchor.model.OpenGameInfo__ProtoDecoder.meta_game_extra
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto La4
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.gameExtra = r0
        La4:
            return r2
        La5:
            java.util.Map<java.lang.String, com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkerGameRole> r0 = r2.roleInfos
            if (r0 != 0) goto L84
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            goto L82
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C260420A2j.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.live.liveinteract.multianchor.model.OpenGameInfo");
    }
}
