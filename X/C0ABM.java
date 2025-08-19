package X;

/* renamed from: X.0ABM, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ABM {
    /* JADX WARN: Removed duplicated region for block: B:12:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdkapi.depend.model.live.episode.MoreSpectacular LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdkapi.depend.model.live.episode.MoreSpectacular r2 = new com.bytedance.android.livesdkapi.depend.model.live.episode.MoreSpectacular
            r2.<init>()
            X.0ABM r0 = com.bytedance.android.livesdkapi.depend.model.live.episode.MoreSpectacular__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.episode.MoreSpectacular__ProtoDecoder.meta_episodes
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lac
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L1d:
            r2.episodes = r0
        L1f:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.episode.MoreSpectacular__ProtoDecoder.meta_more_entry_list
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto La2
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L2d:
            r2.moreEntryList = r0
        L2f:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.episode.MoreSpectacular__ProtoDecoder.meta_title
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L3f
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.title = r0
        L3f:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.episode.MoreSpectacular__ProtoDecoder.meta_background_colors
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L98
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L4d:
            r2.colors = r0
        L4f:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.episode.MoreSpectacular__ProtoDecoder.meta_total
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L63
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.total = r0
        L63:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.episode.MoreSpectacular__ProtoDecoder.meta_extension_type
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L77
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.extensionType = r0
        L77:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.episode.MoreSpectacular__ProtoDecoder.meta_more_seasons
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L87
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.depend.model.live.episode.MoreSeason r0 = (com.bytedance.android.livesdkapi.depend.model.live.episode.MoreSeason) r0
            r2.moreSeason = r0
        L87:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.episode.MoreSpectacular__ProtoDecoder.meta_desc
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L97
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.desc = r0
        L97:
            return r2
        L98:
            java.util.List<java.lang.String> r0 = r2.colors
            if (r0 != 0) goto L4f
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L4d
        La2:
            java.util.List<com.bytedance.android.livesdkapi.depend.model.live.episode.MoreEntry> r0 = r2.moreEntryList
            if (r0 != 0) goto L2f
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L2d
        Lac:
            java.util.List<com.bytedance.android.livesdkapi.depend.model.live.episode.AlbumItem> r0 = r2.episodes
            if (r0 != 0) goto L1f
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0ABM.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdkapi.depend.model.live.episode.MoreSpectacular");
    }
}
