package X;

/* renamed from: X.09xR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2582209xR {
    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C2582309xS LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            X.09xS r2 = new X.09xS
            r2.<init>()
            X.09xR r0 = com.bytedance.android.livesdk.interactivity.comment.share.model.ItemShareListResponseData_ItemInfo__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.interactivity.comment.share.model.ItemShareListResponseData_ItemInfo__ProtoDecoder.meta_text
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L1f
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.LIZLLL = r0
        L1f:
            X.17zR r1 = com.bytedance.android.livesdk.interactivity.comment.share.model.ItemShareListResponseData_ItemInfo__ProtoDecoder.meta_default_schema
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L2f
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.LJFF = r0
        L2f:
            X.17zR r1 = com.bytedance.android.livesdk.interactivity.comment.share.model.ItemShareListResponseData_ItemInfo__ProtoDecoder.meta_tracking_params
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lc8
            java.lang.Object r0 = r3.get(r1)
            java.util.Map r0 = (java.util.Map) r0
        L3d:
            r2.LJIIIIZZ = r0
        L3f:
            X.17zR r1 = com.bytedance.android.livesdk.interactivity.comment.share.model.ItemShareListResponseData_ItemInfo__ProtoDecoder.meta_item_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L4f
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.LIZ = r0
        L4f:
            X.17zR r1 = com.bytedance.android.livesdk.interactivity.comment.share.model.ItemShareListResponseData_ItemInfo__ProtoDecoder.meta_icon
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L5f
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.api.IImageModel r0 = (com.bytedance.android.live.api.IImageModel) r0
            r2.LIZIZ = r0
        L5f:
            X.17zR r1 = com.bytedance.android.livesdk.interactivity.comment.share.model.ItemShareListResponseData_ItemInfo__ProtoDecoder.meta_is_default
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L73
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.LJII = r0
        L73:
            X.17zR r1 = com.bytedance.android.livesdk.interactivity.comment.share.model.ItemShareListResponseData_ItemInfo__ProtoDecoder.meta_title
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L83
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.LIZJ = r0
        L83:
            X.17zR r1 = com.bytedance.android.livesdk.interactivity.comment.share.model.ItemShareListResponseData_ItemInfo__ProtoDecoder.meta_close_panel_after_schema_jump
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L97
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.LJI = r0
        L97:
            X.17zR r1 = com.bytedance.android.livesdk.interactivity.comment.share.model.ItemShareListResponseData_ItemInfo__ProtoDecoder.meta_extra
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto La7
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.LJIIIZ = r0
        La7:
            X.17zR r1 = com.bytedance.android.livesdk.interactivity.comment.share.model.ItemShareListResponseData_ItemInfo__ProtoDecoder.meta_button_tracking_event_name
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lb7
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.LJIIJ = r0
        Lb7:
            X.17zR r1 = com.bytedance.android.livesdk.interactivity.comment.share.model.ItemShareListResponseData_ItemInfo__ProtoDecoder.meta_button_text
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lc7
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.LJ = r0
        Lc7:
            return r2
        Lc8:
            java.util.Map<java.lang.String, java.lang.String> r0 = r2.LJIIIIZZ
            if (r0 != 0) goto L3f
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2582209xR.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):X.09xS");
    }
}
