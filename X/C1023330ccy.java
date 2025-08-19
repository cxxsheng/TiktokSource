package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ccy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1023330ccy {
    public static int LIZ;
    public static int LIZJ;
    public static int LJ;
    public static int LJI;
    public static int LJIIIIZZ;
    public static int LJIIJ;
    public static int LJIIL;
    public static int LJIILL;
    public static int LJIIZILJ;
    public static String LJIJI;
    public static String LJIJJ;
    public static int LJIJJLI;
    public static final List<String> LIZIZ = new ArrayList();
    public static final List<String> LIZLLL = new ArrayList();
    public static final List<String> LJFF = new ArrayList();
    public static final List<String> LJII = new ArrayList();
    public static final List<String> LJIIIZ = new ArrayList();
    public static final List<String> LJIIJJI = new ArrayList();
    public static final List<String> LJIILIIL = new ArrayList();
    public static final Map<String, String> LJIILJJIL = new LinkedHashMap();
    public static String LJIILLIIL = "";
    public static final List<String> LJIJ = new ArrayList();
    public static String LJIL = "";

    public static String LIZ() {
        Map<String, String> map = LJIILJJIL;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
            if (IMExtensionsKt.isNonNullOrEmpty((String) entry.getValue())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ((LinkedHashMap) LJIILJJIL).clear();
        if (linkedHashMap.isEmpty()) {
            return null;
        }
        return FormatExtensionKtKt.toJSONString(linkedHashMap);
    }

    public static void LIZIZ() {
        boolean z = true;
        if (LJIILLIIL.length() > 0) {
            ArrayList arrayList = (ArrayList) LJIIJJI;
            if (!arrayList.contains(LJIILLIIL)) {
                LJIIJ++;
                arrayList.add(LJIILLIIL);
            }
        }
        int i = LIZJ + LJ + LJI + LJIIIIZZ + LJIIJ + LJIIL;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("log_id", LJIJI);
        eventMapBuilderNewBuilder.appendParam("yellow_dot_count", LJIJJLI);
        eventMapBuilderNewBuilder.appendParam("yellow_dot_id", LJIL);
        eventMapBuilderNewBuilder.appendParam("total_count", LIZ);
        List<String> list = LIZIZ;
        eventMapBuilderNewBuilder.appendParam("ids_before", CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        eventMapBuilderNewBuilder.appendParam("count_filtered_by_legality", LIZJ);
        List<String> list2 = LIZLLL;
        eventMapBuilderNewBuilder.appendParam("ids_filtered_by_legality", CollectionsKt___CollectionsKt.joinToString$default(list2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        eventMapBuilderNewBuilder.appendParam("count_filtered_by_dislike", LJ);
        List<String> list3 = LJFF;
        eventMapBuilderNewBuilder.appendParam("ids_filtered_by_dislike", CollectionsKt___CollectionsKt.joinToString$default(list3, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        eventMapBuilderNewBuilder.appendParam("count_filtered_by_personalize", LJI);
        List<String> list4 = LJII;
        eventMapBuilderNewBuilder.appendParam("ids_filtered_by_personalize", CollectionsKt___CollectionsKt.joinToString$default(list4, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        eventMapBuilderNewBuilder.appendParam("count_filtered_by_type_valid", LJIIIIZZ);
        List<String> list5 = LJIIIZ;
        eventMapBuilderNewBuilder.appendParam("ids_filtered_by_type_valid", CollectionsKt___CollectionsKt.joinToString$default(list5, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        eventMapBuilderNewBuilder.appendParam("count_filtered_by_deduplicate", LJIIJ);
        List<String> list6 = LJIIJJI;
        eventMapBuilderNewBuilder.appendParam("ids_filtered_by_deduplicate", CollectionsKt___CollectionsKt.joinToString$default(list6, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        eventMapBuilderNewBuilder.appendParam("count_filtered_by_already_read", LJIIL);
        List<String> list7 = LJIILIIL;
        eventMapBuilderNewBuilder.appendParam("ids_filtered_by_already_read", CollectionsKt___CollectionsKt.joinToString$default(list7, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        eventMapBuilderNewBuilder.appendParam("count_filtered_by_preload", LJIILL);
        eventMapBuilderNewBuilder.appendParam("ids_filtered_by_preload", LJIILLIIL);
        int i2 = LJIILL;
        if (i2 != 1 || LJIIJ != i2) {
            z = false;
        }
        eventMapBuilderNewBuilder.appendParam("is_only_filtered_by_preload", Boolean.valueOf(z));
        eventMapBuilderNewBuilder.appendParam("total_count_left", LJIIZILJ);
        List<String> list8 = LJIJ;
        eventMapBuilderNewBuilder.appendParam("ids_after", CollectionsKt___CollectionsKt.joinToString$default(list8, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        eventMapBuilderNewBuilder.appendParam("total_filtered_count", i);
        eventMapBuilderNewBuilder.appendParam("load_type", LJIJJ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("friends_feed_filtered", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.statistics.FamiliarFeedFilterMobHelper", "com.ss.android.ugc.aweme.feed.statistics.FamiliarFeedFilterMobHelper", "mobAwemeFilterInfo", "()V", "0");
        LIZ = 0;
        ((ArrayList) list).clear();
        LIZJ = 0;
        ((ArrayList) list2).clear();
        LJ = 0;
        ((ArrayList) list3).clear();
        LJI = 0;
        ((ArrayList) list4).clear();
        LJIIIIZZ = 0;
        ((ArrayList) list5).clear();
        LJIIJ = 0;
        ((ArrayList) list6).clear();
        LJIIL = 0;
        ((ArrayList) list7).clear();
        LJIILL = 0;
        LJIILLIIL = "";
        LJIIZILJ = 0;
        ((ArrayList) list8).clear();
        LJIJI = null;
        LJIJJ = null;
    }

    public static void LIZLLL(String filteredId) {
        Intrinsics.checkNotNullParameter(filteredId, "filteredId");
        LJIILL = 1;
        LJIILLIIL = filteredId;
        LJIILJJIL.put("ids_filtered_by_preload", filteredId);
    }

    public static void LJ(int i, List filteredIds) {
        Intrinsics.checkNotNullParameter(filteredIds, "filteredIds");
        LJ = i;
        List<String> list = LJFF;
        ((ArrayList) list).addAll(filteredIds);
        LJIILJJIL.put("ids_filtered_by_dislike", CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0056  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(int r4, com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList r5) {
        /*
            if (r5 == 0) goto L42
            java.lang.Integer r0 = r5.size()
            if (r0 == 0) goto L42
            int r0 = r0.intValue()
        Lc:
            X.C1023330ccy.LIZ = r0
            r3 = 0
            if (r5 == 0) goto L56
            java.util.List r1 = r5.getItems()
            if (r1 == 0) goto L4b
            java.util.ArrayList r2 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r1, r0)
            r2.<init>(r0)
            java.util.Iterator r1 = r1.iterator()
        L26:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L44
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed r0 = (com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed) r0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto L40
            java.lang.String r0 = r0.getAid()
        L3c:
            r2.add(r0)
            goto L26
        L40:
            r0 = r3
            goto L3c
        L42:
            r0 = 0
            goto Lc
        L44:
            java.util.List<java.lang.String> r0 = X.C1023330ccy.LIZIZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.addAll(r2)
        L4b:
            com.ss.android.ugc.aweme.feed.model.LogPbBean r0 = r5.getLogPb()
            if (r0 == 0) goto L56
            java.lang.String r0 = r0.getImprId()
            goto L57
        L56:
            r0 = r3
        L57:
            X.C1023330ccy.LJIJI = r0
            r0 = 1
            if (r4 == r0) goto L64
            r0 = 4
            if (r4 != r0) goto L61
            java.lang.String r3 = "loadmore"
        L61:
            X.C1023330ccy.LJIJJ = r3
            return
        L64:
            java.lang.String r3 = "refresh"
            goto L61
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1023330ccy.LIZJ(int, com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList):void");
    }
}
