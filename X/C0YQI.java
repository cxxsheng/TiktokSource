package X;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.search.SearchMixAdVideoViewHolder;
import com.ss.android.ugc.aweme.commercialize.utils.AdEventUtil;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedLayout;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchMultiColumnOptV1;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YQI, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YQI extends C0YQQ<SearchMixFeed, C0YQN, C0YQO> {
    public static final /* synthetic */ int LIZIZ = 0;
    public final MultiColumnViewModel LIZ;

    @JvmStatic
    public static final boolean LJIIIIZZ(SearchMixFeed searchMixFeed) {
        return C0YQM.LIZ(searchMixFeed);
    }

    public C0YQI(MultiColumnViewModel multiColumnViewModel) {
        this.LIZ = multiColumnViewModel;
    }

    @Override // X.C0YQQ
    /* renamed from: LJIIIZ, reason: merged with bridge method [inline-methods] */
    public boolean LIZ(SearchMixFeed currentItem, List<SearchMixFeed> items, int i) {
        boolean zLIZJ;
        Intrinsics.checkNotNullParameter(currentItem, "currentItem");
        Intrinsics.checkNotNullParameter(items, "items");
        if (SearchMultiColumnOptV1.LIZ()) {
            zLIZJ = C0Y1F.LIZIZ(currentItem.getCardUiInfo());
        } else {
            zLIZJ = C0YQR.LIZJ(currentItem, this.LIZ);
        }
        if (C0YQM.LIZ(currentItem) && !zLIZJ) {
            return true;
        }
        return false;
    }

    @Override // X.C0YQQ
    /* renamed from: LJIIJJI, reason: merged with bridge method [inline-methods] */
    public RecyclerView.ViewHolder LIZLLL(ViewGroup parent, int i, C0YQN createParam) throws Throwable {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(createParam, "createParam");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d1178, parent, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedLayout");
        InterfaceC872300Y3t interfaceC872300Y3t = createParam.LIZIZ;
        Intrinsics.checkNotNull(interfaceC872300Y3t);
        a0 a0Var = createParam.LIZ;
        Intrinsics.checkNotNull(a0Var);
        InterfaceC872790Y5q interfaceC872790Y5q = createParam.LIZJ;
        Intrinsics.checkNotNull(interfaceC872790Y5q);
        SearchRecomWordModel searchRecomWordModel = createParam.LIZLLL;
        Intrinsics.checkNotNull(searchRecomWordModel);
        SearchMixAdVideoViewHolder searchMixAdVideoViewHolder = new SearchMixAdVideoViewHolder((FollowFeedLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, interfaceC872300Y3t, a0Var, interfaceC872790Y5q, searchRecomWordModel, false);
        searchMixAdVideoViewHolder.X4 = createParam.LJFF;
        searchMixAdVideoViewHolder.f2481J.LJI(1, false);
        return searchMixAdVideoViewHolder;
    }

    @Override // X.C0YQQ
    /* renamed from: LJIIJ, reason: merged with bridge method [inline-methods] */
    public void LIZJ(SearchMixFeed currentItem, List<SearchMixFeed> items, int i, RecyclerView.ViewHolder holder, C0YQO bindParam) {
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(currentItem, "currentItem");
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(bindParam, "bindParam");
        Aweme aweme = currentItem.getAweme();
        C21403318ii c21403318ii = new C21403318ii(0, 0, null, null, 0, 0, null, null, null, 0, 0, 0, false, 0, false, 67108863);
        c21403318ii.LJIIZILJ = C887780YlR.LIZ(currentItem);
        AdEventUtil adEventUtil = AdEventUtil.INSTANCE;
        int docType = currentItem.getDocType();
        Integer numValueOf = Integer.valueOf(c21403318ii.LJIIZILJ);
        Aweme aweme2 = currentItem.getAweme();
        if (aweme2 != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2);
        } else {
            awemeRawAdLIZIZ = null;
        }
        c21403318ii.LJIJ = adEventUtil.getCardName(docType, numValueOf, awemeRawAdLIZIZ, true);
        c21403318ii.LIZIZ = C0YOZ.LIZ(AwemeRawAdExtensions.LIZIZ(currentItem.getAweme()));
        C0YOZ.LJII(aweme, c21403318ii);
        bindParam.getClass();
    }
}
