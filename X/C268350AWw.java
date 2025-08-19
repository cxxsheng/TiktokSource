package X;

/* renamed from: X.0AWw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C268350AWw {
    /* JADX WARN: Removed duplicated region for block: B:15:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZ(com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra r6, java.util.Map<java.lang.String, java.lang.String> r7) {
        /*
            java.lang.String r0 = "logMap"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r5 = 0
            java.lang.String r4 = "none"
            if (r6 == 0) goto L37
            java.util.List r0 = r6.getSemiFriendTags()
            if (r0 == 0) goto L37
            java.util.Iterator r3 = r0.iterator()
        L14:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L74
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.bytedance.android.livesdk.link.model.IBattleRivalTag r0 = (com.bytedance.android.livesdk.link.model.IBattleRivalTag) r0
            int r1 = r0.getTagType()
            com.bytedance.android.livesdk.link.model.IBattleRivalTag$TagType r0 = com.bytedance.android.livesdk.link.model.IBattleRivalTag.TagType.TypeRelation
            int r0 = r0.ordinal()
            if (r1 != r0) goto L14
        L2d:
            com.bytedance.android.livesdk.link.model.IBattleRivalTag r2 = (com.bytedance.android.livesdk.link.model.IBattleRivalTag) r2
            if (r2 == 0) goto L37
            java.lang.String r1 = r2.getTagDesc()
            if (r1 != 0) goto L38
        L37:
            r1 = r4
        L38:
            java.lang.String r0 = "relationship_tag_type"
            r7.put(r0, r1)
            if (r6 == 0) goto L6e
            java.util.List r0 = r6.getSemiFriendTags()
            if (r0 == 0) goto L6e
            java.util.Iterator r3 = r0.iterator()
        L49:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L63
            java.lang.Object r2 = r3.next()
            r0 = r2
            com.bytedance.android.livesdk.link.model.IBattleRivalTag r0 = (com.bytedance.android.livesdk.link.model.IBattleRivalTag) r0
            int r1 = r0.getTagType()
            com.bytedance.android.livesdk.link.model.IBattleRivalTag$TagType r0 = com.bytedance.android.livesdk.link.model.IBattleRivalTag.TagType.TypePower
            int r0 = r0.ordinal()
            if (r1 != r0) goto L49
            r5 = r2
        L63:
            com.bytedance.android.livesdk.link.model.IBattleRivalTag r5 = (com.bytedance.android.livesdk.link.model.IBattleRivalTag) r5
            if (r5 == 0) goto L6e
            java.lang.String r0 = r5.getTagDesc()
            if (r0 == 0) goto L6e
            r4 = r0
        L6e:
            java.lang.String r0 = "strength_tag_type"
            r7.put(r0, r4)
            return
        L74:
            r2 = r5
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C268350AWw.LIZ(com.bytedance.android.livesdk.link.model.IBattleLinkerInviteMessageExtra, java.util.Map):void");
    }
}
