package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.discover.helper.uiupgrade.SearchUiQualityUpgradeHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchGeneralTextInfoGovern;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xkm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public abstract class AbstractC861890Xkm<S> implements InterfaceC864560Xp5<S, C865660Xqr> {
    public abstract Aweme LIZIZ(S s);

    public abstract SearchCardParams LJI(S s);

    public abstract C865660Xqr LJII(SearchCardParams searchCardParams, Aweme aweme);

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC864560Xp5
    public final C865660Xqr LIZ(Object obj) {
        return LJII(LJI(obj), LIZIZ(obj));
    }

    public static int LJFF(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i = SearchUiQualityUpgradeHelper.LIZ;
        return SearchUiQualityUpgradeHelper.LIZIZ(C14HI.LIZIZ(context, null, null) - (((int) C938603ev.LIZ(16)) * 2));
    }

    public static String LJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!SearchGeneralTextInfoGovern.LIZ()) {
            if (C21629519e6.LJJJIL(aweme)) {
                Lazy lazy = SearchTools.LIZ;
                return SearchTools.LJIILIIL(R.string.__res_0x7f117924);
            }
            Lazy lazy2 = SearchTools.LIZ;
            return SearchTools.LJIILIIL(R.string.__res_0x7f117925);
        }
        return null;
    }

    public static C2190508bM LIZLLL(Context context, Aweme aweme) {
        Drawable drawable;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!SearchGeneralTextInfoGovern.LIZ() && C21629519e6.LJJJIL(aweme) && (drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f08567b)) != null) {
            return new C2190508bM(drawable, 2);
        }
        return null;
    }

    public static Map LIZJ(SearchCardParams searchCardParams, Aweme aweme) {
        String authorUid;
        String aid;
        String str;
        String strInvoke;
        LogPbBean logPbBean;
        Function1<? super Aweme, String> function1;
        Intrinsics.checkNotNullParameter(searchCardParams, "searchCardParams");
        Pair[] pairArr = new Pair[6];
        String imprId = null;
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        pairArr[0] = TuplesKt.to("author_id", authorUid);
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        pairArr[1] = TuplesKt.to("group_id", aid);
        ItemMobParam itemMobParamLIZJ = searchCardParams.LIZJ();
        if (itemMobParamLIZJ != null) {
            str = itemMobParamLIZJ.LJIIL;
        } else {
            str = null;
        }
        pairArr[2] = TuplesKt.to("search_id", str);
        ItemMobParam itemMobParamLIZJ2 = searchCardParams.LIZJ();
        if (itemMobParamLIZJ2 != null && (function1 = itemMobParamLIZJ2.LJIL) != null) {
            strInvoke = function1.invoke(aweme);
        } else {
            strInvoke = null;
        }
        pairArr[3] = TuplesKt.to("search_result_id", strInvoke);
        pairArr[4] = TuplesKt.to("enter_from", searchCardParams.getEventType());
        ItemMobParam itemMobParamLIZJ3 = searchCardParams.LIZJ();
        if (itemMobParamLIZJ3 != null && (logPbBean = itemMobParamLIZJ3.LJIILL) != null) {
            imprId = logPbBean.getImprId();
        }
        pairArr[5] = TuplesKt.to("impr_id", imprId);
        return MapsKt__MapsKt.mapOf(pairArr);
    }
}
