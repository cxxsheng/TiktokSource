package Y;

import X.C864400Xop;
import X.C869760XxT;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.newfollow.statistics.FollowStatisticsServiceImpl;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* loaded from: classes15.dex */
public class ACallableS12S1100000_21 implements Callable {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS12S1100000_21 aCallableS12S1100000_21) {
        FollowStatisticsServiceImpl.LJJI().LJIJJ((Aweme) aCallableS12S1100000_21.l1, aCallableS12S1100000_21.s0);
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS12S1100000_21 aCallableS12S1100000_21) {
        FollowStatisticsServiceImpl.LJJI().LJIJJ((Aweme) aCallableS12S1100000_21.l1, aCallableS12S1100000_21.s0);
        return Unit.INSTANCE;
    }

    public static final Object call$4(ACallableS12S1100000_21 aCallableS12S1100000_21) {
        ((C869760XxT) aCallableS12S1100000_21.l1).LJII(aCallableS12S1100000_21.s0);
        return Unit.INSTANCE;
    }

    public static final Object call$5(ACallableS12S1100000_21 aCallableS12S1100000_21) {
        ((C864400Xop) aCallableS12S1100000_21.l1).V(aCallableS12S1100000_21.s0);
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS12S1100000_21 aCallableS12S1100000_21) {
        FollowStatisticsServiceImpl.LJJI().LIZIZ(((p) aCallableS12S1100000_21.l1).LIZ, aCallableS12S1100000_21.s0);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$0(Y.ACallableS12S1100000_21 r8) {
        /*
            java.lang.Object r1 = r8.l1
            X.0Xih r1 = (X.C860600Xih) r1
            com.ss.android.ugc.aweme.feed.model.Aweme r5 = r1.getAweme()
            java.lang.Object r0 = r8.l1
            X.0Xih r0 = (X.C860600Xih) r0
            com.ss.android.ugc.aweme.base.SearchCardParams r0 = r0.h
            if (r0 == 0) goto L9d
            int r7 = r0.p
        L12:
            java.lang.String r4 = r8.s0
            java.lang.String r0 = "columnType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            if (r5 == 0) goto L93
            com.ss.android.ugc.aweme.base.SearchCardParams r0 = r1.h
            r6 = 0
            if (r0 == 0) goto L9a
            com.ss.android.ugc.aweme.search.mob.ItemMobParam r1 = r0.LIZJ()
            if (r1 == 0) goto L9b
            java.lang.String r0 = r1.LJIILLIIL
        L28:
            com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent r3 = new com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent
            r3.<init>(r1)
            java.lang.String r2 = "general_search"
            r3.LJJIJIIJI(r2)
            r3.LJJLIIIJL(r0)
            if (r1 == 0) goto L98
            java.lang.String r0 = r1.LJIILJJIL
        L39:
            r3.LJJLIIIJ(r0)
            java.lang.String r0 = "0"
            r3.LJLLI(r0)
            if (r1 == 0) goto L96
            java.lang.String r0 = r1.LJIIL
        L45:
            r3.LJJLL(r0)
            java.lang.String r0 = X.C16EO.LIZJ(r5)
            r3.LJJIFFI(r0)
            java.lang.String r0 = X.C16EO.LIZIZ(r5)
            r3.LJJIJIL(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r7)
            r3.LJJLIIJ(r0)
            if (r1 == 0) goto L61
            java.lang.String r6 = r1.LJFF
        L61:
            r3.LJJZ(r6)
            if (r1 == 0) goto L76
            java.util.Map<java.lang.String, java.lang.String> r1 = r1.LJJJIL
            if (r1 == 0) goto L76
            java.lang.String r0 = "search_result_id"
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1
            java.lang.Object r0 = r1.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 != 0) goto L7a
        L76:
            java.lang.String r0 = r5.getAid()
        L7a:
            r3.LJLI(r0)
            java.lang.String r0 = "search_result_show"
            java.util.Map r0 = X.C0YR2.LIZLLL(r5, r0, r2)
            r3.appendExtraParams(r0)
            com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent r3 = (com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent) r3
            r3.LJJIIZI(r4)
            java.lang.String r0 = "aweme_single_quality_comment"
            r3.LJZ(r0)
            r3.post()
        L93:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L96:
            r0 = r6
            goto L45
        L98:
            r0 = r6
            goto L39
        L9a:
            r1 = r6
        L9b:
            r0 = r6
            goto L28
        L9d:
            r7 = -1
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS12S1100000_21.call$0(Y.ACallableS12S1100000_21):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$6(Y.ACallableS12S1100000_21 r7) {
        /*
            java.lang.Object r0 = r7.l1
            com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch r0 = (com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch) r0
            r6 = 0
            int r5 = X.C1193230h30.LIZIZ(r0, r6)
            java.lang.Object r1 = r7.l1
            com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch r1 = (com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch) r1
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.search.model.card.ISearchData
            r4 = 0
            if (r0 == 0) goto L82
            com.ss.android.ugc.aweme.search.model.card.ISearchData r1 = (com.ss.android.ugc.aweme.search.model.card.ISearchData) r1
            if (r1 == 0) goto L82
            com.ss.android.ugc.aweme.feed.model.LogPbBean r0 = r1.getLogPbBean()
            if (r0 == 0) goto L82
            java.lang.String r1 = r0.getImprId()
        L20:
            java.lang.String r0 = "search_id"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            java.util.Map r3 = kotlin.collections.MapsKt.mapOf(r0)
            if (r5 == 0) goto L72
            r2 = 1
            if (r5 == r2) goto L48
            r0 = 4
            if (r5 == r0) goto L72
            r2 = 10
            if (r5 != r2) goto L45
            java.lang.String r1 = r7.s0
            java.lang.Object r0 = r7.l1
            com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch r0 = (com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch) r0
            if (r0 == 0) goto L42
            java.lang.String r4 = r0.getSchema()
        L42:
            X.C895530Yxw.LIZJ(r2, r1, r4, r3)
        L45:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L48:
            X.0hiR r0 = com.ss.android.ugc.aweme.search.absettings.SearchBulletSurlConf.LIZ
            java.lang.String r0 = r7.s0
            X.0Yyp r0 = com.ss.android.ugc.aweme.search.absettings.SearchBulletSurlConf.LIZ(r0)
            if (r0 == 0) goto L62
            boolean r0 = r0.LIZLLL()
            if (r0 == 0) goto L62
            java.lang.Object r0 = r7.l1
            com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch r0 = (com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch) r0
            boolean r0 = X.C1193230h30.LIZ(r0)
            if (r0 != 0) goto L45
        L62:
            java.lang.String r1 = r7.s0
            java.lang.Object r0 = r7.l1
            com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch r0 = (com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch) r0
            if (r0 == 0) goto L6e
            java.lang.String r4 = r0.getSchema()
        L6e:
            X.C895530Yxw.LIZJ(r2, r1, r4, r3)
            goto L45
        L72:
            java.lang.String r1 = r7.s0
            java.lang.Object r0 = r7.l1
            com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch r0 = (com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch) r0
            if (r0 == 0) goto L7e
            java.lang.String r4 = r0.getSchema()
        L7e:
            X.C895530Yxw.LIZJ(r6, r1, r4, r3)
            goto L45
        L82:
            r1 = r4
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS12S1100000_21.call$6(Y.ACallableS12S1100000_21):java.lang.Object");
    }

    public ACallableS12S1100000_21(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
