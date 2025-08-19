package X;

/* renamed from: X.0apY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C954250apY {
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.live.base.model.user.ProfileTagContent LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.live.base.model.user.ProfileTagContent r2 = new com.bytedance.android.live.base.model.user.ProfileTagContent
            r2.<init>()
            X.0apY r0 = com.bytedance.android.live.base.model.user.ProfileTagContent__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.live.base.model.user.ProfileTagContent__ProtoDecoder.meta_tag_type
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L23
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.tagType = r0
        L23:
            X.17zR r1 = com.bytedance.android.live.base.model.user.ProfileTagContent__ProtoDecoder.meta_bg_color
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L33
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.base.model.user.ProfileTagContent$BgColor r0 = (com.bytedance.android.live.base.model.user.ProfileTagContent.BgColor) r0
            r2.bgColor = r0
        L33:
            X.17zR r1 = com.bytedance.android.live.base.model.user.ProfileTagContent__ProtoDecoder.meta_is_bg_picture
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L47
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.isBgPicture = r0
        L47:
            X.17zR r1 = com.bytedance.android.live.base.model.user.ProfileTagContent__ProtoDecoder.meta_tag_content
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L57
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.base.model.message.IText r0 = (com.bytedance.android.live.base.model.message.IText) r0
            r2.tagContent = r0
        L57:
            X.17zR r1 = com.bytedance.android.live.base.model.user.ProfileTagContent__ProtoDecoder.meta_is_click_tag
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L6b
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.canClick = r0
        L6b:
            X.17zR r1 = com.bytedance.android.live.base.model.user.ProfileTagContent__ProtoDecoder.meta_schema
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L7b
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.schema = r0
        L7b:
            X.17zR r1 = com.bytedance.android.live.base.model.user.ProfileTagContent__ProtoDecoder.meta_click_buried_point
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L8b
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.clickBuriedPoint = r0
        L8b:
            X.17zR r1 = com.bytedance.android.live.base.model.user.ProfileTagContent__ProtoDecoder.meta_click_buried_point_params
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lea
            java.lang.Object r0 = r3.get(r1)
            java.util.Map r0 = (java.util.Map) r0
        L99:
            r2.clickBuriedPointParams = r0
        L9b:
            X.17zR r1 = com.bytedance.android.live.base.model.user.ProfileTagContent__ProtoDecoder.meta_show_buried_point
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lab
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.showBuriedPoint = r0
        Lab:
            X.17zR r1 = com.bytedance.android.live.base.model.user.ProfileTagContent__ProtoDecoder.meta_show_buried_point_params
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Le0
            java.lang.Object r0 = r3.get(r1)
            java.util.Map r0 = (java.util.Map) r0
        Lb9:
            r2.showBuriedPointParams = r0
        Lbb:
            X.17zR r1 = com.bytedance.android.live.base.model.user.ProfileTagContent__ProtoDecoder.meta_click_hide_profile
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lcf
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.clickHideProfile = r0
        Lcf:
            X.17zR r1 = com.bytedance.android.live.base.model.user.ProfileTagContent__ProtoDecoder.meta_tag_name
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Ldf
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.tagName = r0
        Ldf:
            return r2
        Le0:
            java.util.Map<java.lang.String, java.lang.String> r0 = r2.showBuriedPointParams
            if (r0 != 0) goto Lbb
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            goto Lb9
        Lea:
            java.util.Map<java.lang.String, java.lang.String> r0 = r2.clickBuriedPointParams
            if (r0 != 0) goto L9b
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            goto L99
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C954250apY.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.live.base.model.user.ProfileTagContent");
    }
}
