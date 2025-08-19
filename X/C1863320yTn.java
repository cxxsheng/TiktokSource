package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yTn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1863320yTn {
    public static String LIZIZ(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        switch (enterFrom.hashCode()) {
            case -1802285489:
                if (!enterFrom.equals("from_global_plane_familiar")) {
                    return "";
                }
                return "homepage_familiar";
            case -1122984203:
                if (!enterFrom.equals("from_top_window_familiar")) {
                    return "";
                }
                return "homepage_familiar";
            case 240838694:
                if (!enterFrom.equals("from_left_swipe_feed")) {
                    return "";
                }
                return "homepage_hot";
            case 1218823784:
                if (!enterFrom.equals("from_global_plane_feed")) {
                    return "";
                }
                return "homepage_hot";
            case 1397055757:
                if (!enterFrom.equals("from_left_swipe_familiar")) {
                    return "";
                }
                return "homepage_familiar";
            case 1979800078:
                if (!enterFrom.equals("from_top_window_feed")) {
                    return "";
                }
                return "homepage_hot";
            default:
                return "";
        }
    }

    public static String LIZJ(String str) {
        if (str == null) {
            return "click_message_tab";
        }
        switch (str.hashCode()) {
            case -1802285489:
                if (!str.equals("from_global_plane_familiar")) {
                    return "click_message_tab";
                }
                return "air_message_click";
            case -1122984203:
                if (!str.equals("from_top_window_familiar")) {
                    return "click_message_tab";
                }
                return "skylight_slide";
            case 240838694:
                if (!str.equals("from_left_swipe_feed")) {
                    return "click_message_tab";
                }
                return "air_message_slide";
            case 703010739:
                if (!str.equals("from_global_plane_profiler")) {
                    return "click_message_tab";
                }
                return "air_message_click";
            case 1218823784:
                if (!str.equals("from_global_plane_feed")) {
                    return "click_message_tab";
                }
                return "air_message_click";
            case 1397055757:
                if (!str.equals("from_left_swipe_familiar")) {
                    return "click_message_tab";
                }
                return "air_message_slide";
            case 1979800078:
                if (!str.equals("from_top_window_feed")) {
                    return "click_message_tab";
                }
                return "skylight_slide";
            default:
                return "click_message_tab";
        }
    }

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
            java.lang.String r0 = "enterFrom"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            int r0 = r2.hashCode()
            switch(r0) {
                case -1964724130: goto L6b;
                case -1863964247: goto L62;
                case -1802285489: goto L59;
                case -1621668235: goto L4e;
                case -1272607767: goto L45;
                case -1122984203: goto L3c;
                case -296999156: goto L33;
                case 240838694: goto L2a;
                case 1218823784: goto L21;
                case 1397055757: goto L18;
                case 1979800078: goto Lf;
                default: goto Lc;
            }
        Lc:
            java.lang.String r1 = ""
        Le:
            return r1
        Lf:
            java.lang.String r0 = "from_top_window_feed"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L79
            goto Lc
        L18:
            java.lang.String r0 = "from_left_swipe_familiar"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L76
            goto Lc
        L21:
            java.lang.String r0 = "from_global_plane_feed"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L7c
            goto Lc
        L2a:
            java.lang.String r0 = "from_left_swipe_feed"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L76
            goto Lc
        L33:
            java.lang.String r1 = "longpress_panel"
            boolean r0 = r2.equals(r1)
            if (r0 != 0) goto Le
            goto Lc
        L3c:
            java.lang.String r0 = "from_top_window_familiar"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L79
            goto Lc
        L45:
            java.lang.String r1 = "slide_up"
            boolean r0 = r2.equals(r1)
            if (r0 != 0) goto Le
            goto Lc
        L4e:
            java.lang.String r0 = "mask_click"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Lc
            java.lang.String r1 = "click"
            return r1
        L59:
            java.lang.String r0 = "from_global_plane_familiar"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L7c
            goto Lc
        L62:
            java.lang.String r1 = "publish_icon"
            boolean r0 = r2.equals(r1)
            if (r0 != 0) goto Le
            goto Lc
        L6b:
            java.lang.String r0 = "click_tab"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto Lc
            java.lang.String r1 = "click_home"
            return r1
        L76:
            java.lang.String r1 = "slide_left"
            return r1
        L79:
            java.lang.String r1 = "slide_down"
            return r1
        L7c:
            java.lang.String r1 = "click_air_message"
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1863320yTn.LIZ(java.lang.String):java.lang.String");
    }
}
