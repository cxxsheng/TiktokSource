package X;

/* renamed from: X.0uvY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1726770uvY {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:54:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r5, com.bytedance.im.core.model.Message r6, X.C1724660us9 r7) {
        /*
            r3 = 0
            if (r5 == 0) goto La0
            int r0 = r5.getEnterFrom()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
        Lb:
            r2 = 1
            if (r4 == 0) goto L9e
            int r1 = r4.intValue()
            r0 = 11
            if (r1 != r0) goto L75
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ABIMSendMessageResponseMobRefactor.LIZ()
            if (r0 == 0) goto L72
            if (r7 == 0) goto L72
            java.lang.String r0 = r7.LIZIZ
            if (r0 == 0) goto L72
            boolean r0 = com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt.isNonNullOrEmpty(r0)
            if (r0 != r2) goto L72
            java.lang.String r0 = r7.LIZIZ
        L2a:
            java.util.Map r4 = r6.getExt()
            java.lang.String r1 = "a:co_play"
            java.lang.Object r1 = r4.get(r1)
            if (r1 == 0) goto L63
            java.lang.String r0 = "co_play_full_screen"
        L38:
            if (r7 == 0) goto L61
            java.lang.String r2 = r7.LIZIZ
        L3c:
            java.lang.String r1 = "action_bar"
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L5c
            if (r7 == 0) goto L5f
            java.lang.String r2 = r7.LIZIZ
        L48:
            java.lang.String r1 = "click_emoji_reply_panel"
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r1 != 0) goto L5c
            if (r7 == 0) goto L54
            java.lang.String r3 = r7.LIZIZ
        L54:
            java.lang.String r1 = "click_chat_background_notice"
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 == 0) goto L5e
        L5c:
            java.lang.String r0 = r7.LIZIZ
        L5e:
            return r0
        L5f:
            r2 = r3
            goto L48
        L61:
            r2 = r3
            goto L3c
        L63:
            if (r0 != 0) goto L38
            if (r7 == 0) goto La3
            java.lang.String r0 = r7.LIZIZ
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto La3
            java.lang.String r0 = r7.LIZIZ
            return r0
        L72:
            java.lang.String r0 = "click_push"
            goto L2a
        L75:
            int r1 = r4.intValue()
            r0 = 27
            if (r1 == r0) goto L99
            int r1 = r4.intValue()
            r0 = 37
            if (r1 == r0) goto L99
            int r1 = r4.intValue()
            r0 = 31
            if (r1 != r0) goto L9e
            boolean r0 = r5.getLoadingByHalfScreen()
            if (r0 == 0) goto L96
            java.lang.String r0 = "co_play_mini_messasge"
            goto L2a
        L96:
            java.lang.String r0 = "click_input_box"
            goto L2a
        L99:
            java.lang.String r0 = r5.getEnterMethodForMob()
            goto L2a
        L9e:
            r0 = r3
            goto L2a
        La0:
            r4 = r3
            goto Lb
        La3:
            android.util.LruCache<java.lang.String, X.0vOd> r0 = X.C1727060uw1.LIZ
            java.lang.String r1 = r6.getUuid()
            java.lang.String r0 = "getUuid(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            X.0vOd r0 = X.C1727060uw1.LIZ(r1)
            boolean r0 = r0.LJIILIIL
            if (r0 == 0) goto Lb9
            java.lang.String r0 = "im_feed_bottom_reply_bar"
            return r0
        Lb9:
            java.lang.String r1 = "enter_method"
            if (r7 == 0) goto Ld2
            java.util.Map<java.lang.String, java.lang.String> r0 = r7.LJIIJJI
            if (r0 == 0) goto Ld2
            boolean r0 = r0.containsKey(r1)
            if (r0 != r2) goto Ld2
            java.util.Map<java.lang.String, java.lang.String> r0 = r7.LJIIJJI
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r0 = r0.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            return r0
        Ld2:
            java.lang.String r0 = "click"
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1726770uvY.LIZ(com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo, com.bytedance.im.core.model.Message, X.0us9):java.lang.String");
    }
}
