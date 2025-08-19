package X;

/* renamed from: X.0aq2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C954550aq2 {
    /* JADX WARN: Removed duplicated region for block: B:17:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.live.base.model.user.ExtraInfo LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.live.base.model.user.ExtraInfo r2 = new com.bytedance.android.live.base.model.user.ExtraInfo
            r2.<init>()
            X.0aq2 r0 = com.bytedance.android.live.base.model.user.ExtraInfo__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.live.base.model.user.ExtraInfo__ProtoDecoder.meta_enable_tap
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L23
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.canClick = r0
        L23:
            X.17zR r1 = com.bytedance.android.live.base.model.user.ExtraInfo__ProtoDecoder.meta_scheme
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L33
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.scheme = r0
        L33:
            X.17zR r1 = com.bytedance.android.live.base.model.user.ExtraInfo__ProtoDecoder.meta_show_event
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L43
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.showEvent = r0
        L43:
            X.17zR r1 = com.bytedance.android.live.base.model.user.ExtraInfo__ProtoDecoder.meta_show_event_params
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Ld6
            java.lang.Object r0 = r3.get(r1)
            java.util.Map r0 = (java.util.Map) r0
        L51:
            r2.showEventParams = r0
        L53:
            X.17zR r1 = com.bytedance.android.live.base.model.user.ExtraInfo__ProtoDecoder.meta_click_event
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L63
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.clickEvent = r0
        L63:
            X.17zR r1 = com.bytedance.android.live.base.model.user.ExtraInfo__ProtoDecoder.meta_click_event_params
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lcc
            java.lang.Object r0 = r3.get(r1)
            java.util.Map r0 = (java.util.Map) r0
        L71:
            r2.clickEventParams = r0
        L73:
            X.17zR r1 = com.bytedance.android.live.base.model.user.ExtraInfo__ProtoDecoder.meta_global_show_event_params
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lc2
            java.lang.Object r0 = r3.get(r1)
            java.util.Map r0 = (java.util.Map) r0
        L81:
            r2.globalShowEventParams = r0
        L83:
            X.17zR r1 = com.bytedance.android.live.base.model.user.ExtraInfo__ProtoDecoder.meta_global_click_event_params
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lb8
            java.lang.Object r0 = r3.get(r1)
            java.util.Map r0 = (java.util.Map) r0
        L91:
            r2.globalClickEventParams = r0
        L93:
            X.17zR r1 = com.bytedance.android.live.base.model.user.ExtraInfo__ProtoDecoder.meta_extra_message
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto La3
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.extraMessage = r0
        La3:
            X.17zR r1 = com.bytedance.android.live.base.model.user.ExtraInfo__ProtoDecoder.meta_disappear_after_tap
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lb7
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.dismissAfterClick = r0
        Lb7:
            return r2
        Lb8:
            java.util.Map<java.lang.String, java.lang.String> r0 = r2.globalClickEventParams
            if (r0 != 0) goto L93
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            goto L91
        Lc2:
            java.util.Map<java.lang.String, java.lang.String> r0 = r2.globalShowEventParams
            if (r0 != 0) goto L83
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            goto L81
        Lcc:
            java.util.Map<java.lang.String, java.lang.String> r0 = r2.clickEventParams
            if (r0 != 0) goto L73
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            goto L71
        Ld6:
            java.util.Map<java.lang.String, java.lang.String> r0 = r2.showEventParams
            if (r0 != 0) goto L53
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            goto L51
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C954550aq2.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.live.base.model.user.ExtraInfo");
    }
}
