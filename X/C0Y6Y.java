package X;

import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchRecomWordModel;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.flowfeed.ui.FollowFeedLayout;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchMobParam;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y6Y, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y6Y extends C868870Xw2 implements InterfaceC872890Y6a, C0YM7, InterfaceC872900Y6b, ICommonSearchViewHolder {
    public static final /* synthetic */ int g8 = 0;
    public final TextView e8;
    public InterfaceC870620Xyr f8;

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder
    public final boolean LLLLLLZZ(String str) {
        return true;
    }

    @Override // X.InterfaceC891790Yru
    public final void onViewAttachedToWindow() {
    }

    @Override // X.InterfaceC891790Yru
    public final void onViewDetachedFromWindow() {
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder, X.InterfaceC890150YpG
    public final void setMobParam(ECSearchMobParam param, ECSearchParam eCSearchParam) {
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder
    public final void onAdapterViewRecycled() {
        ICommonSearchViewHolder.DefaultImpls.onAdapterViewRecycled(this);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.SearchMixAdVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderMusic, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderExperiment1, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    public final void onResume() {
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB
    public final AbstractC1023460cdB<?, ?> o4() {
        C0Z5S c0z5s = new C0Z5S();
        c0z5s.LJJLIIIJ(null, CollectionsKt__CollectionsJVMKt.listOf(this.b));
        return c0z5s;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.SearchMixAdVideoViewHolder
    public final void e7() {
        AwemeRawAd awemeRawAdLIZIZ;
        InterfaceC870620Xyr interfaceC870620Xyr = this.f8;
        if (interfaceC870620Xyr != null) {
            Aweme aweme = this.b;
            if (aweme != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            } else {
                awemeRawAdLIZIZ = null;
            }
            interfaceC870620Xyr.l(awemeRawAdLIZIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.SearchMixAdVideoViewHolder
    public final void f7() {
        AwemeRawAd awemeRawAdLIZIZ;
        InterfaceC870620Xyr interfaceC870620Xyr = this.f8;
        if (interfaceC870620Xyr != null) {
            Aweme aweme = this.b;
            if (aweme != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            } else {
                awemeRawAdLIZIZ = null;
            }
            interfaceC870620Xyr.LLLJ(awemeRawAdLIZIZ);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00f9  */
    @Override // X.C868870Xw2, com.ss.android.ugc.aweme.commercialize.search.SearchMixAdVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderMusic, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolderExperiment1, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixCommonVideoViewHolder, X.C868340XvB, X.ViewOnAttachStateChangeListenerC868360XvD
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void L2() {
        /*
            Method dump skipped, instructions count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0Y6Y.L2():void");
    }

    @Override // X.C0YM7
    public final void j(Aweme aweme) {
        t2(aweme, null, null, null);
    }

    @Override // X.C868340XvB
    public final void L4(int i) {
        AwemeRawAd awemeRawAdLIZIZ;
        if (i == 1) {
            IAdLogService iAdLogServiceLIZIZ = C21400218iD.LIZIZ();
            Aweme aweme = this.b;
            if (aweme != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            } else {
                awemeRawAdLIZIZ = null;
            }
            iAdLogServiceLIZIZ.LJ("result_ad", awemeRawAdLIZIZ, "pause", null).LJIIIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchMixVideoViewHolder, X.C868340XvB
    public final void LJJLJLI(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        this.w4.setVisibility(8);
                        this.x4.setVisibility(8);
                        return;
                    }
                    return;
                }
                this.w4.setVisibility(8);
                this.x4.setVisibility(8);
                return;
            }
            this.x4.setVisibility(8);
            this.w4.setVisibility(0);
            return;
        }
        this.w4.setVisibility(8);
        this.x4.setVisibility(0);
    }

    @Override // com.ss.android.ugc.aweme.search.common.ICommonSearchViewHolder
    public final void LJLZ(String layoutType, int i, SearchAggregateCommodity commodity) {
        Intrinsics.checkNotNullParameter(commodity, "commodity");
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        t2(commodity.getAweme(), null, null, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0Y6Y(FollowFeedLayout itemView, InterfaceC872300Y3t provider, a0 scrollStateManager, InterfaceC872790Y5q diggAwemeListener, SearchRecomWordModel searchRecomWordModel) {
        super(itemView, provider, scrollStateManager, diggAwemeListener, searchRecomWordModel);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(scrollStateManager, "scrollStateManager");
        Intrinsics.checkNotNullParameter(diggAwemeListener, "diggAwemeListener");
        Intrinsics.checkNotNullParameter(searchRecomWordModel, "searchRecomWordModel");
        this.e8 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tv_desc);
        this.G3 = new C868420XvJ(this);
    }
}
