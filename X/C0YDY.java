package X;

import android.view.View;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.commercialize.search.service.CommercialFlowFeedService;
import com.ss.android.ugc.aweme.commercialize.search.service.ICommercialFlowFeedService;
import com.ss.android.ugc.aweme.commercialize.search.service.SearchViewCheckShowService;
import com.ss.android.ugc.aweme.commercialize.setting.SearchAdMonitorSetting;
import com.ss.android.ugc.aweme.commercialize.utils.AdEventUtil;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mixfeed.player.live.SearchLiveView;
import com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchLiveWithCommoditySubCard;
import com.ss.android.ugc.aweme.discover.ui.live.SearchLiveCommodityBottomBar;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0YDY, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YDY extends SearchLiveWithCommoditySubCard {
    public static final /* synthetic */ int z = 0;
    public final InterfaceC874720YDb y;

    @Override // X.C0YAG, com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewDetachedFromWindow(v);
        InterfaceC874720YDb interfaceC874720YDb = this.y;
        if (interfaceC874720YDb != null) {
            interfaceC874720YDb.LIZLLL();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchLiveWithCommoditySubCard
    public final void C2(boolean z2) {
        String groupId;
        Long lValueOf;
        String str;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        Room roomLIZ;
        ItemMobParam itemMobParamLJJJIL = LJJJIL();
        SearchResultClickMobEvent searchResultClickMobEvent = new SearchResultClickMobEvent(itemMobParamLJJJIL);
        searchResultClickMobEvent.LJJLIIIJL(C1972707hK.LIZ.LJFF(itemMobParamLJJJIL.LJIILJJIL));
        searchResultClickMobEvent.LJJLIIIJ(itemMobParamLJJJIL.LJIILJJIL);
        searchResultClickMobEvent.LJJLL(itemMobParamLJJJIL.LJIIL);
        searchResultClickMobEvent.LJJZ(itemMobParamLJJJIL.LJFF);
        Aweme aweme = this.k;
        String creativeIdStr = null;
        if (aweme != null) {
            groupId = aweme.getGroupId();
        } else {
            groupId = null;
        }
        searchResultClickMobEvent.LJLLILLLL(groupId);
        Aweme aweme2 = this.k;
        if (aweme2 != null && (roomLIZ = AwemeUtilsKt.LIZ(aweme2)) != null) {
            lValueOf = Long.valueOf(roomLIZ.getId());
        } else {
            lValueOf = null;
        }
        searchResultClickMobEvent.LJJLIIIJJIZ(String.valueOf(lValueOf));
        SearchMixFeed searchMixFeed = this.s;
        if (searchMixFeed == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
            searchMixFeed = null;
        }
        searchResultClickMobEvent.LJJLIIJ(Integer.valueOf(searchMixFeed.parentRank));
        searchResultClickMobEvent.LJJIJIIJI("general_search");
        if (z2) {
            str = "click_live_goods";
        } else {
            str = "click_live_info";
        }
        searchResultClickMobEvent.LJJI("aladdin_button_type", str);
        SearchLiveCommodityBottomBar searchLiveCommodityBottomBar = this.r;
        SearchMixFeed searchMixFeed2 = this.s;
        if (searchMixFeed2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
            searchMixFeed2 = null;
        }
        searchLiveCommodityBottomBar.getClass();
        searchResultClickMobEvent.LJJI("search_label_name", SearchLiveCommodityBottomBar.LIZ(searchMixFeed2));
        Intrinsics.checkNotNull(searchResultClickMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent");
        searchResultClickMobEvent.LJJI("ec_card_status", ProfileManager.VERSION);
        searchResultClickMobEvent.appendExtraParams(itemMobParamLJJJIL.LJJJIL);
        SearchResultClickMobEvent searchResultClickMobEvent2 = searchResultClickMobEvent;
        Aweme aweme3 = this.k;
        if (aweme3 != null && aweme3.isAd()) {
            Aweme aweme4 = this.k;
            if (aweme4 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme4)) != null && awemeRawAdLIZIZ.isSearchFirstLocalLiveAd()) {
                AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(this.k);
                Intrinsics.checkNotNull(searchResultClickMobEvent2);
                AdEventUtil adEventUtil = AdEventUtil.INSTANCE;
                Aweme aweme5 = this.k;
                if (aweme5 != null) {
                    awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme5);
                } else {
                    awemeRawAdLIZIZ2 = null;
                }
                C876050YIe.LIZIZ(awemeRawAdLIZIZ3, searchResultClickMobEvent2, adEventUtil.getAdEventTokenType(awemeRawAdLIZIZ2, "live_ing_ad_local"));
                searchResultClickMobEvent2.LIZLLL("button_type", "click_into_live");
                searchResultClickMobEvent2.LJLLJ("aweme_live");
                searchResultClickMobEvent2.LJLLI("0");
                Aweme aweme6 = this.k;
                if (aweme6 != null) {
                    creativeIdStr = aweme6.getGroupId();
                }
                searchResultClickMobEvent2.LJLLILLLL(creativeIdStr);
            } else {
                AwemeRawAd awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(this.k);
                Intrinsics.checkNotNull(searchResultClickMobEvent2);
                C876050YIe.LIZIZ(awemeRawAdLIZIZ4, searchResultClickMobEvent2, "person_ad");
                searchResultClickMobEvent2.LJLLJ("live_ad");
                searchResultClickMobEvent2.LJLLI(ProfileManager.VERSION);
                AwemeRawAd awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(this.k);
                if (awemeRawAdLIZIZ5 != null) {
                    creativeIdStr = awemeRawAdLIZIZ5.getCreativeIdStr();
                }
                searchResultClickMobEvent2.LJLLILLLL(creativeIdStr);
            }
        } else {
            searchResultClickMobEvent2.LJLLJ("live");
        }
        searchResultClickMobEvent2.post();
        InterfaceC874720YDb interfaceC874720YDb = this.y;
        if (interfaceC874720YDb != null) {
            interfaceC874720YDb.LJFF(z2);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mixfeed.viewholder.SearchLiveWithCommoditySubCard
    public final void x2(SearchMixFeed searchMixFeed, ItemMobParam itemMobParam, AbstractC1023460cdB<?, ?> listModel) throws JSONException {
        String title;
        Room roomLIZ;
        int docType;
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(searchMixFeed, "searchMixFeed");
        Intrinsics.checkNotNullParameter(itemMobParam, "itemMobParam");
        Intrinsics.checkNotNullParameter(listModel, "listModel");
        super.x2(searchMixFeed, itemMobParam, listModel);
        if (SearchAdMonitorSetting.INSTANCE.isOpen()) {
            Aweme aweme = searchMixFeed.getAweme();
            C21403318ii c21403318ii = new C21403318ii(0, 0, null, null, 0, 0, null, null, null, 0, 0, 0, false, 0, false, 67108863);
            c21403318ii.LJIIZILJ = C887780YlR.LIZ(searchMixFeed);
            AdEventUtil adEventUtil = AdEventUtil.INSTANCE;
            if (searchMixFeed.getDocType() == 0) {
                docType = 3;
            } else {
                docType = searchMixFeed.getDocType();
            }
            Integer numValueOf = Integer.valueOf(c21403318ii.LJIIZILJ);
            Aweme aweme2 = searchMixFeed.getAweme();
            if (aweme2 != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2);
            } else {
                awemeRawAdLIZIZ = null;
            }
            c21403318ii.LJIJ = adEventUtil.getCardName(docType, numValueOf, awemeRawAdLIZIZ, true);
            c21403318ii.LIZIZ = C0YOZ.LIZ(AwemeRawAdExtensions.LIZIZ(searchMixFeed.getAweme()));
            C0YOZ.LJIIIIZZ(aweme, c21403318ii);
        }
        C876050YIe.LIZLLL(this.k, itemMobParam, 0);
        InterfaceC874720YDb interfaceC874720YDb = this.y;
        if (interfaceC874720YDb != null) {
            Aweme aweme3 = this.k;
            View view = this.itemView;
            if (aweme3 != null && (roomLIZ = AwemeUtilsKt.LIZ(aweme3)) != null) {
                title = roomLIZ.getTitle();
            } else {
                title = null;
            }
            interfaceC874720YDb.LIZIZ(view, aweme3, title);
        }
        InterfaceC874720YDb interfaceC874720YDb2 = this.y;
        if (interfaceC874720YDb2 != null) {
            interfaceC874720YDb2.LIZJ(this.itemView, this.k);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0YDY(View itemView, InterfaceC872300Y3t interfaceC872300Y3t, C0Y11 c0y11, a0 a0Var) {
        C876060YIf c876060YIfLJJ;
        C0Y9M dataProvider;
        super(itemView, interfaceC872300Y3t, c0y11, a0Var);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        ICommercialFlowFeedService iCommercialFlowFeedServiceLIZ = CommercialFlowFeedService.LIZ();
        if (iCommercialFlowFeedServiceLIZ != null) {
            c876060YIfLJJ = iCommercialFlowFeedServiceLIZ.LJJ();
        } else {
            c876060YIfLJJ = null;
        }
        this.y = c876060YIfLJJ;
        SearchViewCheckShowService.LJI().LIZLLL(itemView, new Runnable() { // from class: X.0YDa
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC874720YDb interfaceC874720YDb = this.a.y;
                if (interfaceC874720YDb != null) {
                    interfaceC874720YDb.LIZ();
                }
            }
        });
        SearchLiveView searchLiveViewW2 = w2();
        if (searchLiveViewW2 != null && (dataProvider = searchLiveViewW2.getDataProvider()) != null) {
            dataProvider.o = new AbstractC874830YDm() { // from class: X.0YDc
                @Override // X.AbstractC874830YDm, X.InterfaceC909250Zey
                public final void onFirstFrame() {
                    InterfaceC874720YDb interfaceC874720YDb = this.a.y;
                    if (interfaceC874720YDb != null) {
                        interfaceC874720YDb.LJ();
                    }
                }
            };
        }
    }
}
