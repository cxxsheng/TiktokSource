package X;

import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerCrossRoomUpdateContent__ProtoDecoder;

/* renamed from: X.0AO7, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AO7 {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkerCrossRoomUpdateContent__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C0AO8 LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            X.0AO8 r2 = new X.0AO8
            r2.<init>()
            X.0AO7 r0 = com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerCrossRoomUpdateContent__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerCrossRoomUpdateContent__ProtoDecoder.meta_from_room_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L23
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.LIZ = r0
        L23:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerCrossRoomUpdateContent__ProtoDecoder.meta_to_room_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L37
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.LIZIZ = r0
        L37:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerCrossRoomUpdateContent__ProtoDecoder.meta_update_info
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto La0
            java.lang.Object r0 = r3.get(r1)
            java.util.Map r0 = (java.util.Map) r0
        L45:
            r2.LIZJ = r0
        L47:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerCrossRoomUpdateContent__ProtoDecoder.meta_linked_users
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L96
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L55:
            r2.LIZLLL = r0
        L57:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerCrossRoomUpdateContent__ProtoDecoder.meta_version
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L6b
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.LJ = r0
        L6b:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerCrossRoomUpdateContent__ProtoDecoder.meta_linker_content_map
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L8c
            java.lang.Object r0 = r3.get(r1)
            java.util.Map r0 = (java.util.Map) r0
        L79:
            r2.LJFF = r0
        L7b:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.linker.LinkerCrossRoomUpdateContent__ProtoDecoder.meta_client_ui_info
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L8b
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.depend.message.ClientUIInfo r0 = (com.bytedance.android.livesdkapi.depend.message.ClientUIInfo) r0
            r2.LJI = r0
        L8b:
            return r2
        L8c:
            java.util.Map<java.lang.Long, com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent> r0 = r2.LJFF
            if (r0 != 0) goto L7b
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            goto L79
        L96:
            java.util.List<com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser> r0 = r2.LIZLLL
            if (r0 != 0) goto L57
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L55
        La0:
            java.util.Map<java.lang.String, java.lang.String> r0 = r2.LIZJ
            if (r0 != 0) goto L47
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            goto L45
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0AO7.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):X.0AO8");
    }
}
