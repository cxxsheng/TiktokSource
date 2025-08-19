package X;

/* renamed from: X.0DUn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C344180DUn {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:49:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x000e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model.CommonCard r13, com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.DoubleFeedViewModel r14, boolean r15, com.ss.android.ugc.aweme.commerce.model.SimplePromotion r16) {
        /*
            r1 = 0
            if (r14 != 0) goto L4
            return r1
        L4:
            if (r15 == 0) goto L91
            if (r16 == 0) goto Lef
            java.lang.String r0 = r16.getProductDetailSchema()
        Lc:
            if (r0 == 0) goto Lef
            android.net.Uri r9 = android.net.Uri.parse(r0)
            java.lang.String r7 = "meta_params"
            java.lang.String r0 = r9.getQueryParameter(r7)
            org.json.JSONObject r8 = X.C1027390cjW.LJ(r0)
            if (r8 != 0) goto L23
            org.json.JSONObject r8 = new org.json.JSONObject
            r8.<init>()
        L23:
            java.lang.String r2 = "entrance_info"
            java.lang.String r0 = r8.optString(r2)
            org.json.JSONObject r0 = X.C1027390cjW.LJ(r0)
            if (r0 != 0) goto L34
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
        L34:
            LIZ(r0, r14, r15, r13)
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r0)
            r8.put(r2, r0)
            java.lang.String r6 = "v3_events_additions"
            java.lang.String r0 = r9.getQueryParameter(r6)
            org.json.JSONObject r5 = X.C1027390cjW.LJ(r0)
            if (r5 != 0) goto L4f
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
        L4f:
            LIZ(r5, r14, r15, r13)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r9)
            java.util.Set r2 = X.C028B.LJ(r9)
            android.net.Uri$Builder r0 = r9.buildUpon()
            android.net.Uri$Builder r4 = r0.clearQuery()
            java.lang.String r3 = "fullscreen"
            if (r2 == 0) goto L9f
            java.util.Iterator r12 = r2.iterator()
        L69:
            boolean r0 = r12.hasNext()
            if (r0 == 0) goto L9f
            java.lang.Object r2 = r12.next()
            java.lang.String r2 = (java.lang.String) r2
            r11 = 0
            r10 = 2
            boolean r0 = kotlin.text.StringsKt.equals$default(r2, r7, r11, r10, r1)
            if (r0 != 0) goto L69
            boolean r0 = kotlin.text.StringsKt.equals$default(r2, r6, r11, r10, r1)
            if (r0 != 0) goto L69
            boolean r0 = kotlin.text.StringsKt.equals$default(r2, r3, r11, r10, r1)
            if (r0 != 0) goto L69
            java.lang.String r0 = r9.getQueryParameter(r2)
            r4.appendQueryParameter(r2, r0)
            goto L69
        L91:
            if (r13 == 0) goto Lef
            com.bytedance.android.ec.model.inflowfeed.Promotion r0 = r13.getProductCardInfo()
            if (r0 == 0) goto Lef
            java.lang.String r0 = r0.getLink()
            goto Lc
        L9f:
            if (r15 == 0) goto Le4
            if (r13 == 0) goto Led
            com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model.AwemeWrapper r0 = r13.getVideoCardInfo()
            if (r0 == 0) goto Led
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto Led
            java.lang.String r2 = r0.getAuthorUid()
        Lb3:
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r8)
            r4.appendQueryParameter(r7, r0)
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r5)
            r4.appendQueryParameter(r6, r0)
            com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model.VideoDoubleFeedParam r0 = r14.d
            if (r0 == 0) goto Lc9
            java.lang.String r1 = r0.getAwemeId()
        Lc9:
            java.lang.String r0 = "item_id"
            android.net.Uri$Builder r1 = r4.appendQueryParameter(r0, r1)
            java.lang.String r0 = "kol_id"
            android.net.Uri$Builder r1 = r1.appendQueryParameter(r0, r2)
            java.lang.String r0 = "1"
            android.net.Uri$Builder r0 = r1.appendQueryParameter(r3, r0)
            android.net.Uri r0 = r0.build()
            java.lang.String r0 = r0.toString()
            return r0
        Le4:
            com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model.VideoDoubleFeedParam r0 = r14.d
            if (r0 == 0) goto Led
            java.lang.String r2 = r0.getAwemeId()
            goto Lb3
        Led:
            r2 = r1
            goto Lb3
        Lef:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C344180DUn.LIZIZ(com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model.CommonCard, com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.DoubleFeedViewModel, boolean, com.ss.android.ugc.aweme.commerce.model.SimplePromotion):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x00d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(org.json.JSONObject r6, com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.DoubleFeedViewModel r7, boolean r8, com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model.CommonCard r9) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C344180DUn.LIZ(org.json.JSONObject, com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.DoubleFeedViewModel, boolean, com.ss.android.ugc.aweme.commerce.sdk.videoexpandcontent.videodoublefeeddetail.model.CommonCard):void");
    }
}
