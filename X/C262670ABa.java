package X;

/* renamed from: X.0ABa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C262670ABa {
    /* JADX WARN: Removed duplicated region for block: B:17:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodePremierePlay LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodePremierePlay r2 = new com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodePremierePlay
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r2.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.0ABa r0 = com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodePremierePlay__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodePremierePlay__ProtoDecoder.meta_start_time
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L2c
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.startTime = r0
        L2c:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodePremierePlay__ProtoDecoder.meta_play_text
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L3c
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.playText = r0
        L3c:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodePremierePlay__ProtoDecoder.meta_play_type
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L50
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.playType = r0
        L50:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodePremierePlay__ProtoDecoder.meta_highlights
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L75
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L5e:
            r2.highlights = r0
        L60:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodePremierePlay__ProtoDecoder.meta_text_duration
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L74
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.textDuration = r0
        L74:
            return r2
        L75:
            java.util.List<com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeHighLight> r0 = r2.highlights
            if (r0 != 0) goto L60
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L5e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C262670ABa.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodePremierePlay");
    }
}
