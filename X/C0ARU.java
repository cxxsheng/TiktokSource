package X;

/* renamed from: X.0ARU, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ARU {
    /* JADX WARN: Removed duplicated region for block: B:12:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C0ARV LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            X.0ARV r2 = new X.0ARV
            r2.<init>()
            X.0ARU r0 = com.bytedance.android.livesdk.chatroom.interact.model.RivalsListsData__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.interact.model.RivalsListsData__ProtoDecoder.meta_recommend_list
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lc3
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L1d:
            r2.LIZJ = r0
        L1f:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.interact.model.RivalsListsData__ProtoDecoder.meta_rival_extra_infos
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lb8
            java.lang.Object r0 = r3.get(r1)
            java.util.Map r0 = (java.util.Map) r0
        L2d:
            r2.LIZLLL = r0
        L2f:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.interact.model.RivalsListsData__ProtoDecoder.meta_search_bar
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L3f
            java.lang.Object r0 = r3.get(r1)
            X.0ASA r0 = (X.C0ASA) r0
            r2.LJFF = r0
        L3f:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.interact.model.RivalsListsData__ProtoDecoder.meta_followedlist_group_name
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L4f
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.LJIIIZ = r0
        L4f:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.interact.model.RivalsListsData__ProtoDecoder.meta_tab_locate
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L63
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            int r0 = r0.intValue()
            r2.LJIIIIZZ = r0
        L63:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.interact.model.RivalsListsData__ProtoDecoder.meta_followed_list
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lae
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L71:
            r2.LIZ = r0
        L73:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.interact.model.RivalsListsData__ProtoDecoder.meta_tips
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L83
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.LJ = r0
        L83:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.interact.model.RivalsListsData__ProtoDecoder.meta_tags
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto La4
            java.lang.Object r0 = r3.get(r1)
            java.util.Map r0 = (java.util.Map) r0
        L91:
            r2.LJI = r0
        L93:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.interact.model.RivalsListsData__ProtoDecoder.meta_activity_data
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto La3
            java.lang.Object r0 = r3.get(r1)
            X.0ART r0 = (X.C0ART) r0
            r2.LJII = r0
        La3:
            return r2
        La4:
            java.util.Map<java.lang.Long, X.0ARi> r0 = r2.LJI
            if (r0 != 0) goto L93
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            goto L91
        Lae:
            java.util.List<com.bytedance.android.livesdkapi.depend.model.live.Room> r0 = r2.LIZ
            if (r0 != 0) goto L73
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L71
        Lb8:
            java.util.Map<java.lang.Long, com.bytedance.android.livesdk.chatroom.interact.model.RivalExtraInfo> r0 = r2.LIZLLL
            if (r0 != 0) goto L2f
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            goto L2d
        Lc3:
            java.util.List<com.bytedance.android.livesdkapi.depend.model.live.Room> r0 = r2.LIZJ
            if (r0 != 0) goto L1f
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0ARU.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):X.0ARV");
    }
}
