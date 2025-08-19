package X;

/* renamed from: X.0cmP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1029180cmP {
    public static final C1029180cmP LIZ = new C1029180cmP();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* JADX WARN: Removed duplicated region for block: B:4:0x000c A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(java.lang.String r2) {
        /*
            java.lang.String r0 = "enterMethod"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            int r0 = r2.hashCode()
            switch(r0) {
                case -2032820721: goto Lc4;
                case -1743475325: goto Lb9;
                case -1576467622: goto Lae;
                case -1489749402: goto La3;
                case -1405530461: goto L98;
                case -1195363553: goto L8d;
                case -1042897765: goto L82;
                case -1008311216: goto L77;
                case -985715424: goto L6c;
                case -762577321: goto L61;
                case -690537951: goto L58;
                case 153863135: goto L4d;
                case 349301470: goto L44;
                case 433931546: goto L39;
                case 1243267108: goto L2e;
                case 1705178010: goto L23;
                case 2089057309: goto L18;
                case 2143185499: goto Lf;
                default: goto Lc;
            }
        Lc:
            java.lang.String r1 = "open_url"
        Le:
            return r1
        Lf:
            java.lang.String r1 = "ec_recommend"
            boolean r0 = r2.equals(r1)
            if (r0 != 0) goto Le
            goto Lc
        L18:
            java.lang.String r0 = "click_search_result"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Lc
            java.lang.String r1 = "search_result"
            return r1
        L23:
            java.lang.String r0 = "click_transform_card"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Lc
            java.lang.String r1 = "transform_card"
            return r1
        L2e:
            java.lang.String r0 = "click_related_product"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Lc
            java.lang.String r1 = "full_screen_card"
            return r1
        L39:
            java.lang.String r0 = "click_store_product"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Lc
            java.lang.String r1 = "store_page"
            return r1
        L44:
            java.lang.String r1 = "ec_result"
            boolean r0 = r2.equals(r1)
            if (r0 != 0) goto Le
            goto Lc
        L4d:
            java.lang.String r0 = "click_video_tag"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Lc
            java.lang.String r1 = "video_cart_tag"
            return r1
        L58:
            java.lang.String r1 = "flagshop_im"
            boolean r0 = r2.equals(r1)
            if (r0 != 0) goto Le
            goto Lc
        L61:
            java.lang.String r0 = "click_live_commerce"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Lc
            java.lang.String r1 = "live_slide_card"
            return r1
        L6c:
            java.lang.String r0 = "click_shopping_cart"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Lc
            java.lang.String r1 = "shopping_cart"
            return r1
        L77:
            java.lang.String r0 = "click_message"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Lc
            java.lang.String r1 = "com.bytedance.android.ec.adapter.api.message"
            return r1
        L82:
            java.lang.String r0 = "click_track_card"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Lc
            java.lang.String r1 = "track_card"
            return r1
        L8d:
            java.lang.String r0 = "click_classification_result"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Lc
            java.lang.String r1 = "classification_result"
            return r1
        L98:
            java.lang.String r0 = "click_tuwen_tag"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Lc
            java.lang.String r1 = "tuwen_cart_tag"
            return r1
        La3:
            java.lang.String r0 = "click_guess_you_like_product"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Lc
            java.lang.String r1 = "guess_you_like"
            return r1
        Lae:
            java.lang.String r0 = "click_collection_card"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Lc
            java.lang.String r1 = "collection_card"
            return r1
        Lb9:
            java.lang.String r0 = "click_comment_tag"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Lc
            java.lang.String r1 = "comment_cart_tag"
            return r1
        Lc4:
            java.lang.String r0 = "click_pop_up_card"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Lc
            java.lang.String r1 = "pop_up_card"
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1029180cmP.LIZ(java.lang.String):java.lang.String");
    }
}
