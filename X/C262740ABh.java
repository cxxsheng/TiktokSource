package X;

/* renamed from: X.0ABh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C262740ABh {
    /* JADX WARN: Removed duplicated region for block: B:11:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdkapi.depend.model.live.episode.MoreEntry LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdkapi.depend.model.live.episode.MoreEntry r2 = new com.bytedance.android.livesdkapi.depend.model.live.episode.MoreEntry
            r2.<init>()
            X.0ABh r0 = com.bytedance.android.livesdkapi.depend.model.live.episode.MoreEntry__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.episode.MoreEntry__ProtoDecoder.meta_background_colors
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lef
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L1d:
            r2.colors = r0
        L1f:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.episode.MoreEntry__ProtoDecoder.meta_extension_type
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L33
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.extensionType = r0
        L33:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.episode.MoreEntry__ProtoDecoder.meta_display_type
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L47
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.displayType = r0
        L47:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.episode.MoreEntry__ProtoDecoder.meta_episodes
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Le4
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L55:
            r2.episodes = r0
        L57:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.episode.MoreEntry__ProtoDecoder.meta_batch_size
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L6b
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.batchSize = r0
        L6b:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.episode.MoreEntry__ProtoDecoder.meta_episode_ids_str
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lda
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L79:
            r2.episodeIdsStr = r0
        L7b:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.episode.MoreEntry__ProtoDecoder.meta_title
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L8b
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.title = r0
        L8b:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.episode.MoreEntry__ProtoDecoder.meta_total
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L9f
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.total = r0
        L9f:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.episode.MoreEntry__ProtoDecoder.meta_second_title
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Laf
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.secondTitle = r0
        Laf:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.episode.MoreEntry__ProtoDecoder.meta_episode_ids
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Ld0
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        Lbd:
            r2.episodeIds = r0
        Lbf:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.episode.MoreEntry__ProtoDecoder.meta_desc
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lcf
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.desc = r0
        Lcf:
            return r2
        Ld0:
            java.util.List<java.lang.Long> r0 = r2.episodeIds
            if (r0 != 0) goto Lbf
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto Lbd
        Lda:
            java.util.List<java.lang.String> r0 = r2.episodeIdsStr
            if (r0 != 0) goto L7b
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L79
        Le4:
            java.util.List<com.bytedance.android.livesdkapi.depend.model.live.episode.AlbumItem> r0 = r2.episodes
            if (r0 != 0) goto L57
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L55
        Lef:
            java.util.List<java.lang.String> r0 = r2.colors
            if (r0 != 0) goto L1f
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C262740ABh.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdkapi.depend.model.live.episode.MoreEntry");
    }
}
