package X;

/* renamed from: X.0aaw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C945190aaw {
    /* JADX WARN: Removed duplicated region for block: B:10:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZ(android.widget.TextView r8, com.bytedance.android.live.core.widget.HSImageView r9, android.view.View r10, android.view.View r11, android.view.View r12, android.view.View r13, final kotlin.jvm.functions.Function2<? super com.bytedance.android.live.openplatform.impl.miniappanchor.choose.model.MiniAppEntranceCell, ? super java.lang.Integer, kotlin.Unit> r14, final com.bytedance.android.live.openplatform.impl.miniappanchor.choose.model.MiniAppEntranceCell r15, final int r16) {
        /*
            java.lang.String r5 = r15.a
            r2 = 0
            java.lang.String r3 = ""
            if (r5 == 0) goto L31
            long r0 = r15.d
            r6 = 2
            int r4 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r4 != 0) goto L32
            int r1 = r5.length()
            r0 = 4
            if (r1 <= r0) goto L32
            java.lang.StringBuilder r4 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r1 = r5.substring(r2, r0)
            java.lang.String r0 = "substring(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r4.append(r1)
            java.lang.String r0 = "..."
            r4.append(r0)
            java.lang.String r5 = com.bytedance.memoryx.StringBuilderCache.release(r4)
            if (r5 != 0) goto L32
        L31:
            r5 = r3
        L32:
            r8.setText(r5)
            com.facebook.drawee.interfaces.DraweeHierarchy r1 = r9.getHierarchy()
            com.facebook.drawee.generic.GenericDraweeHierarchy r1 = (com.facebook.drawee.generic.GenericDraweeHierarchy) r1
            r0 = 2131259165(0x7f086f1d, float:1.8135194E38)
            r9.setActualImageResource(r0)
            r1.setPlaceholderImage(r0)
            r1.setFailureImage(r0)
            r9.setHierarchy(r1)
            com.bytedance.android.live.base.model.ImageModel r0 = r15.c
            if (r0 == 0) goto L5c
            java.util.List r0 = r0.getUrls()
            if (r0 == 0) goto L5c
            java.lang.Object r4 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            java.lang.String r4 = (java.lang.String) r4
            if (r4 != 0) goto L5d
        L5c:
            r4 = r3
        L5d:
            int r1 = r4.length()
            r0 = 1
            if (r1 <= 0) goto L7b
            com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder r1 = com.facebook.drawee.backends.pipeline.Fresco.newDraweeControllerBuilder()
            r1.setAutoPlayAnimations(r0)
            com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder r1 = (com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder) r1
            android.net.Uri r0 = android.net.Uri.parse(r4)
            r1.setUri(r0)
            com.facebook.drawee.controller.AbstractDraweeController r0 = r1.build()
            r9.setController(r0)
        L7b:
            kotlin.Lazy r0 = r15.i
            java.lang.Object r1 = r0.getValue()
            org.json.JSONObject r1 = (org.json.JSONObject) r1
            java.lang.String r0 = "app_privilege"
            java.lang.String r1 = r1.optString(r0, r3)
            com.bytedance.android.live.openplatform.impl.miniappanchor.choose.model.AppPrivilege r0 = com.bytedance.android.live.openplatform.impl.miniappanchor.choose.model.AppPrivilege.BIND_SELF_MOUNT
            java.lang.String r0 = r0.getValue()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r0 = 8
            if (r1 == 0) goto Lb8
            r12.setVisibility(r2)
            r11.setVisibility(r0)
            r10.setVisibility(r0)
        La0:
            X.0aax r3 = new X.0aax
            r3.<init>(r13)
            r1 = 500(0x1f4, double:2.47E-321)
            java.util.concurrent.TimeUnit r0 = java.util.concurrent.TimeUnit.MILLISECONDS
            io.reactivex.Observable r1 = r3.throttleFirst(r1, r0)
            X.0AHS r0 = new X.0AHS
            r2 = r16
            r0.<init>()
            r1.subscribe(r0)
            return
        Lb8:
            r12.setVisibility(r0)
            r11.setVisibility(r0)
            r10.setVisibility(r0)
            goto La0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C945190aaw.LIZ(android.widget.TextView, com.bytedance.android.live.core.widget.HSImageView, android.view.View, android.view.View, android.view.View, android.view.View, kotlin.jvm.functions.Function2, com.bytedance.android.live.openplatform.impl.miniappanchor.choose.model.MiniAppEntranceCell, int):void");
    }
}
