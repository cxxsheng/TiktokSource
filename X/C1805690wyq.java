package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.minigame.merge.miniapp.ad.manager.VideoInspireManager;

/* renamed from: X.0wyq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1805690wyq implements InterfaceC1793610wfM {
    public final /* synthetic */ String LIZ;
    public final /* synthetic */ BdpAppContext LIZIZ;
    public final /* synthetic */ VideoInspireManager LIZJ;

    public C1805690wyq(BdpAppContext bdpAppContext, VideoInspireManager videoInspireManager, String str) {
        this.LIZ = str;
        this.LIZIZ = bdpAppContext;
        this.LIZJ = videoInspireManager;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x00df, code lost:
    
        if (r5 == null) goto L23;
     */
    @Override // X.InterfaceC1793610wfM
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onResult(java.lang.String r8) throws org.json.JSONException {
        /*
            r7 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r8)
            r6 = 0
            if (r0 == 0) goto L21
            java.lang.String r3 = r7.LIZ
            r2 = 2
            java.lang.String r1 = "preEditedShareVideo.mp4"
            r0 = 0
            boolean r0 = kotlin.text.StringsKt.endsWith$default(r3, r1, r0, r2, r6)
            if (r0 == 0) goto Lee
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r7.LIZIZ
            java.lang.Class<com.minigame.merge.miniapp.GameRecordVideoService> r0 = com.minigame.merge.miniapp.GameRecordVideoService.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
            com.minigame.merge.miniapp.GameRecordVideoService r0 = (com.minigame.merge.miniapp.GameRecordVideoService) r0
            java.lang.String r8 = r0.getVideoFilePath()
        L21:
            org.json.JSONObject r4 = new org.json.JSONObject
            r4.<init>()
            org.json.JSONObject r2 = new org.json.JSONObject
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "{\"cutTemplateId\":\"\",\"withVideoId\":true,\"videoPath\":\""
            r1.append(r0)
            com.minigame.merge.miniapp.ad.manager.VideoInspireManager r0 = r7.LIZJ
            java.lang.String r0 = r0.LIZLLL
            r1.append(r0)
            java.lang.String r0 = "\",\"videoTopics\":[\"\",\"\"],\"hashtag_list\":[\"\",\"\"],\"videoTag\":\"\",\"defaultBgm\":\"\",\"alias_id\":\"\",\"videoType\":1}"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            java.lang.String r0 = "title"
            java.lang.String r3 = ""
            r4.put(r0, r3)
            java.lang.String r1 = "channel"
            java.lang.String r0 = "video"
            r4.put(r1, r0)
            java.lang.String r0 = "extra"
            r4.put(r0, r2)
            java.lang.String r0 = "cutTemplateId"
            r4.put(r0, r3)
            org.json.JSONObject r2 = new org.json.JSONObject
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "{\"alias_id\":\"\",\"cutTemplateId\":\"\",\"videoPath\":\""
            r1.append(r0)
            com.minigame.merge.miniapp.ad.manager.VideoInspireManager r0 = r7.LIZJ
            java.lang.String r0 = r0.LIZLLL
            r1.append(r0)
            java.lang.String r0 = "\",\"videoTopics\":[\"\"],\"hashtag_list\":[\"\"],\"withVideoId\":true,\"videoType\":1}"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r7.LIZIZ
            com.minigame.merge.option.share.ShareInfoModel r5 = com.minigame.merge.option.share.ShareInfoModel.parse(r0, r4)
            if (r5 == 0) goto L8f
            X.0wz5 r1 = new X.0wz5
            com.bytedance.bdp.appbase.context.BdpAppContext r0 = r7.LIZIZ
            r1.<init>(r0, r2)
            r5.shareExtra = r1
        L8f:
            java.lang.String r0 = r7.LIZ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r8)
            if (r0 != 0) goto Ldf
            if (r5 == 0) goto Le1
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r7.LIZIZ
            java.lang.Class<com.bytedance.bdp.appbase.service.protocol.path.PathService> r0 = com.bytedance.bdp.appbase.service.protocol.path.PathService.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
            com.bytedance.bdp.appbase.service.protocol.path.PathService r0 = (com.bytedance.bdp.appbase.service.protocol.path.PathService) r0
            X.0wz5 r2 = r5.getExtra()
            if (r8 != 0) goto Laa
            r8 = r3
        Laa:
            java.lang.String r1 = r0.toSchemePath(r8)
            java.lang.String r0 = "videoPath"
            r2.updateData(r0, r1)
        Lb4:
            com.minigame.merge.miniapp.ad.manager.VideoInspireManager r4 = r7.LIZJ
            com.bytedance.bdp.appbase.context.BdpAppContext r3 = r7.LIZIZ
            r4.getClass()
            android.app.Activity r0 = r3.getCurrentActivity()
            if (r0 == 0) goto Lca
            X.0wyx r6 = new X.0wyx
            android.app.Activity r0 = r3.getCurrentActivity()
            r6.<init>(r0)
        Lca:
            X.0wzC r2 = new X.0wzC
            com.minigame.merge.miniapp.ad.manager.VideoInspireManager$shareDirectly$1 r1 = new com.minigame.merge.miniapp.ad.manager.VideoInspireManager$shareDirectly$1
            r1.<init>()
            X.0wyr r0 = new X.0wyr
            r0.<init>()
            r2.<init>(r1, r4, r6, r0)
            java.lang.String r0 = "incentive"
            r2.LIZIZ(r3, r5, r0)
            return
        Ldf:
            if (r5 != 0) goto Lb4
        Le1:
            com.minigame.merge.miniapp.ad.manager.VideoInspireManager r1 = r7.LIZJ
            r0 = 2131843772(0x7f115abc, float:1.9320918E38)
            java.lang.String r0 = X.C496360JRv.LJIIJJI(r0)
            r1.onCancel(r0)
            return
        Lee:
            java.lang.String r8 = r7.LIZ
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1805690wyq.onResult(java.lang.String):void");
    }
}
