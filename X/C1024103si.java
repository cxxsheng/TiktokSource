package X;

/* renamed from: X.03si, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1024103si {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0028, code lost:
    
        if (r1.equals("large_amount_open_task") == false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0031, code lost:
    
        if (r1.equals("expected_construction_first_circle_task_count") == false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x003a, code lost:
    
        if (r1.equals("expected_construction_task") == false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0043, code lost:
    
        if (r1.equals("expected_construction_first_circle_task_end_refresh") == false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x004c, code lost:
    
        if (r1.equals("crowd_incentive_sign_in") == false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0055, code lost:
    
        if (r1.equals("large_amount_open_task_normal") == false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x005e, code lost:
    
        if (r1.equals("crowd_incentive_lottery") == false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0067, code lost:
    
        if (r1.equals("expected_construction_first_circle_task_normal_coin") == false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0070, code lost:
    
        if (r1.equals("unlogin_count_down_task") == false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0079, code lost:
    
        if (r1.equals("expected_construction_first_circle_task_capsule") == false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0082, code lost:
    
        if (r1.equals("expected_construction_first_circle_task_normal_coin_end_refresh") == false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x008b, code lost:
    
        if (r1.equals("crowd_incentive_watch_withdraw_video") != false) goto L50;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf r4) {
        /*
            if (r4 == 0) goto L8e
            java.lang.String r1 = r4.getGuideType()
        L6:
            r3 = 0
            if (r1 == 0) goto L10
            int r0 = r1.hashCode()
            switch(r0) {
                case -2115083040: goto L7c;
                case -1706659348: goto L73;
                case -1627557373: goto L6a;
                case -1516582104: goto L61;
                case -1479274141: goto L58;
                case -1221466513: goto L4f;
                case 254318849: goto L46;
                case 586801078: goto L3d;
                case 794010780: goto L85;
                case 835365484: goto L34;
                case 1232163982: goto L2b;
                case 1572210615: goto L22;
                default: goto L10;
            }
        L10:
            r2 = 1
            if (r4 == 0) goto La0
            java.lang.Integer r0 = r4.getAnimationType()
            if (r0 == 0) goto L91
            int r1 = r0.intValue()
            r0 = 20
            if (r1 != r0) goto L91
            return r3
        L22:
            java.lang.String r0 = "large_amount_open_task"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L8d
            goto L10
        L2b:
            java.lang.String r0 = "expected_construction_first_circle_task_count"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L8d
            goto L10
        L34:
            java.lang.String r0 = "expected_construction_task"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L8d
            goto L10
        L3d:
            java.lang.String r0 = "expected_construction_first_circle_task_end_refresh"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L8d
            goto L10
        L46:
            java.lang.String r0 = "crowd_incentive_sign_in"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L8d
            goto L10
        L4f:
            java.lang.String r0 = "large_amount_open_task_normal"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L8d
            goto L10
        L58:
            java.lang.String r0 = "crowd_incentive_lottery"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L8d
            goto L10
        L61:
            java.lang.String r0 = "expected_construction_first_circle_task_normal_coin"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L8d
            goto L10
        L6a:
            java.lang.String r0 = "unlogin_count_down_task"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L8d
            goto L10
        L73:
            java.lang.String r0 = "expected_construction_first_circle_task_capsule"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L8d
            goto L10
        L7c:
            java.lang.String r0 = "expected_construction_first_circle_task_normal_coin_end_refresh"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L8d
            goto L10
        L85:
            java.lang.String r0 = "crowd_incentive_watch_withdraw_video"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L10
        L8d:
            return r3
        L8e:
            r1 = 0
            goto L6
        L91:
            java.lang.Integer r0 = r4.getAnimationType()
            if (r0 == 0) goto La0
            int r1 = r0.intValue()
            r0 = 21
            if (r1 != r0) goto La0
            return r3
        La0:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1024103si.LIZ(com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf):boolean");
    }
}
