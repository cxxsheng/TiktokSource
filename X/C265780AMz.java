package X;

import com.bytedance.android.livesdk.chatroom.model.interact.ListRivalsSearchData__ProtoDecoder;

/* renamed from: X.0AMz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265780AMz {
    public static InterfaceC21248117ym LIZIZ() {
        return ListRivalsSearchData__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdk.chatroom.model.interact.ListRivalsSearchData LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdk.chatroom.model.interact.ListRivalsSearchData r2 = new com.bytedance.android.livesdk.chatroom.model.interact.ListRivalsSearchData
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r2.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.0AMz r0 = com.bytedance.android.livesdk.chatroom.model.interact.ListRivalsSearchData__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.ListRivalsSearchData__ProtoDecoder.meta_anchor_info_list
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L4d
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L26:
            r2.anchorInfo = r0
        L28:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.ListRivalsSearchData__ProtoDecoder.meta_has_more
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L3c
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.hasMore = r0
        L3c:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.ListRivalsSearchData__ProtoDecoder.meta_search_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L4c
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.searchId = r0
        L4c:
            return r2
        L4d:
            java.util.List<com.bytedance.android.livesdk.chatroom.model.interact.RivalsSearchAnchorInfo> r0 = r2.anchorInfo
            if (r0 != 0) goto L28
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C265780AMz.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdk.chatroom.model.interact.ListRivalsSearchData");
    }
}
