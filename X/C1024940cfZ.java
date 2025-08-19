package X;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.notice.service.FamiliarDotServiceImpl;
import com.ss.android.ugc.aweme.familiar.param.FamiliarDotType;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.exp.ItemRefreshAmountFilterDotTypeDowngradeExp;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cfZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1024940cfZ {
    public static Set<String> LIZ;
    public static String LIZJ;
    public static Set<String> LIZLLL;
    public static String LJ;
    public static int LJI;
    public static FamiliarDotType LJIIIIZZ;
    public static boolean LJIIIZ;
    public static Boolean LJIILJJIL;
    public static int LIZIZ = -1;
    public static String LJFF = "";
    public static int LJII = -1;
    public static final List<FamiliarFeed> LJIIJ = new ArrayList();
    public static String LJIIJJI = "";
    public static String LJIIL = "";
    public static String LJIILIIL = "";

    public static boolean LIZ() {
        if (!Intrinsics.areEqual(LJIILIIL, "click") && !Intrinsics.areEqual(LJIILIIL, "click_familiar_tab") && !Intrinsics.areEqual(LJIILIIL, "slide") && !Intrinsics.areEqual(LJIILIIL, "click_mate_bubble")) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ() {
        if (((Boolean) ItemRefreshAmountFilterDotTypeDowngradeExp.LIZ.getValue()).booleanValue() || LJIIIIZZ == FamiliarDotType.TRUE_DOT_UNREAD || LJIIIIZZ == FamiliarDotType.FAKE_YELLOW_DOT || LJIIIIZZ == null) {
            return true;
        }
        return false;
    }

    public static void LJ(int i) {
        LJI = i;
        LJFF = FamiliarDotServiceImpl.a.LJIILIIL();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList r20, java.lang.Integer r21, java.lang.String r22, int r23) {
        /*
            Method dump skipped, instructions count: 1332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1024940cfZ.LIZLLL(com.ss.android.ugc.aweme.feed.bean.FamiliarFeedList, java.lang.Integer, java.lang.String, int):void");
    }

    public static void LIZJ(String str, boolean z, boolean z2, boolean z3, boolean z4) {
        if (str != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_familiar");
            eventMapBuilderNewBuilder.appendParam("refresh_method", str);
            eventMapBuilderNewBuilder.appendParam("is_success", z ? 1 : 0);
            int i = 1;
            eventMapBuilderNewBuilder.appendParam("no_more_content", !z2 ? 1 : 0);
            eventMapBuilderNewBuilder.appendParam("new_item", z3 ? 1 : 0);
            eventMapBuilderNewBuilder.appendParam("item_forecast", LIZIZ);
            if (z4) {
                if (Intrinsics.areEqual(LJIILJJIL, Boolean.TRUE)) {
                    i = 2;
                }
            } else {
                i = 0;
            }
            eventMapBuilderNewBuilder.appendParam("is_unfollow_refresh", i);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("page_refresh_response", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.statistics.ItemRefreshStatistics", "com.ss.android.ugc.aweme.feed.statistics.ItemRefreshStatistics", "mobFamiliarFeedRefreshRequest", "(Ljava/lang/String;ZZZZ)V", "0");
        }
        LJIILJJIL = Boolean.valueOf(z4);
    }
}
