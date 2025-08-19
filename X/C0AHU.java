package X;

/* renamed from: X.0AHU, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AHU {
    /* JADX WARN: Removed duplicated region for block: B:12:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdk.interactivity.api.expression.ShowEmojiListResponse LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdk.interactivity.api.expression.ShowEmojiListResponse r2 = new com.bytedance.android.livesdk.interactivity.api.expression.ShowEmojiListResponse
            r2.<init>()
            X.0AHU r0 = com.bytedance.android.livesdk.interactivity.api.expression.ShowEmojiListResponse__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.interactivity.api.expression.ShowEmojiListResponse__ProtoDecoder.meta_season_emojis
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L4e
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L1d:
            r2.seasonEmojis = r0
        L1f:
            X.17zR r1 = com.bytedance.android.livesdk.interactivity.api.expression.ShowEmojiListResponse__ProtoDecoder.meta_default_emojis
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L44
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L2d:
            r2.defaultEmojis = r0
        L2f:
            X.17zR r1 = com.bytedance.android.livesdk.interactivity.api.expression.ShowEmojiListResponse__ProtoDecoder.meta_default_emoji_expire
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L43
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.defaultEmojiExpire = r0
        L43:
            return r2
        L44:
            java.util.List<com.bytedance.android.livesdk.interactivity.api.expression.ShowEmojiInfo> r0 = r2.defaultEmojis
            if (r0 != 0) goto L2f
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L2d
        L4e:
            java.util.List<com.bytedance.android.livesdk.interactivity.api.expression.ShowEmojiInfo> r0 = r2.seasonEmojis
            if (r0 != 0) goto L1f
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0AHU.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdk.interactivity.api.expression.ShowEmojiListResponse");
    }
}
