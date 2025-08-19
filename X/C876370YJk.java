package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.bst.api.BstSDK;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YJk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C876370YJk {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(View view, String str) {
        Intrinsics.checkNotNullParameter(view, "view");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return BstSDK.getABPageControl().isBstBindEnable(LIZJ(context, str));
    }

    public static boolean LIZIZ(View view, String str) {
        Intrinsics.checkNotNullParameter(view, "view");
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return BstSDK.getABPageControl().isOriginReportEnable(LIZJ(context, str));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZJ(android.content.Context r1, java.lang.String r2) {
        /*
            java.lang.String r0 = "photo"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            java.lang.String r2 = "photo_search"
            if (r0 == 0) goto Lb
            return r2
        Lb:
            java.lang.String r1 = X.C0YNF.LIZLLL(r1)
            int r0 = r1.hashCode()
            switch(r0) {
                case -1352289133: goto L47;
                case -411914787: goto L3c;
                case 208544873: goto L31;
                case 452232093: goto L2b;
                case 751744962: goto L22;
                case 1424278218: goto L19;
                default: goto L16;
            }
        L16:
            java.lang.String r2 = "mall_search"
        L18:
            return r2
        L19:
            java.lang.String r0 = "ecom_search_except_search_order_center_shop"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L50
            goto L16
        L22:
            java.lang.String r0 = "search_order_center_tab_shop"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L50
            goto L16
        L2b:
            java.lang.String r0 = "search_order_center"
            r1.equals(r0)
            goto L16
        L31:
            java.lang.String r0 = "search_ecommerce"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L16
            java.lang.String r2 = "product_search"
            return r2
        L3c:
            java.lang.String r0 = "general_search_scan"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L16
            java.lang.String r2 = "awe_photo_universal_search"
            return r2
        L47:
            java.lang.String r0 = "search_ecommerce_scan"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L18
            goto L16
        L50:
            java.lang.String r2 = "shop_search"
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C876370YJk.LIZJ(android.content.Context, java.lang.String):java.lang.String");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static String LIZLLL(Context context, String btmCD, String str) {
        String str2;
        Intrinsics.checkNotNullParameter(btmCD, "btmCD");
        Intrinsics.checkNotNullParameter(context, "context");
        if (!Intrinsics.areEqual(str, UGCMonitor.TYPE_PHOTO)) {
            String strLIZLLL = C0YNF.LIZLLL(context);
            str2 = "a1128.b4421";
            switch (strLIZLLL.hashCode()) {
                case -1352289133:
                    if (!strLIZLLL.equals("search_ecommerce_scan")) {
                    }
                    str2 = "a1128.b72867";
                    break;
                case -411914787:
                    if (strLIZLLL.equals("general_search_scan")) {
                        str2 = "a1128.b4329";
                        break;
                    }
                    break;
                case 208544873:
                    if (strLIZLLL.equals("search_ecommerce")) {
                        str2 = "a1128.b6074";
                        break;
                    }
                    break;
                case 452232093:
                    if (!strLIZLLL.equals("search_order_center")) {
                    }
                    break;
                case 751744962:
                    if (strLIZLLL.equals("search_order_center_tab_shop")) {
                        str2 = "a1128.b2308";
                        break;
                    }
                    break;
                case 1424278218:
                    if (strLIZLLL.equals("ecom_search_except_search_order_center_shop")) {
                        str2 = "a1128.b366384";
                        break;
                    }
                    break;
            }
            return "a1128.b4421";
        }
        str2 = "a1128.b72867";
        return str2 + '.' + btmCD;
    }
}
