package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* renamed from: X.0wyu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class RunnableC1805730wyu implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ JSONObject a;
    public final /* synthetic */ BdpAppContext b;
    public final /* synthetic */ InterfaceC1805750wyw c;

    public RunnableC1805730wyu(BdpAppContext bdpAppContext, InterfaceC1805750wyw interfaceC1805750wyw, JSONObject jSONObject) {
        this.a = jSONObject;
        this.b = bdpAppContext;
        this.c = interfaceC1805750wyw;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0037  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() throws org.json.JSONException {
        /*
            r18 = this;
            r6 = r18
            org.json.JSONObject r2 = r6.a
            java.lang.String r0 = "channel"
            java.lang.String r1 = r2.optString(r0)
            java.lang.String r0 = "video"
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            r8 = 1
            r7 = 0
            java.lang.String r4 = "extra"
            if (r0 == 0) goto L5b
            org.json.JSONObject r5 = r2.optJSONObject(r4)
            if (r5 == 0) goto L5b
            java.lang.String r2 = "defaultBgm"
            r5.optString(r2)
            boolean r0 = r5.isNull(r2)
            if (r0 != 0) goto L37
            java.lang.String r1 = r5.optString(r2)
            java.lang.String r0 = "extra.optString(\"defaultBgm\")"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            int r0 = r1.length()
            if (r0 != 0) goto L3a
        L37:
            r5.remove(r2)
        L3a:
            java.lang.String r3 = "videoPath"
            java.lang.String r2 = r5.optString(r3)
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L5b
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "ttfile://sc"
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r5.put(r3, r0)
        L5b:
            java.lang.Object[] r2 = new java.lang.Object[r8]
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "share, "
            r1.append(r0)
            org.json.JSONObject r0 = r6.a
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2[r7] = r0
            java.lang.String r0 = "UcShare"
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r0, r2)
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r6.b
            org.json.JSONObject r0 = r6.a
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)
            com.minigame.merge.option.share.ShareInfoModel r3 = com.minigame.merge.option.share.ShareInfoModel.parse(r1, r0)
            if (r3 == 0) goto Lc5
            com.bytedance.bdp.appbase.context.BdpAppContext r5 = r6.b
            org.json.JSONObject r0 = r6.a
            X.0wyw r2 = r6.c
            java.lang.Class<com.bytedance.minigame.merge.appbase.service.protocol.share.ShareService> r1 = com.bytedance.minigame.merge.appbase.service.protocol.share.ShareService.class
            com.bytedance.bdp.appbase.context.service.ContextService r1 = r5.getService(r1)
            com.bytedance.minigame.merge.appbase.service.protocol.share.ShareService r1 = (com.bytedance.minigame.merge.appbase.service.protocol.share.ShareService) r1
            com.bytedance.minigame.merge.appbase.service.protocol.share.entity.ShareAppMessageEntity r6 = new com.bytedance.minigame.merge.appbase.service.protocol.share.entity.ShareAppMessageEntity
            java.lang.String r7 = r3.innerChannel
            java.lang.String r8 = r3.title
            java.lang.String r9 = r3.desc
            java.lang.String r10 = r3.imageUrl
            java.lang.String r11 = r3.templateId
            java.lang.String r12 = r3.query
            java.lang.String r13 = r3.path
            java.lang.String r14 = r3.entryPath
            java.lang.String r15 = r3.linkTitle
            java.lang.String r5 = "withShareTicket"
            boolean r16 = r0.optBoolean(r5)
            org.json.JSONObject r17 = r0.optJSONObject(r4)
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17)
            java.lang.String r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)
            java.lang.String r0 = "shareJson.toString()"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            X.0wyv r0 = new X.0wyv
            r0.<init>()
            r1.shareAppMessage(r6, r4, r0)
        Lc5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1805730wyu.run():void");
    }
}
