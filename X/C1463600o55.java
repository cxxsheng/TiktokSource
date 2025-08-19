package X;

/* renamed from: X.0o55, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1463600o55 {
    /* JADX WARN: Removed duplicated region for block: B:17:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.live.broadcast.api.model.CategoryNode LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.live.broadcast.api.model.CategoryNode r2 = new com.bytedance.android.live.broadcast.api.model.CategoryNode
            r2.<init>()
            X.0o55 r0 = com.bytedance.android.live.broadcast.api.model.CategoryNode__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.live.broadcast.api.model.CategoryNode__ProtoDecoder.meta_can_choose
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L23
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.canChoose = r0
        L23:
            X.17zR r1 = com.bytedance.android.live.broadcast.api.model.CategoryNode__ProtoDecoder.meta_challenge_name
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L33
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.challengeName = r0
        L33:
            X.17zR r1 = com.bytedance.android.live.broadcast.api.model.CategoryNode__ProtoDecoder.meta_is_other_category
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L47
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.isOtherCategory = r0
        L47:
            X.17zR r1 = com.bytedance.android.live.broadcast.api.model.CategoryNode__ProtoDecoder.meta_sub_categorys
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Le6
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L55:
            r2.subCategories = r0
        L57:
            X.17zR r1 = com.bytedance.android.live.broadcast.api.model.CategoryNode__ProtoDecoder.meta_level
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L67
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            r2.level = r0
        L67:
            X.17zR r1 = com.bytedance.android.live.broadcast.api.model.CategoryNode__ProtoDecoder.meta_unchoose_msg
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L77
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.unChooseMsg = r0
        L77:
            X.17zR r1 = com.bytedance.android.live.broadcast.api.model.CategoryNode__ProtoDecoder.meta_category_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L87
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            r2.categoryId = r0
        L87:
            X.17zR r1 = com.bytedance.android.live.broadcast.api.model.CategoryNode__ProtoDecoder.meta_challenge_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L97
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            r2.challengeId = r0
        L97:
            X.17zR r1 = com.bytedance.android.live.broadcast.api.model.CategoryNode__ProtoDecoder.meta_title
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto La7
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.title = r0
        La7:
            X.17zR r1 = com.bytedance.android.live.broadcast.api.model.CategoryNode__ProtoDecoder.meta_category_app_android
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Ldc
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        Lb5:
            r2.categoryAppAndroid = r0
        Lb7:
            X.17zR r1 = com.bytedance.android.live.broadcast.api.model.CategoryNode__ProtoDecoder.meta_orientation
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lcb
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            int r0 = r0.intValue()
            r2.orientation = r0
        Lcb:
            X.17zR r1 = com.bytedance.android.live.broadcast.api.model.CategoryNode__ProtoDecoder.meta_challenge_id_str
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Ldb
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.challengeIdStr = r0
        Ldb:
            return r2
        Ldc:
            java.util.List<java.lang.String> r0 = r2.categoryAppAndroid
            if (r0 != 0) goto Lb7
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto Lb5
        Le6:
            java.util.List<com.bytedance.android.live.broadcast.api.model.CategoryNode> r0 = r2.subCategories
            if (r0 != 0) goto L57
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L55
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1463600o55.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.live.broadcast.api.model.CategoryNode");
    }
}
