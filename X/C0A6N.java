package X;

import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerBattleConnectContent__ProtoDecoder;

/* renamed from: X.0A6N, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A6N {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkerBattleConnectContent__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerBattleConnectContent LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerBattleConnectContent r2 = new com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerBattleConnectContent
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r2.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.0A6N r0 = com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerBattleConnectContent__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerBattleConnectContent__ProtoDecoder.meta_live_core_ext_info
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L28
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.liveCoreExtInfo = r0
        L28:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerBattleConnectContent__ProtoDecoder.meta_rtc_ext_info
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L38
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.rtcExtInfo = r0
        L38:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerBattleConnectContent__ProtoDecoder.meta_linker_content_map
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L87
            java.lang.Object r0 = r3.get(r1)
            java.util.Map r0 = (java.util.Map) r0
        L46:
            r2.linkerContentMap = r0
        L48:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerBattleConnectContent__ProtoDecoder.meta_multi_channel_info
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L58
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.depend.model.live.linker.MultiChannelInfo r0 = (com.bytedance.android.livesdkapi.depend.model.live.linker.MultiChannelInfo) r0
            r2.multiChannelInfo = r0
        L58:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerBattleConnectContent__ProtoDecoder.meta_version
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L6c
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.version = r0
        L6c:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerBattleConnectContent__ProtoDecoder.meta_anchor_user_list
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L7d
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L7a:
            r2.anchorUserList = r0
        L7c:
            return r2
        L7d:
            java.util.List<com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser> r0 = r2.anchorUserList
            if (r0 != 0) goto L7c
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L7a
        L87:
            java.util.Map<java.lang.Long, com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent> r0 = r2.linkerContentMap
            if (r0 != 0) goto L48
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            goto L46
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0A6N.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerBattleConnectContent");
    }
}
