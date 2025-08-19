package X;

/* renamed from: X.0aqC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C954650aqC {
    /* JADX WARN: Removed duplicated region for block: B:23:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.live.base.model.user.ProfileGiftExhibitionBanner LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.live.base.model.user.ProfileGiftExhibitionBanner r2 = new com.bytedance.android.live.base.model.user.ProfileGiftExhibitionBanner
            r2.<init>()
            X.0aqC r0 = com.bytedance.android.live.base.model.user.ProfileGiftExhibitionBanner__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.live.base.model.user.ProfileGiftExhibitionBanner__ProtoDecoder.meta_text
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L1f
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.text = r0
        L1f:
            X.17zR r1 = com.bytedance.android.live.base.model.user.ProfileGiftExhibitionBanner__ProtoDecoder.meta_lighted_count
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L33
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.lightedCount = r0
        L33:
            X.17zR r1 = com.bytedance.android.live.base.model.user.ProfileGiftExhibitionBanner__ProtoDecoder.meta_total_count
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L47
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.totalCount = r0
        L47:
            X.17zR r1 = com.bytedance.android.live.base.model.user.ProfileGiftExhibitionBanner__ProtoDecoder.meta_jump_schema
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L57
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.jumpSchema = r0
        L57:
            X.17zR r1 = com.bytedance.android.live.base.model.user.ProfileGiftExhibitionBanner__ProtoDecoder.meta_achieved_icon
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L67
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.api.IImageModel r0 = (com.bytedance.android.live.api.IImageModel) r0
            r2.achievedIcon = r0
        L67:
            X.17zR r1 = com.bytedance.android.live.base.model.user.ProfileGiftExhibitionBanner__ProtoDecoder.meta_achieved_gifts
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lcc
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L75:
            r2.achievedGifts = r0
        L77:
            X.17zR r1 = com.bytedance.android.live.base.model.user.ProfileGiftExhibitionBanner__ProtoDecoder.meta_light_sweep_animation
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L87
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.api.IImageModel r0 = (com.bytedance.android.live.api.IImageModel) r0
            r2.lightSweepAnimation = r0
        L87:
            X.17zR r1 = com.bytedance.android.live.base.model.user.ProfileGiftExhibitionBanner__ProtoDecoder.meta_ui_config
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L97
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.base.model.user.ProfileGiftExhibitionBannerUIConfig r0 = (com.bytedance.android.live.base.model.user.ProfileGiftExhibitionBannerUIConfig) r0
            r2.uiConfig = r0
        L97:
            X.17zR r1 = com.bytedance.android.live.base.model.user.ProfileGiftExhibitionBanner__ProtoDecoder.meta_grade_level
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lab
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.gradeLevel = r0
        Lab:
            X.17zR r1 = com.bytedance.android.live.base.model.user.ProfileGiftExhibitionBanner__ProtoDecoder.meta_level_up_animation
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lbb
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.api.IImageModel r0 = (com.bytedance.android.live.api.IImageModel) r0
            r2.levelUpAnimation = r0
        Lbb:
            X.17zR r1 = com.bytedance.android.live.base.model.user.ProfileGiftExhibitionBanner__ProtoDecoder.meta_universe_info
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lcb
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.base.model.user.ProfileGiftExhibitionBannerUniverseInfo r0 = (com.bytedance.android.live.base.model.user.ProfileGiftExhibitionBannerUniverseInfo) r0
            r2.universeInfo = r0
        Lcb:
            return r2
        Lcc:
            java.util.List<com.bytedance.android.live.api.IImageModel> r0 = r2.achievedGifts
            if (r0 != 0) goto L77
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L75
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C954650aqC.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.live.base.model.user.ProfileGiftExhibitionBanner");
    }
}
