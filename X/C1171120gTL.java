package X;

import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;

/* renamed from: X.0gTL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1171120gTL {
    public static String LIZ(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj.getClass().isPrimitive()) {
            return obj.toString();
        }
        return FormatExtensionKtKt.toJSONString(obj);
    }

    public static boolean LIZIZ(String str) {
        if (!C14H2.LIZ(str, "switch_tab_hot") && !C14H2.LIZ(str, "switch_tab_tag") && !C14H2.LIZ(str, "click_comment")) {
            return false;
        }
        return true;
    }

    public static void LIZLLL(C0ZDV c0zdv) {
        String str;
        String enterSearchFrom;
        String enterFromSecond;
        String previousPage;
        String groupId;
        EcommerceService.LIZ.getClass();
        EcommerceService ecommerceServiceLIZIZ = C895310Yxa.LIZIZ();
        if (ecommerceServiceLIZIZ != null && ecommerceServiceLIZIZ.LJJJLL(c0zdv.LJI)) {
            str = "ecom";
        } else {
            str = "general";
        }
        SearchEnterParam searchEnterParam = c0zdv.LJI;
        if (searchEnterParam == null || (enterSearchFrom = searchEnterParam.getEnterSearchFrom()) == null) {
            enterSearchFrom = "";
        }
        SearchEnterParam searchEnterParam2 = c0zdv.LJI;
        if (searchEnterParam2 == null || (enterFromSecond = searchEnterParam2.getEnterFromSecond()) == null) {
            enterFromSecond = "";
        }
        String str2 = c0zdv.LJIILL;
        if (str2 == null) {
            str2 = "";
        }
        SearchEnterParam searchEnterParam3 = c0zdv.LJI;
        if (searchEnterParam3 == null || (previousPage = searchEnterParam3.getPreviousPage()) == null) {
            previousPage = "";
        }
        String str3 = c0zdv.LIZ;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = c0zdv.LJJJJIZL;
        if (str4 == null) {
            str4 = "";
        }
        String str5 = c0zdv.LJFF;
        if (str5 == null) {
            str5 = "";
        }
        String str6 = c0zdv.LIZJ;
        if (str6 == null) {
            str6 = "";
        }
        SearchEnterParam searchEnterParam4 = c0zdv.LJI;
        if (searchEnterParam4 == null || (groupId = searchEnterParam4.getGroupId()) == null) {
            groupId = "";
        }
        C1171160gTP c1171160gTP = new C1171160gTP(enterSearchFrom, enterFromSecond, str2, previousPage, str3, str4, str5, str6, groupId, str);
        EcommerceService ecommerceServiceLIZIZ2 = C895310Yxa.LIZIZ();
        if (ecommerceServiceLIZIZ2 != null) {
            ecommerceServiceLIZIZ2.LJJZZIII();
            C1171150gTO.LIZ.LIZ(c1171160gTP);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x04d8  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x04ff  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x0572  */
    /* JADX WARN: Removed duplicated region for block: B:244:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x012f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(X.C0ZDV r51, com.ss.android.ugc.aweme.search.mob.SearchMobEvent r52, androidx.fragment.app.Fragment r53) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1398
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1171120gTL.LIZJ(X.0ZDV, com.ss.android.ugc.aweme.search.mob.SearchMobEvent, androidx.fragment.app.Fragment):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x006e  */
    /* JADX WARN: Type inference failed for: r0v2, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.Object, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(final X.C0ZDV r14, final com.ss.android.ugc.aweme.search.model.SearchEnterParam r15, final X.C1178160geh r16, final kotlin.jvm.functions.Function1 r17, final androidx.fragment.app.Fragment r18) {
        /*
            X.1IUN r0 = X.C1IUN.LIZJ
            com.ss.android.ugc.aweme.service.lite.ISearchGoldService r10 = r0.LLLLZI()
            kotlin.jvm.internal.Ref$ObjectRef r9 = new kotlin.jvm.internal.Ref$ObjectRef
            r9.<init>()
            r12 = 0
            r0 = 1
            java.lang.String r0 = com.ss.android.ugc.aweme.service.lite.ISearchGoldService.DefaultImpls.getGoldTypeMobParam$default(r10, r12, r0, r12)
            r9.element = r0
            X.0Yxa r0 = com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService r0 = X.C895310Yxa.LIZIZ()
            if (r0 == 0) goto L32
            X.0gee r0 = r0.LJJJJLL()
            if (r0 == 0) goto L32
            java.lang.String r1 = r0.LIZJ()
            java.lang.String r0 = "0"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L32
            r9.element = r1
        L32:
            r5 = r15
            if (r5 == 0) goto L84
            com.ss.android.ugc.aweme.search.common.SearchEventParamsExtra r0 = r5.getSearchEventParamsExtra()
            if (r0 == 0) goto L84
            java.util.Map r13 = r0.getOneTimeParams()
        L3f:
            com.ss.android.ugc.aweme.search.common.SearchEventParamsExtra r0 = r5.getSearchEventParamsExtra()
            if (r0 == 0) goto L48
            r0.setOneTimeParams(r12)
        L48:
            com.ss.android.ugc.aweme.search.common.SearchEventParamsExtra r0 = r5.getSearchEventParamsExtra()
            if (r0 == 0) goto L58
            java.util.Map r0 = r0.getPermanentParams()
            if (r0 == 0) goto L58
            java.util.Map r12 = kotlin.collections.MapsKt.toMap(r0)
        L58:
            r3 = r14
            java.lang.String r0 = r3.LIZJ
            boolean r11 = r10.isRepeatSearch(r0)
            long r6 = java.lang.System.currentTimeMillis()
            X.0YMq r0 = com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService r2 = X.C877210YMq.LIZIZ()
            if (r2 == 0) goto L75
            java.lang.String r1 = X.C1176270gbe.LJIILL
            java.lang.String r0 = r3.LIZJ
            r2.LJJJJLL(r1, r0)
        L75:
            X.0gTN r2 = new X.0gTN
            r8 = r18
            r14 = r17
            r4 = r16
            r2.<init>()
            bolts.Task.callInBackground(r2)
            return
        L84:
            r13 = r12
            if (r5 == 0) goto L58
            goto L3f
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1171120gTL.LJ(X.0ZDV, com.ss.android.ugc.aweme.search.model.SearchEnterParam, X.0geh, kotlin.jvm.functions.Function1, androidx.fragment.app.Fragment):void");
    }
}
