package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.pendant_base.manager.GiftPendantStatusManager;
import java.util.Calendar;

/* renamed from: X.0fRM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1131450fRM {
    public static int LIZ;

    public static void LIZIZ() {
        String str;
        String strRelease;
        C1131470fRO c1131470fROLIZJ;
        String strLJI;
        C1131480fRP c1131480fRP;
        C1131470fRO c1131470fROLIZJ2;
        String strLJIIJ;
        int i = Calendar.getInstance().get(6);
        C1131470fRO c1131470fRO = GiftPendantStatusManager.LIZ;
        if (GiftPendantStatusManager.LJIIIZ && i == LIZ) {
            return;
        }
        LIZ = Calendar.getInstance().get(6);
        GiftPendantStatusManager.LJIIIZ = true;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("page_name", GiftPendantStatusManager.LIZJ());
        if (AccountProxyService.userService().isLogin()) {
            str = "LI";
        } else {
            str = "NLI";
        }
        eventMapBuilderNewBuilder.appendParam("user_type", str);
        C1131470fRO c1131470fRO2 = GiftPendantStatusManager.LIZIZ;
        String strLJIIIZ = null;
        if (c1131470fRO2 != null) {
            strLJIIIZ = c1131470fRO2.LJIIIZ();
        }
        eventMapBuilderNewBuilder.appendParam("skin_name", String.valueOf(strLJIIIZ));
        eventMapBuilderNewBuilder.appendParam("is_new", String.valueOf(GiftPendantStatusManager.LIZLLL));
        if (!GiftPendantStatusManager.LJII()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ScmVersionFit not fit curSCMVersion ");
            sb.append(GiftPendantStatusManager.LJIILJJIL);
            strRelease = StringBuilderCache.release(sb);
        } else {
            C1131480fRP c1131480fRP2 = GiftPendantStatusManager.LIZJ;
            if (c1131480fRP2 != null && (c1131470fROLIZJ = c1131480fRP2.LIZJ()) != null && (strLJI = c1131470fROLIZJ.LJI()) != null && strLJI.length() != 0 && (c1131480fRP = GiftPendantStatusManager.LIZJ) != null && (c1131470fROLIZJ2 = c1131480fRP.LIZJ()) != null && (strLJIIJ = c1131470fROLIZJ2.LJIIJ()) != null && strLJIIJ.length() != 0) {
                if (GiftPendantStatusManager.LIZIZ() != null && GiftPendantStatusManager.LJ() != null) {
                    strRelease = "";
                } else {
                    strRelease = "icon not download finish";
                }
            } else {
                strRelease = "icon url is null or empty";
            }
        }
        eventMapBuilderNewBuilder.appendParam("down_grade_reason", strRelease);
        eventMapBuilderNewBuilder.appendParam("scm_version", GiftPendantStatusManager.LJIILJJIL);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_ecom_merge_icon_ui_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.pendant_base.util.NewGiftPendantEventHelper", "com.ss.android.ugc.pendant_base.util.NewGiftPendantEventHelper", "sendPendantShowEvent", "()V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(java.lang.String r5, boolean r6, java.util.Map r7, java.util.Map r8) {
        /*
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r3 = new com.ss.android.ugc.aweme.app.event.EventMapBuilder
            r3.<init>()
            X.0fRO r0 = com.ss.android.ugc.pendant_base.manager.GiftPendantStatusManager.LIZ
            java.lang.String r1 = com.ss.android.ugc.pendant_base.manager.GiftPendantStatusManager.LIZJ()
            java.lang.String r0 = "page_name"
            r3.appendParam(r0, r1)
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            boolean r0 = r0.isLogin()
            if (r0 == 0) goto L9e
            java.lang.String r1 = "LI"
        L1c:
            java.lang.String r0 = "user_type"
            r3.appendParam(r0, r1)
            X.0CXJ r0 = com.ss.android.ugc.pendant_base.manager.GiftPendantStatusManager.LJIIIIZZ
            if (r0 == 0) goto L9c
            boolean r1 = r0.LIZ()
            r0 = 1
            if (r1 != r0) goto L9c
        L2c:
            java.lang.String r4 = "1"
            java.lang.String r2 = "0"
            if (r0 == 0) goto L9a
            r1 = r4
        L33:
            java.lang.String r0 = "if_effective"
            r3.appendParam(r0, r1)
            int r0 = com.ss.android.ugc.pendant_base.manager.GiftPendantStatusManager.LIZLLL()
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "is_new"
            r3.appendParam(r0, r1)
            if (r6 != 0) goto L48
            r4 = r2
        L48:
            java.lang.String r0 = "is_extend"
            r3.appendParam(r0, r4)
            int r1 = com.ss.android.ugc.pendant_base.manager.GiftPendantStatusManager.LIZ()
            java.lang.String r0 = "pendant_style"
            r3.appendParam(r0, r1)
            X.0fRO r0 = com.ss.android.ugc.pendant_base.manager.GiftPendantStatusManager.LIZIZ
            if (r0 == 0) goto L98
            java.lang.String r0 = r0.LJIIIZ()
        L5e:
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "skin_name"
            r3.appendParam(r0, r1)
            if (r5 != 0) goto L6b
            java.lang.String r5 = ""
        L6b:
            java.lang.String r0 = "ext_text"
            r3.appendParam(r0, r5)
            if (r7 == 0) goto La2
            java.util.LinkedHashMap r7 = (java.util.LinkedHashMap) r7
            java.util.Set r0 = r7.entrySet()
            java.util.Iterator r2 = r0.iterator()
        L7c:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto La2
            java.lang.Object r0 = r2.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            r3.appendParam(r1, r0)
            goto L7c
        L98:
            r0 = 0
            goto L5e
        L9a:
            r1 = r2
            goto L33
        L9c:
            r0 = 0
            goto L2c
        L9e:
            java.lang.String r1 = "NLI"
            goto L1c
        La2:
            if (r8 == 0) goto Lc8
            java.util.Set r0 = r8.entrySet()
            java.util.Iterator r2 = r0.iterator()
        Lac:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lc8
            java.lang.Object r0 = r2.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r1 = r0.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.getValue()
            java.lang.String r0 = (java.lang.String) r0
            r3.appendParam(r1, r0)
            goto Lac
        Lc8:
            java.lang.String r0 = "homepage_ecom_merge_icon_click"
            java.util.Map r1 = r3.builder()
            java.lang.String r2 = "com.ss.android.ugc.pendant_base.util.NewGiftPendantEventHelper"
            java.lang.String r3 = "com.ss.android.ugc.pendant_base.util.NewGiftPendantEventHelper"
            java.lang.String r4 = "sendPendantClickEvent"
            java.lang.String r5 = "(Ljava/lang/String;ZLjava/util/Map;Ljava/util/Map;)V"
            java.lang.String r6 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r0, r1, r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1131450fRM.LIZ(java.lang.String, boolean, java.util.Map, java.util.Map):void");
    }
}
