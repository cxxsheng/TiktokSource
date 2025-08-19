package X;

/* renamed from: X.0YX3, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YX3 {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(android.content.Context r4, com.ss.android.ugc.aweme.feed.model.Aweme r5, boolean r6) {
        /*
            java.lang.String r1 = ""
            if (r4 != 0) goto L5
            return r1
        L5:
            if (r5 != 0) goto L8
            return r1
        L8:
            boolean r0 = r5.isAd()
            if (r0 != 0) goto Lf
            return r1
        Lf:
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r3 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r5)
            if (r3 == 0) goto L31
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r5)
            java.lang.String r2 = r0.getType()
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L31
            java.lang.String r3 = r3.getButtonText()
            r2.getClass()
            int r0 = r2.hashCode()
            switch(r0) {
                case -1354573786: goto L7b;
                case -958252434: goto L72;
                case 96801: goto L50;
                case 117588: goto L46;
                case 3083120: goto L69;
                case 3148996: goto L3c;
                case 957829685: goto L32;
                case 1893962841: goto L60;
                default: goto L31;
            }
        L31:
            return r1
        L32:
            java.lang.String r0 = "counsel"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L31
            r0 = 6
            goto L59
        L3c:
            java.lang.String r0 = "form"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L31
            r0 = 5
            goto L59
        L46:
            java.lang.String r0 = "web"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L31
            r0 = 3
            goto L59
        L50:
            java.lang.String r0 = "app"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L31
            r0 = 2
        L59:
            r2 = 2131821217(0x7f1102a1, float:1.927517E38)
            switch(r0) {
                case 0: goto Le0;
                case 1: goto Lee;
                case 2: goto Ld5;
                case 3: goto Lca;
                case 4: goto Lbc;
                case 5: goto L9d;
                case 6: goto L92;
                case 7: goto L84;
                default: goto L5f;
            }
        L5f:
            return r1
        L60:
            java.lang.String r0 = "redpacket"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L84
            return r1
        L69:
            java.lang.String r0 = "dial"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto Lbc
            return r1
        L72:
            java.lang.String r0 = "live_appoint"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto Lee
            return r1
        L7b:
            java.lang.String r0 = "coupon"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto Le0
            return r1
        L84:
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 == 0) goto Lee
            r0 = 2131821207(0x7f110297, float:1.927515E38)
            java.lang.String r1 = r4.getString(r0)
            return r1
        L92:
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 == 0) goto Lee
            java.lang.String r1 = r4.getString(r2)
            return r1
        L9d:
            if (r6 == 0) goto Lae
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r5)
            com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel r0 = com.ss.android.ugc.aweme.feed.model.components.AwemeRawAdLynxComponentsKt.LIZ(r0)
            if (r0 != 0) goto Lae
            java.lang.String r1 = r4.getString(r2)
            return r1
        Lae:
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 == 0) goto Lee
            r0 = 2131821174(0x7f110276, float:1.9275084E38)
            java.lang.String r1 = r4.getString(r0)
            return r1
        Lbc:
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 == 0) goto Lee
            r0 = 2131821202(0x7f110292, float:1.927514E38)
            java.lang.String r1 = r4.getString(r0)
            return r1
        Lca:
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 == 0) goto Lee
            java.lang.String r1 = r4.getString(r2)
            return r1
        Ld5:
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 == 0) goto Lee
            java.lang.String r1 = r4.getString(r2)
            return r1
        Le0:
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 == 0) goto Lee
            r0 = 2131821158(0x7f110266, float:1.9275051E38)
            java.lang.String r1 = r4.getString(r0)
            return r1
        Lee:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0YX3.LIZ(android.content.Context, com.ss.android.ugc.aweme.feed.model.Aweme, boolean):java.lang.String");
    }
}
