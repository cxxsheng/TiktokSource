package X;

/* renamed from: X.0ABP, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ABP {
    /* JADX WARN: Removed duplicated region for block: B:14:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdkapi.depend.model.live.episode.CommentSpecialEffectData LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdkapi.depend.model.live.episode.CommentSpecialEffectData r2 = new com.bytedance.android.livesdkapi.depend.model.live.episode.CommentSpecialEffectData
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r2.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.0ABP r0 = com.bytedance.android.livesdkapi.depend.model.live.episode.CommentSpecialEffectData__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.episode.CommentSpecialEffectData__ProtoDecoder.meta_comment_special_effect_type
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L2c
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.commentSpecialEffectType = r0
        L2c:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.episode.CommentSpecialEffectData__ProtoDecoder.meta_effect_type_sdk_key
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L3c
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.mEffectTypeSdkKey = r0
        L3c:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.episode.CommentSpecialEffectData__ProtoDecoder.meta_masked_offset_list
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L75
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L4a:
            r2.maskedOffsetList = r0
        L4c:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.episode.CommentSpecialEffectData__ProtoDecoder.meta_max_comment_count_per_effect
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L60
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            int r0 = r0.intValue()
            r2.mMaxCommentCountPerEffect = r0
        L60:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.episode.CommentSpecialEffectData__ProtoDecoder.meta_special_effect_interval
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L74
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.specialEffectInterval = r0
        L74:
            return r2
        L75:
            java.util.List<com.bytedance.android.livesdkapi.depend.model.live.episode.CommentSpecialEffectData$TimeRange> r0 = r2.maskedOffsetList
            if (r0 != 0) goto L4c
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L4a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0ABP.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdkapi.depend.model.live.episode.CommentSpecialEffectData");
    }
}
