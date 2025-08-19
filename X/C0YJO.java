package X;

import android.os.SystemClock;
import android.view.View;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.model.AdEventData;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.discover.alading.video.SearchVideoItemDelegate;
import com.ss.android.ugc.aweme.discover.mixfeed.player.video.SearchVideoView;
import com.ss.android.ugc.aweme.discover.model.Commodity;
import com.ss.android.ugc.aweme.discover.model.HashTag;
import com.ss.android.ugc.aweme.discover.model.MarketRecommendInfo;
import com.ss.android.ugc.aweme.discover.model.OrderInfo;
import com.ss.android.ugc.aweme.discover.model.ProductRecommendInfo;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchShopWindowControlInfo;
import com.ss.android.ugc.aweme.discover.model.SeedInfo;
import com.ss.android.ugc.aweme.discover.model.ShopInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider;
import com.ss.android.ugc.aweme.search.mob.SearchResultClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchStatisticsMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0YJO, reason: invalid class name */
/* loaded from: classes15.dex */
public abstract class C0YJO extends AbsSearchViewHolder implements InterfaceC877010YLw, InterfaceC2422821JmH, InterfaceC872480Y4l {
    public final SearchVideoView h;
    public final SmartImageView i;
    public final InterfaceC872300Y3t j;
    public final C0Y11 k;
    public final InterfaceC872480Y4l l;

    /* renamed from: m, reason: collision with root package name */
    public final String f2580m;
    public List<String> n;
    public List<String> o;
    public SearchAggregateCommodity p;
    public ProductRecommendInfo q;
    public int r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public String f2581t;
    public long u;
    public SearchResultParam v;

    @Override // X.InterfaceC872110Y3a
    public final void LJIIIIZZ() {
        this.l.LJIIIIZZ();
    }

    @Override // X.InterfaceC872110Y3a
    public final void LJIIIZ() {
        this.l.LJIIIZ();
    }

    @Override // X.InterfaceC2422821JmH
    public boolean LJJJJ(boolean z) {
        return false;
    }

    @Override // X.InterfaceC872480Y4l
    public final InterfaceC871950Y2k LJJJJL() {
        return this.l.LJJJJL();
    }

    @Override // X.InterfaceC872110Y3a
    public final void LJJLI() {
        this.l.LJJLI();
    }

    @Override // X.InterfaceC872480Y4l
    public final void LJJLL(InterfaceC871950Y2k interfaceC871950Y2k) {
        this.l.LJJLL(interfaceC871950Y2k);
    }

    @Override // X.InterfaceC2422821JmH
    public boolean LLLLZLLIL() {
        return false;
    }

    @Override // X.InterfaceC872480Y4l
    public final C873350Y7u e() {
        return this.l.e();
    }

    @Override // X.InterfaceC872480Y4l
    public final SearchVideoDataProvider getDataProvider() {
        return this.l.getDataProvider();
    }

    @Override // X.InterfaceC877010YLw
    public View getItemView() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder
    public final boolean o2() {
        return true;
    }

    @Override // X.InterfaceC872110Y3a
    public final void onDestroy() {
        this.l.onDestroy();
    }

    public abstract void s2(SearchAggregateCommodity searchAggregateCommodity, int i);

    public int t2() {
        return 0;
    }

    public void LJJIL() {
        H2(null);
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder
    public ScrollStateObserver m2() {
        return e();
    }

    public String w2() {
        if (z2()) {
            return "ad";
        }
        return this.s;
    }

    public void A2() {
        C875470YFy c875470YFy = C0BNZ.g;
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        c875470YFy.getClass();
        C875470YFy.LIZIZ(itemView, true);
    }

    public final String v2() {
        Commodity commodity;
        MarketRecommendInfo marketInfo;
        String tokenType;
        SearchAggregateCommodity searchAggregateCommodity = this.p;
        if (searchAggregateCommodity != null && (commodity = searchAggregateCommodity.getCommodity()) != null && (marketInfo = commodity.getMarketInfo()) != null && (tokenType = marketInfo.getTokenType()) != null) {
            if (Intrinsics.areEqual(tokenType, "good_supermarket_pop") || Intrinsics.areEqual(tokenType, "good_supermarket_retail")) {
                return tokenType;
            }
            return "";
        }
        return "";
    }

    public final boolean z2() {
        AwemeRawAd awemeRawAd;
        SearchAggregateCommodity searchAggregateCommodity;
        AwemeRawAd awemeRawAd2;
        SearchAggregateCommodity searchAggregateCommodity2 = this.p;
        if (searchAggregateCommodity2 != null) {
            awemeRawAd = searchAggregateCommodity2.getAwemeRawAd();
        } else {
            awemeRawAd = null;
        }
        if (awemeRawAd == null || (searchAggregateCommodity = this.p) == null || (awemeRawAd2 = searchAggregateCommodity.getAwemeRawAd()) == null || awemeRawAd2.getAdStyleType() != 29 || !C861680XkR.LIZ()) {
            return false;
        }
        return true;
    }

    public String getTokenType() throws JSONException {
        Integer resultType;
        Integer resultType2;
        AwemeRawAd awemeRawAd;
        AdEventData adEventData;
        String tokenType;
        SearchAggregateCommodity searchAggregateCommodity = this.p;
        if (searchAggregateCommodity != null && (awemeRawAd = searchAggregateCommodity.getAwemeRawAd()) != null && (adEventData = awemeRawAd.getAdEventData()) != null && (tokenType = adEventData.getTokenType()) != null && tokenType.length() > 0) {
            return tokenType;
        }
        if (z2()) {
            return "commodity_ad";
        }
        SearchAggregateCommodity searchAggregateCommodity2 = this.p;
        if (searchAggregateCommodity2 != null && (resultType2 = searchAggregateCommodity2.getResultType()) != null) {
            if (resultType2.intValue() == 1) {
                if (v2().length() > 0) {
                    return v2();
                }
                return "commodity";
            }
            if (resultType2.intValue() == 2) {
                return UGCMonitor.TYPE_VIDEO;
            }
            if (resultType2.intValue() == 3) {
                return "ec_video";
            }
            if (resultType2.intValue() == 4) {
                return "ec_seed";
            }
            if (resultType2.intValue() == 5) {
                return "ec_hastag";
            }
            if (resultType2.intValue() == 6) {
                return "live_ing";
            }
            if (resultType2.intValue() == 8) {
                return "my_order";
            }
            if (resultType2.intValue() == 34) {
                return "banner";
            }
            if (resultType2.intValue() == 41) {
                return "aweme_image";
            }
        }
        JSONObject jSONObject = new JSONObject();
        SearchAggregateCommodity searchAggregateCommodity3 = this.p;
        if (searchAggregateCommodity3 != null) {
            resultType = searchAggregateCommodity3.getResultType();
        } else {
            resultType = null;
        }
        jSONObject.put("token_type", resultType);
        ApmAgent.monitorEvent("ec_search_token_monitor", jSONObject, null, null);
        return "";
    }

    public String u2() {
        Integer resultType;
        Map<String, Object> logInfo;
        Object obj;
        OrderInfo orderInfo;
        Aweme aweme;
        Aweme aweme2;
        HashTag tagInfo;
        SeedInfo seedInfo;
        Aweme aweme3;
        Aweme aweme4;
        Commodity commodity;
        AwemeRawAd awemeRawAd;
        if (z2()) {
            SearchAggregateCommodity searchAggregateCommodity = this.p;
            if (searchAggregateCommodity == null || (awemeRawAd = searchAggregateCommodity.getAwemeRawAd()) == null) {
                return null;
            }
            return awemeRawAd.getCreativeIdStr();
        }
        SearchAggregateCommodity searchAggregateCommodity2 = this.p;
        if (searchAggregateCommodity2 != null && (resultType = searchAggregateCommodity2.getResultType()) != null) {
            if (resultType.intValue() == 1) {
                SearchAggregateCommodity searchAggregateCommodity3 = this.p;
                if (searchAggregateCommodity3 == null || (commodity = searchAggregateCommodity3.getCommodity()) == null) {
                    return null;
                }
                return commodity.getGid();
            }
            if (resultType.intValue() == 2) {
                SearchAggregateCommodity searchAggregateCommodity4 = this.p;
                if (searchAggregateCommodity4 == null || (aweme4 = searchAggregateCommodity4.getAweme()) == null) {
                    return null;
                }
                return aweme4.getAid();
            }
            if (resultType.intValue() == 3) {
                SearchAggregateCommodity searchAggregateCommodity5 = this.p;
                if (searchAggregateCommodity5 == null || (aweme3 = searchAggregateCommodity5.getAweme()) == null) {
                    return null;
                }
                return aweme3.getAid();
            }
            if (resultType.intValue() == 4) {
                SearchAggregateCommodity searchAggregateCommodity6 = this.p;
                if (searchAggregateCommodity6 == null || (seedInfo = searchAggregateCommodity6.getSeedInfo()) == null) {
                    return null;
                }
                return seedInfo.getSeedId();
            }
            if (resultType.intValue() == 5) {
                SearchAggregateCommodity searchAggregateCommodity7 = this.p;
                if (searchAggregateCommodity7 == null || (tagInfo = searchAggregateCommodity7.getTagInfo()) == null) {
                    return null;
                }
                return tagInfo.getHashTagId();
            }
            if (resultType.intValue() == 6) {
                SearchAggregateCommodity searchAggregateCommodity8 = this.p;
                if (searchAggregateCommodity8 == null || (aweme2 = searchAggregateCommodity8.getAweme()) == null) {
                    return null;
                }
                return aweme2.getGroupId();
            }
            if (resultType.intValue() == 41) {
                SearchAggregateCommodity searchAggregateCommodity9 = this.p;
                if (searchAggregateCommodity9 == null || (aweme = searchAggregateCommodity9.getAweme()) == null) {
                    return null;
                }
                return aweme.getAid();
            }
            if (resultType.intValue() == 8) {
                SearchAggregateCommodity searchAggregateCommodity10 = this.p;
                if (searchAggregateCommodity10 == null || (orderInfo = searchAggregateCommodity10.getOrderInfo()) == null) {
                    return null;
                }
                return orderInfo.getId();
            }
            if (resultType.intValue() == 34) {
                SearchAggregateCommodity searchAggregateCommodity11 = this.p;
                if (searchAggregateCommodity11 == null || (logInfo = searchAggregateCommodity11.getLogInfo()) == null || (obj = logInfo.get("search_result_id")) == null) {
                    return null;
                }
                return obj.toString();
            }
            return "";
        }
        return "";
    }

    public void x0(List<String> list) {
        this.o = list;
    }

    @Override // X.InterfaceC872110Y3a
    public final void LJLJLLL(long j) {
        SearchVideoView searchVideoView = this.h;
        if (searchVideoView != null) {
            searchVideoView.getCore();
        }
    }

    @Override // X.InterfaceC877010YLw
    public final void LLIILII(SearchResultParam searchResultParam) {
        Intrinsics.checkNotNullParameter(searchResultParam, "searchResultParam");
        this.v = searchResultParam;
    }

    public final void F2(Map<String, ? extends Object> map) {
        SearchAggregateCommodity searchAggregateCommodity;
        Map mapLIZ;
        AwemeRawAd awemeRawAdLIZIZ;
        Aweme aweme;
        Aweme aweme2;
        AwemeRawAd awemeRawAdLIZIZ2;
        String creativeIdStr;
        Aweme aweme3;
        mobClick("click_cart", null, map);
        SearchAggregateCommodity searchAggregateCommodity2 = this.p;
        if ((searchAggregateCommodity2 != null && (aweme3 = searchAggregateCommodity2.getAweme()) != null && AwemeRawAdExtensions.LIZIZ(aweme3) != null) || ((searchAggregateCommodity = this.p) != null && searchAggregateCommodity.getAwemeRawAd() != null)) {
            SearchAggregateCommodity searchAggregateCommodity3 = this.p;
            if (searchAggregateCommodity3 != null && (aweme2 = searchAggregateCommodity3.getAweme()) != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && (creativeIdStr = awemeRawAdLIZIZ2.getCreativeIdStr()) != null) {
                mapLIZ = C21403418ij.LIZ(creativeIdStr);
            } else {
                mapLIZ = null;
            }
            IAdLogService iAdLogServiceLIZIZ = C21400218iD.LIZIZ();
            SearchAggregateCommodity searchAggregateCommodity4 = this.p;
            if (searchAggregateCommodity4 != null && (aweme = searchAggregateCommodity4.getAweme()) != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            } else {
                awemeRawAdLIZIZ = null;
            }
            C19818112Zc c19818112ZcLJ = iAdLogServiceLIZIZ.LJ("result_ad", awemeRawAdLIZIZ, "click", null);
            c19818112ZcLJ.LIZLLL("cart", "refer");
            c19818112ZcLJ.LIZ(mapLIZ);
            c19818112ZcLJ.LJIIIZ();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00db A[PHI: r1
      0x00db: PHI (r1v8 java.util.Map<java.lang.String, java.lang.Object>) = (r1v7 java.util.Map<java.lang.String, java.lang.Object>), (r1v24 java.util.Map<java.lang.String, java.lang.Object>) binds: [B:39:0x00b5, B:41:0x00d9] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void H2(java.lang.String r9) {
        /*
            Method dump skipped, instructions count: 452
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0YJO.H2(java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void x2(com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent<?> r8) {
        /*
            Method dump skipped, instructions count: 477
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0YJO.x2(com.ss.android.ugc.aweme.search.mob.BaseSearchResultMobEvent):void");
    }

    public void C2(String buttonType, String str) {
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        mobClick(buttonType, str, null);
    }

    public final void G2(String str, boolean z) {
        if (z) {
            this.u = SystemClock.uptimeMillis();
            I2(str, null);
        } else {
            if (this.u == 0) {
                return;
            }
            long jUptimeMillis = SystemClock.uptimeMillis() - this.u;
            if (jUptimeMillis < 0) {
                return;
            }
            this.u = 0L;
            I2(str, String.valueOf(jUptimeMillis));
        }
    }

    public final void I2(String str, String str2) {
        Aweme aweme;
        SearchShopWindowControlInfo controlInfo;
        SearchAggregateCommodity searchAggregateCommodity = this.p;
        String outPlayType = null;
        if (searchAggregateCommodity != null) {
            aweme = searchAggregateCommodity.getAweme();
        } else {
            aweme = null;
        }
        if (aweme != null) {
            SearchAggregateCommodity searchAggregateCommodity2 = this.p;
            if (searchAggregateCommodity2 != null && (controlInfo = searchAggregateCommodity2.getControlInfo()) != null) {
                outPlayType = controlInfo.getOutPlayType();
            }
            if (Intrinsics.areEqual(outPlayType, "replay")) {
                if (str2 == null) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", C0YNF.LIZLLL(getContext()));
                    eventMapBuilderNewBuilder.appendParam("search_id", LJJJIL().LJIIL);
                    eventMapBuilderNewBuilder.appendParam("search_result_id", u2());
                    eventMapBuilderNewBuilder.appendParam("video_id", str);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("explain_replay_video_play", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.discover.commodity.holder.SearchCommodityBaseViewHolder", "com.ss.android.ugc.aweme.discover.commodity.holder.SearchCommodityBaseViewHolder", "sendMobEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
                    return;
                }
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder2.appendParam("enter_from", C0YNF.LIZLLL(getContext()));
                eventMapBuilderNewBuilder2.appendParam("search_id", LJJJIL().LJIIL);
                eventMapBuilderNewBuilder2.appendParam("search_result_id", u2());
                eventMapBuilderNewBuilder2.appendParam("video_id", str);
                eventMapBuilderNewBuilder2.appendParam("video_play_time", str2);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("explain_replay_video_play_time", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.discover.commodity.holder.SearchCommodityBaseViewHolder", "com.ss.android.ugc.aweme.discover.commodity.holder.SearchCommodityBaseViewHolder", "sendMobEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
                return;
            }
        }
        if (str2 == null) {
            EventMapBuilder eventMapBuilderNewBuilder3 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder3.appendParam("enter_from", C0YNF.LIZLLL(getContext()));
            eventMapBuilderNewBuilder3.appendParam("search_id", LJJJIL().LJIIL);
            eventMapBuilderNewBuilder3.appendParam("search_result_id", u2());
            eventMapBuilderNewBuilder3.appendParam("video_id", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("commodity_video_play", eventMapBuilderNewBuilder3.builder(), "com.ss.android.ugc.aweme.discover.commodity.holder.SearchCommodityBaseViewHolder", "com.ss.android.ugc.aweme.discover.commodity.holder.SearchCommodityBaseViewHolder", "sendMobEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder4 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder4.appendParam("enter_from", C0YNF.LIZLLL(getContext()));
        eventMapBuilderNewBuilder4.appendParam("search_id", LJJJIL().LJIIL);
        eventMapBuilderNewBuilder4.appendParam("search_result_id", u2());
        eventMapBuilderNewBuilder4.appendParam("video_id", str);
        eventMapBuilderNewBuilder4.appendParam("video_play_time", str2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("commodity_play_time", eventMapBuilderNewBuilder4.builder(), "com.ss.android.ugc.aweme.discover.commodity.holder.SearchCommodityBaseViewHolder", "com.ss.android.ugc.aweme.discover.commodity.holder.SearchCommodityBaseViewHolder", "sendMobEvent", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C0YJO(View view, String str, int i) {
        SearchVideoItemDelegate searchVideoItemDelegate;
        String str2 = str;
        SearchVideoView searchVideoView = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        if ((i & 64) != 0) {
            searchVideoItemDelegate = new SearchVideoItemDelegate(searchVideoView, objArr4 == true ? 1 : 0, objArr3 == true ? 1 : 0, objArr2 == true ? 1 : 0, objArr == true ? 1 : 0, view);
        } else {
            searchVideoItemDelegate = null;
        }
        this(view, null, null, null, null, searchVideoItemDelegate, (i & 128) != 0 ? null : str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0050 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007c  */
    @Override // X.InterfaceC877010YLw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLZ(java.lang.String r5, int r6, com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r7) {
        /*
            r4 = this;
            java.lang.String r0 = "searchAggregateCommodity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r2 = 0
            r4.n = r2
            r4.o = r2
            r4.r = r6
            java.lang.String r1 = r7.getLevel()
            java.lang.String r0 = "nature_result"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L79
            java.lang.String r0 = "ec_result"
        L1f:
            r4.s = r0
            java.util.LinkedList<java.lang.ref.WeakReference<androidx.fragment.app.Fragment>> r0 = X.C0YVE.LIZ
            r0.peekLast()
            java.lang.Object r0 = r0.peekLast()
            java.lang.ref.Reference r0 = (java.lang.ref.Reference) r0
            if (r0 == 0) goto L51
            java.lang.Object r3 = r0.get()
            androidx.fragment.app.Fragment r3 = (androidx.fragment.app.Fragment) r3
            if (r3 == 0) goto L52
            boolean r1 = r3.isDetached()
            r0 = 1
            if (r1 != r0) goto L52
        L3d:
            java.lang.String r1 = X.C1176270gbe.LIZLLL()
            r4.f2581t = r1
            X.0Ycn r0 = X.C1972707hK.LIZ
            r0.LIZIZ(r1)
        L48:
            com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r0 = r4.p
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)
            if (r0 == 0) goto L7c
            return
        L51:
            r3 = r2
        L52:
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.search.common.ECSearchFragment
            if (r0 == 0) goto L3d
            com.ss.android.ugc.aweme.feed.model.LogPbBean r0 = r7.getLogPbBean()
            if (r0 == 0) goto L77
            java.lang.String r0 = r0.getImprId()
        L60:
            r4.f2581t = r0
            com.google.gson.Gson r1 = new com.google.gson.Gson
            r1.<init>()
            com.ss.android.ugc.aweme.feed.model.LogPbBean r0 = r7.getLogPbBean()
            if (r0 == 0) goto L75
            java.lang.String r0 = r0.getImprId()
        L71:
            com.bytedance.mt.protector.impl.GsonProtectorUtils.toJson(r1, r0)
            goto L48
        L75:
            r0 = r2
            goto L71
        L77:
            r0 = r2
            goto L60
        L79:
            java.lang.String r0 = "ec_recommend"
            goto L1f
        L7c:
            r4.p = r7
            com.ss.android.ugc.aweme.search.mob.ItemMobParam r0 = r4.LJJJIL()
            if (r0 == 0) goto Lc6
            java.lang.String r1 = r0.LJJJJJ
        L86:
            java.lang.String r0 = "single_column"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto La5
            com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r0 = r4.p
            if (r0 == 0) goto L9c
            com.ss.android.ugc.aweme.discover.model.Commodity r0 = r0.getCommodity()
            if (r0 == 0) goto L9c
            com.ss.android.ugc.aweme.discover.model.ProductRecommendInfo r2 = r0.getSingleRecommendInfo()
        L9c:
            r4.q = r2
            r4.A2()
            r4.s2(r7, r6)
            return
        La5:
            com.ss.android.ugc.aweme.search.mob.ItemMobParam r0 = r4.LJJJIL()
            if (r0 == 0) goto Lc4
            java.lang.String r1 = r0.LJJJJJ
        Lad:
            java.lang.String r0 = "double"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L9c
            com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity r0 = r4.p
            if (r0 == 0) goto L9c
            com.ss.android.ugc.aweme.discover.model.Commodity r0 = r0.getCommodity()
            if (r0 == 0) goto L9c
            com.ss.android.ugc.aweme.discover.model.ProductRecommendInfo r2 = r0.getRecommendInfo()
            goto L9c
        Lc4:
            r1 = r2
            goto Lad
        Lc6:
            r1 = r2
            goto L86
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0YJO.LJLZ(java.lang.String, int, com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity):void");
    }

    public void mobClick(String buttonType, String str, Map<String, ? extends Object> map) {
        String strJoinToString$default;
        String str2;
        String gid;
        String shopId;
        Commodity commodity;
        ProductRecommendInfo recommendInfo;
        ShopInfo shopInfo;
        Commodity commodity2;
        ProductRecommendInfo recommendInfo2;
        ShopInfo shopInfo2;
        Commodity commodity3;
        Commodity commodity4;
        Object obj;
        String str3;
        Commodity commodity5;
        ShopInfo singleShopInfo;
        Map<String, Object> extraInfoMap;
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        SearchResultClickMobEvent searchResultClickMobEventLIZIZ = C862750XmA.LIZIZ(LJJJIL());
        x2(searchResultClickMobEventLIZIZ);
        String storeId = null;
        if (Intrinsics.areEqual(v2(), "good_supermarket_pop")) {
            SearchAggregateCommodity searchAggregateCommodity = this.p;
            if (searchAggregateCommodity != null && (commodity5 = searchAggregateCommodity.getCommodity()) != null && (singleShopInfo = commodity5.getSingleShopInfo()) != null && (extraInfoMap = singleShopInfo.getExtraInfoMap()) != null) {
                obj = extraInfoMap.get("has_poi_distance");
            } else {
                obj = null;
            }
            if ((obj instanceof String) && (str3 = (String) obj) != null) {
                searchResultClickMobEventLIZIZ.LJJI("has_poi_distance", str3);
            }
        }
        String strLIZLLL = C0YNF.LIZLLL(getContext());
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        Map<String, String> mapLIZ = C1211470hWQ.LIZ(itemView, strLIZLLL);
        if (mapLIZ != null) {
            searchResultClickMobEventLIZIZ.appendExtraParams(mapLIZ);
        }
        searchResultClickMobEventLIZIZ.LJJI("button_type", buttonType);
        searchResultClickMobEventLIZIZ.LJJI("aladdin_button_type", str);
        List<String> list = this.n;
        if (list != null) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
        } else {
            strJoinToString$default = null;
        }
        searchResultClickMobEventLIZIZ.LJJI("service_info", strJoinToString$default);
        searchResultClickMobEventLIZIZ.LJZL(this.o);
        SearchAggregateCommodity searchAggregateCommodity2 = this.p;
        if (searchAggregateCommodity2 != null && (commodity4 = searchAggregateCommodity2.getCommodity()) != null && commodity4.getFreeChargeInfo() != null) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        searchResultClickMobEventLIZIZ.LJJI("is_free_charge", str2);
        Intrinsics.checkNotNull(searchResultClickMobEventLIZIZ, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.BaseMobEvent");
        searchResultClickMobEventLIZIZ.LJIL(map, false);
        if (LLLLZLLIL()) {
            searchResultClickMobEventLIZIZ.LJJI("is_autoplay", String.valueOf(Integer.valueOf(Intrinsics.areEqual(this.p, (Object) null) ? 1 : 0)));
        }
        searchResultClickMobEventLIZIZ.post();
        if (Intrinsics.areEqual(v2(), "good_supermarket_pop")) {
            SearchStatisticsMobEvent searchStatisticsMobEvent = new SearchStatisticsMobEvent("click_product_picture");
            searchStatisticsMobEvent.LJJJ(C0YNF.LJII(getContext()));
            C8398039t c8398039t = InterfaceC1992507kW.LIZ;
            searchStatisticsMobEvent.LJ("EVENT_ORIGIN_FEATURE", "TEMAI", c8398039t);
            searchStatisticsMobEvent.LJ("page_name", C0YNF.LIZLLL(getContext()), c8398039t);
            SearchAggregateCommodity searchAggregateCommodity3 = this.p;
            if (searchAggregateCommodity3 != null && (commodity3 = searchAggregateCommodity3.getCommodity()) != null) {
                gid = commodity3.getGid();
            } else {
                gid = null;
            }
            searchStatisticsMobEvent.LJ("product_id", gid, c8398039t);
            SearchAggregateCommodity searchAggregateCommodity4 = this.p;
            if (searchAggregateCommodity4 != null && (commodity2 = searchAggregateCommodity4.getCommodity()) != null && (recommendInfo2 = commodity2.getRecommendInfo()) != null && (shopInfo2 = recommendInfo2.getShopInfo()) != null) {
                shopId = shopInfo2.getShopId();
            } else {
                shopId = null;
            }
            searchStatisticsMobEvent.LJ("shop_id", shopId, c8398039t);
            SearchAggregateCommodity searchAggregateCommodity5 = this.p;
            if (searchAggregateCommodity5 != null && (commodity = searchAggregateCommodity5.getCommodity()) != null && (recommendInfo = commodity.getRecommendInfo()) != null && (shopInfo = recommendInfo.getShopInfo()) != null) {
                storeId = shopInfo.getStoreId();
            }
            searchStatisticsMobEvent.LJ("store_id", storeId, c8398039t);
            searchStatisticsMobEvent.LJ("button_type", buttonType, c8398039t);
            searchStatisticsMobEvent.post();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0YJO(View itemView, SearchVideoView searchVideoView, SmartImageView smartImageView, InterfaceC872300Y3t interfaceC872300Y3t, C0Y11 c0y11, InterfaceC872480Y4l mSearchVideoItemDelegate, String str) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mSearchVideoItemDelegate, "mSearchVideoItemDelegate");
        this.h = searchVideoView;
        this.i = smartImageView;
        this.j = interfaceC872300Y3t;
        this.k = c0y11;
        this.l = mSearchVideoItemDelegate;
        this.f2580m = str;
        itemView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0YHB
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View v) {
                InterfaceC872040Y2t core;
                Intrinsics.checkNotNullParameter(v, "v");
                SearchVideoView searchVideoView2 = this.a.h;
                if (searchVideoView2 != null && (core = searchVideoView2.getCore()) != null) {
                    SearchMediaCenter.LIZ.LJIILJJIL(core);
                }
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View v) {
                InterfaceC872040Y2t core;
                Intrinsics.checkNotNullParameter(v, "v");
                SearchVideoView searchVideoView2 = this.a.h;
                if (searchVideoView2 != null && (core = searchVideoView2.getCore()) != null) {
                    SearchMediaCenter.LIZ.LJIJ(core);
                }
            }
        });
        this.s = "ec_recommend";
    }
}
