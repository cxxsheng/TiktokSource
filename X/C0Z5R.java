package X;

import android.os.Message;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.preload.AdLandPagePreloadServiceImpl;
import com.ss.android.ugc.aweme.ad.preload.PreloadAdWebHelper;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.commercialize.search.service.SearchAdDataService;
import com.ss.android.ugc.aweme.commercialize.utils.SearchAdDataUtils;
import com.ss.android.ugc.aweme.commercialize.utils.SearchCpmIntoFeedRefreshUtil;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel;
import com.ss.android.ugc.aweme.discover.model.QueryCorrectInfo;
import com.ss.android.ugc.aweme.discover.model.SearchAwemeFeed;
import com.ss.android.ugc.aweme.discover.model.SearchAwemeFeedList;
import com.ss.android.ugc.aweme.discover.service.IHotSpotFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.search.SearchMergedLogData;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchVideoCachalotFixConSearchIdAB;
import com.ss.android.ugc.aweme.search.filter.FilterOption;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.op.standard.SearchVideoListRequest;
import com.ss.android.ugc.aweme.settings.SearchBcmChainSettings;
import java.util.ArrayList;
import java.util.List;
import kotlin.reflect.KProperty;

/* renamed from: X.0Z5R, reason: invalid class name */
/* loaded from: classes15.dex */
public class C0Z5R extends AbstractC897200Z1n<SearchAwemeFeed, SearchAwemeFeedList> implements C0LMX {
    public int b;
    public int c;
    public String a = "video_search";
    public final boolean d = ComplianceServiceProvider.businessService().isGuestMode();

    @Override // X.AbstractC897200Z1n
    public final int LJJJJJ() {
        return 4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        T t2 = this.mData;
        if (t2 != 0 && ((SearchAwemeFeedList) t2).hasMore()) {
            return true;
        }
        return false;
    }

    @Override // X.C0LMX
    public final List<Aweme> getAwemeList() {
        AwemeRawAd awemeRawAdLIZIZ;
        List<SearchAwemeFeed> items = getItems();
        if (items == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (SearchAwemeFeed searchAwemeFeed : items) {
            if (searchAwemeFeed.getAweme() != null) {
                Aweme aweme = searchAwemeFeed.getAweme();
                if (aweme.isAd() && C861680XkR.LIZ() && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getLogExtra() != null && awemeRawAdLIZIZ.getCreativeIdStr() != null) {
                    SearchMergedLogData searchMergedLogData = new SearchMergedLogData();
                    searchMergedLogData.LJ("pipeline_version", ProfileManager.VERSION);
                    searchMergedLogData.LJ("search_result_id", awemeRawAdLIZIZ.getCreativeIdStr());
                    searchMergedLogData.LJ("value", awemeRawAdLIZIZ.getCreativeIdStr());
                    aweme.setSearchLogData(searchMergedLogData);
                }
                arrayList.add(searchAwemeFeed.getAweme());
            }
        }
        return arrayList;
    }

    @Override // X.C0G80, com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        super.handleMsg(message);
    }

    @Override // X.AbstractC897200Z1n, X.C0G80
    public final boolean checkParams(Object... objArr) {
        if (super.checkParams(objArr) && objArr.length >= 2 && (objArr[1] instanceof C0Z5N)) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... objArr) {
        if (objArr.length >= 2) {
            Object obj = objArr[1];
            if (obj instanceof C0Z5N) {
                LJJZZI((C0Z5N) obj, false);
            }
        }
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... objArr) {
        if (objArr.length >= 2) {
            Object obj = objArr[1];
            if (obj instanceof C0Z5N) {
                LJJZZI((C0Z5N) obj, true);
            }
        }
    }

    @Override // X.AbstractC897200Z1n, X.C0G80
    /* renamed from: LJJLL, reason: merged with bridge method [inline-methods] */
    public final void handleData(SearchAwemeFeedList searchAwemeFeedList) {
        try {
            LJJZ(searchAwemeFeedList);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.d.pre.sea163", "hd", "java/lang/Throwable", ProfileManager.VERSION);
            C0Z5W c0z5wLIZ = C888730Ymy.LIZ(hashCode(), C888370YmO.class);
            c0z5wLIZ.LJFF();
            c0z5wLIZ.LJ(this);
            c0z5wLIZ.LJI(new C0Z5Z() { // from class: X.0Z5U
                @Override // X.C0Z5Y
                public final void LIZIZ(Throwable th2) {
                    this.LIZIZ.mData = null;
                }
            });
            c0z5wLIZ.LIZLLL(th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJZ(SearchAwemeFeedList searchAwemeFeedList) {
        boolean z;
        int size;
        int size2;
        String searchAdFeedExtra;
        String adInfoList;
        List<SearchAwemeFeed> list;
        if (searchAwemeFeedList != 0) {
            if (searchAwemeFeedList.serverTimeCost != null) {
                C1182980gmT c1182980gmT = C1182980gmT.LIZ;
                C1182980gmT.LJIIIIZZ(LJJJJI()).LJJLIIIJ = searchAwemeFeedList.serverTimeCost;
            }
            if (searchAwemeFeedList.getQueryCorrectInfo() != null) {
                if (searchAwemeFeedList.getGuideSearchWordList() != null) {
                    searchAwemeFeedList.getGuideSearchWordList().clear();
                }
                if (LJJIIZ() != null) {
                    LJJIIZ().clear();
                }
                if (searchAwemeFeedList.LJJLIIIIJ() != null) {
                    searchAwemeFeedList.LJJLI();
                }
                if (LJJIIZ() != null) {
                    ((ISearchBusinessModel) this.mData).LJJLI();
                }
            }
        }
        super.handleData(searchAwemeFeedList);
        boolean z2 = true;
        if (this.mListQueryType == 1) {
            this.c = 0;
        }
        if (searchAwemeFeedList != 0 && !CollectionUtils.isEmpty(searchAwemeFeedList.awemeFeeds)) {
            z = false;
        } else {
            z = true;
        }
        this.mIsNewDataEmpty = z;
        if (!z) {
            List<Aweme> awemeList = searchAwemeFeedList.getAwemeList();
            if (!CollectionUtils.isEmpty(awemeList)) {
                ArrayList arrayList = new ArrayList();
                for (Aweme aweme : awemeList) {
                    if (C1975207hj.LIZ(aweme)) {
                        ((C788050Uoy) C21400218iD.LJ()).LIZIZ(aweme, true);
                        arrayList.add(AwemeRawAdExtensions.LIZIZ(aweme));
                    }
                }
                AdLandPagePreloadServiceImpl.LJIILL().LIZLLL();
                PreloadAdWebHelper.LIZ.LJII(arrayList);
            }
            List<SearchAwemeFeed> list2 = searchAwemeFeedList.awemeFeeds;
            int i = this.c;
            if (i < 3) {
                IHotSpotFeedService.Companion.getClass();
                this.c = i + C1331610keC.LIZJ.LIZIZ(3 - this.c, awemeList);
            }
            T t2 = this.mData;
            if (t2 != 0 && (list = ((SearchAwemeFeedList) t2).awemeFeeds) != null) {
                size2 = list.size();
            } else {
                size2 = 0;
            }
            int size3 = list2.size();
            int i2 = 0;
            while (true) {
                searchAdFeedExtra = "";
                if (i2 >= size3) {
                    break;
                }
                SearchAwemeFeed searchAwemeFeed = list2.get(i2);
                searchAwemeFeed.setRequestId(LJJJ());
                Aweme aweme2 = searchAwemeFeed.getAweme();
                if (searchAwemeFeed.getAweme() != null) {
                    if (!C1975207hj.LIZ(searchAwemeFeedList.awemeFeeds.get(i2).getAweme())) {
                        int size4 = getItems().size();
                        String aid = searchAwemeFeedList.awemeFeeds.get(i2).getAweme().getAid();
                        if (!TextUtils.isEmpty(searchAwemeFeedList.getLogPb().getImprId())) {
                            searchAdFeedExtra = searchAwemeFeedList.getLogPb().getImprId();
                        }
                        ItemMobParam.LJLIL.getClass();
                        ItemMobParam itemMobParam = new ItemMobParam();
                        itemMobParam.LJIJ(LJJIJIL());
                        itemMobParam.LJJIJIIJIL = LJJJJIZL();
                        itemMobParam.LJIIZILJ = size4 + i2;
                        itemMobParam.LJJIJIIJI = searchAwemeFeedList.LJIJJ().getAdInfoList();
                        itemMobParam.LJII = "search_result";
                        itemMobParam.LJIIZILJ(searchAdFeedExtra);
                        SearchAdDataService.LJI().LJ(aid, SearchAdDataUtils.getAdExtraData(itemMobParam, aid));
                    }
                    Aweme awemeLLIIIZ = AwemeService.LJIJI().LLIIIZ(aweme2);
                    awemeLLIIIZ.setRequestId(LJJJ());
                    IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(awemeLLIIIZ.getAid());
                    sb.append(9);
                    iRequestIdServiceLJ.LIZJ(i2 + size2, StringBuilderCache.release(sb), LJJJ());
                    searchAwemeFeed.setAweme(awemeLLIIIZ);
                    awemeLLIIIZ.setAwemePosition(i2);
                }
                i2++;
            }
            if (searchAwemeFeedList.LJIJJ() == null) {
                adInfoList = "";
            } else {
                adInfoList = searchAwemeFeedList.LJIJJ().getAdInfoList();
            }
            if (searchAwemeFeedList.LJIJJ() != null) {
                searchAdFeedExtra = searchAwemeFeedList.LJIJJ().getSearchAdFeedExtra();
            }
            SearchCpmIntoFeedRefreshUtil searchCpmIntoFeedRefreshUtil = SearchCpmIntoFeedRefreshUtil.LIZ;
            String str = this.a;
            String strLJJIJIL = LJJIJIL();
            String strLJJJ = LJJJ();
            searchCpmIntoFeedRefreshUtil.getClass();
            SearchCpmIntoFeedRefreshUtil.LIZIZ(str, strLJJIJIL, strLJJJ, adInfoList, searchAdFeedExtra);
            int i3 = this.mListQueryType;
            if (i3 != 1) {
                if (i3 == 4) {
                    LJIIZILJ(null, list2);
                    ((SearchAwemeFeedList) this.mData).getAwemeList().addAll(awemeList);
                    SearchAwemeFeedList searchAwemeFeedList2 = (SearchAwemeFeedList) this.mData;
                    if (!searchAwemeFeedList.hasMore() || !((SearchAwemeFeedList) this.mData).hasMore()) {
                        z2 = false;
                    }
                    searchAwemeFeedList2.setHasMore(z2);
                    ((SearchAwemeFeedList) this.mData).setCursor(searchAwemeFeedList.getCursor());
                    ((SearchAwemeFeedList) this.mData).backtrace = searchAwemeFeedList.backtrace;
                }
            } else {
                this.mData = searchAwemeFeedList;
                searchAwemeFeedList.setAwemeList(awemeList);
                LJJLIIIJ(null, list2);
            }
        } else {
            if (this.mListQueryType == 1) {
                this.mData = searchAwemeFeedList;
                LJIL(null);
            }
            T t3 = this.mData;
            if (t3 != 0) {
                ((SearchAwemeFeedList) t3).setHasMore(false);
            }
        }
        C1184960gpf c1184960gpfLIZIZ = C1184950gpe.LIZIZ(LJJJJI());
        if (searchAwemeFeedList != 0 && !CollectionUtils.isEmpty(searchAwemeFeedList.awemeFeeds)) {
            size = searchAwemeFeedList.awemeFeeds.size();
        } else {
            size = 0;
        }
        c1184960gpfLIZIZ.LIZJ(size);
        c1184960gpfLIZIZ.LIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJZZI(C0Z5N c0z5n, boolean z) {
        String strLJJIJIL;
        int cursor;
        int i;
        String fallbackSearchIdIfNeed;
        String strLIZIZ;
        String option;
        String option2;
        String option3;
        T t2;
        String option4;
        this.option = C1179720ghD.LIZ(c0z5n.LJIIJJI);
        String str = "";
        QueryCorrectInfo queryCorrectInfo = null;
        if (!LJJLJLI() && TextUtils.isEmpty(c0z5n.LIZIZ)) {
            strLJJIJIL = null;
        } else {
            strLJJIJIL = c0z5n.LIZIZ;
            if (LJJLJLI()) {
                strLJJIJIL = LJJIJIL();
            } else if (strLJJIJIL == null) {
                strLJJIJIL = "";
            }
        }
        SearchVideoListRequest searchVideoListRequest = new SearchVideoListRequest(strLJJIJIL);
        int i2 = c0z5n.LJIIJ;
        C1183900gnx c1183900gnx = searchVideoListRequest.LJI;
        KProperty<?>[] kPropertyArr = SearchVideoListRequest.LJIJ;
        c1183900gnx.setValue(searchVideoListRequest, kPropertyArr[4], Integer.valueOf(i2));
        searchVideoListRequest.LJII.setValue(searchVideoListRequest, kPropertyArr[5], Integer.valueOf(C1179720ghD.LIZIZ(c0z5n.LJIIJJI)));
        searchVideoListRequest.LIZJ = c0z5n.LJIIIZ;
        if (z) {
            i = c0z5n.LIZJ;
            if (i <= 0) {
                i = 12;
            }
            searchVideoListRequest.LJIILLIIL.setValue(searchVideoListRequest, kPropertyArr[15], 1);
            if (SearchBcmChainSettings.LIZ()) {
                strLIZIZ = C1211500hWT.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            fallbackSearchIdIfNeed = "";
            cursor = 0;
        } else {
            if (isDataEmpty()) {
                cursor = 0;
            } else {
                cursor = ((SearchAwemeFeedList) this.mData).getCursor();
            }
            i = c0z5n.LIZJ;
            if (i <= 0) {
                i = 12;
            }
            fallbackSearchIdIfNeed = SearchVideoCachalotFixConSearchIdAB.INSTANCE.getFallbackSearchIdIfNeed(cursor, LJJJJ(), (SearchAwemeFeedList) this.mData);
            strLIZIZ = null;
        }
        searchVideoListRequest.LJJIL(cursor);
        searchVideoListRequest.LJIILL(i);
        searchVideoListRequest.LJJIIZI(fallbackSearchIdIfNeed);
        if (SearchBcmChainSettings.LIZ()) {
            searchVideoListRequest.LJIIZILJ.setValue(searchVideoListRequest, kPropertyArr[19], strLIZIZ);
        }
        searchVideoListRequest.LJ.setValue(searchVideoListRequest, kPropertyArr[1], this.a);
        searchVideoListRequest.LJJIJIIJI(LJJJJIZL());
        FilterOption filterOption = this.option;
        String str2 = "0";
        if (filterOption == null || (option = filterOption.getOption("sort_type")) == null) {
            option = "0";
        }
        searchVideoListRequest.LJIIIIZZ.setValue(searchVideoListRequest, kPropertyArr[6], option);
        FilterOption filterOption2 = this.option;
        if (filterOption2 == null || (option2 = filterOption2.getOption("publish_time")) == null) {
            option2 = "0";
        }
        searchVideoListRequest.LJIIIZ.setValue(searchVideoListRequest, kPropertyArr[7], option2);
        FilterOption filterOption3 = this.option;
        if (filterOption3 == null || (option3 = filterOption3.getOption("filter_duration", "")) == null) {
            option3 = "";
        }
        searchVideoListRequest.LJIIJJI.setValue(searchVideoListRequest, kPropertyArr[9], option3);
        FilterOption filterOption4 = this.option;
        if (filterOption4 != null && (option4 = filterOption4.getOption("search_range")) != null) {
            str2 = option4;
        }
        searchVideoListRequest.LJIIJ.setValue(searchVideoListRequest, kPropertyArr[8], str2);
        searchVideoListRequest.LJIJ(LJJJIL());
        if (LJJJJI() != null) {
            queryCorrectInfo = LJJJJI().queryCorrectInfo;
        }
        searchVideoListRequest.LJJIIJZLJL(queryCorrectInfo);
        int[] iArrLIZ = C10K4.LIZ(100);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(iArrLIZ[0]);
        sb.append("_");
        sb.append(iArrLIZ[1]);
        String strRelease = StringBuilderCache.release(sb);
        int[] iArrLIZ2 = C10K4.LIZ(201);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(iArrLIZ2[0]);
        sb2.append("_");
        sb2.append(iArrLIZ2[1]);
        String strRelease2 = StringBuilderCache.release(sb2);
        if (!this.d) {
            if (z && TextUtils.equals("switch_tab", LJJJJIZL())) {
                searchVideoListRequest.LJJIIJ(c0z5n.LIZLLL);
                searchVideoListRequest.LJJIJIIJIL(c0z5n.LJIIIIZZ);
            }
            searchVideoListRequest.LJJIII(c0z5n.LJ);
            if (!TextUtils.isEmpty(c0z5n.LJII)) {
                searchVideoListRequest.LJIL(c0z5n.LJII);
                searchVideoListRequest.LJJ(c0z5n.LJI);
            }
            searchVideoListRequest.LJIJJLI(c0z5n.LJFF);
            searchVideoListRequest.LJFF.setValue(searchVideoListRequest, kPropertyArr[3], Integer.valueOf(LJJIIZI()));
            if (cursor != 0 && (t2 = this.mData) != 0) {
                str = ((SearchAwemeFeedList) t2).backtrace;
            }
            searchVideoListRequest.LJIIL.setValue(searchVideoListRequest, kPropertyArr[10], str);
            searchVideoListRequest.LJIILIIL.setValue(searchVideoListRequest, kPropertyArr[11], strRelease);
            searchVideoListRequest.LJIILJJIL.setValue(searchVideoListRequest, kPropertyArr[12], strRelease2);
            searchVideoListRequest.LJIILL.setValue(searchVideoListRequest, kPropertyArr[13], Integer.valueOf(this.b));
        }
        LJJ(new C897230Z1q(searchVideoListRequest), z);
    }
}
