package Y;

import X.C0YET;
import X.C1164630gIs;
import X.C1167320gND;
import X.C1167880gO7;
import X.C1167890gO8;
import X.C1168060gOP;
import X.C1168500gP7;
import X.C1168940gPp;
import X.C1169120gQ7;
import X.C1176270gbe;
import X.C1179810ghM;
import X.C1189180gwT;
import X.C1190290gyG;
import X.C1199820hDd;
import X.C1205550hMs;
import X.C1205590hMw;
import X.C1218180hhF;
import X.C1290820jaP;
import X.C1IUN;
import X.C21593519Vy;
import X.C218700m6;
import X.C3266018j;
import X.C562600LvD;
import X.C877210YMq;
import X.InterfaceC889820Yoj;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ability.GlobalPropsHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.google.gson.internal.ConstructorConstructor;
import com.google.gson.reflect.TypeToken;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.base.TraceEvent;
import com.ss.android.ugc.aweme.c2page.common.flow.RequestType;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2CardContext;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.discover.api.SuggestWordsApi;
import com.ss.android.ugc.aweme.discover.lynx.delegate.SearchIntermediateBulletDelegate;
import com.ss.android.ugc.aweme.discover.mob.ISearchContext;
import com.ss.android.ugc.aweme.discover.model.GuideSearchWord;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordResponse;
import com.ss.android.ugc.aweme.fe.method.feeds.pojo.FeedsResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.hubble.feed.model.C2MiddlePageInnerModel;
import com.ss.android.ugc.aweme.miniapp_api.api.MicroAppApi;
import com.ss.android.ugc.aweme.miniapp_api.model.SideBarCaptionResponse;
import com.ss.android.ugc.aweme.search.SearchCommand;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.text.presenter.AiTextMarkdownControlPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.monitor.AiCardRenderInfo;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.android.ugc.aweme.search.intermediate.dynamic.ability.SearchIntermediateComponentLoadedAbility;
import com.ss.android.ugc.aweme.search.intermediate.dynamic.ability.SearchIntermediateSuggestDataAbility;
import com.ss.android.ugc.aweme.search.mob.TrendingShowMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import com.ss.android.ugc.aweme.search.op.utils.SearchJson;
import com.ss.android.ugc.aweme.search.synthesis.SearchSynthesisFragment;
import com.ss.android.ugc.aweme.search.utils.DynamicTool;
import com.ss.android.ugc.aweme.search.vision.FindSimilarSearchResultFragment;
import com.ss.android.ugc.aweme.search.vision.PhotoSearchFragment;
import com.ss.android.ugc.aweme.search.vision.model.PhotoSearchModel;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel;
import com.ss.android.ugc.aweme.search.vision.model.data.SearchPhotoRequest;
import com.ss.android.ugc.aweme.search.vision.result.v1.FindSimilarSearchResultV1Fragment;
import com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchModelV1;
import com.ss.android.ugc.aweme.search.vision.result.v1.PhotoSearchV1Fragment;
import com.ss.android.ugc.aweme.search.vision.util.Utils;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public class ACallableS121S0200000_26 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;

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
            case 7:
                return call$7(this);
            case 8:
                return call$8(this);
            case 9:
                return call$9(this);
            case 10:
                return call$10(this);
            case 11:
                return call$11(this);
            case 12:
                return call$12(this);
            case 13:
                return call$13(this);
            case 14:
                return call$14(this);
            case 15:
                return call$15(this);
            case 16:
                return call$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return call$17(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS121S0200000_26 aCallableS121S0200000_26) {
        C1205550hMs.LJFF((C1205590hMw) aCallableS121S0200000_26.l0, (AiCardRenderInfo) aCallableS121S0200000_26.l1);
        return Unit.INSTANCE;
    }

    public static final Object call$6(ACallableS121S0200000_26 aCallableS121S0200000_26) {
        ConstructorConstructor constructorConstructor = C1290820jaP.LIZ;
        C1290820jaP.LIZ((TypeToken) aCallableS121S0200000_26.l0, (Class) aCallableS121S0200000_26.l1);
        return Unit.INSTANCE;
    }

    public static final Object call$15(ACallableS121S0200000_26 aCallableS121S0200000_26) {
        String strLJIIIIZZ = C1218180hhF.LJIIIIZZ((Context) aCallableS121S0200000_26.l0, (Bitmap) aCallableS121S0200000_26.l1, "visual_search/entrance_image");
        if (strLJIIIIZZ != null) {
            C1190290gyG.LIZ = strLJIIIIZZ;
            Fresco.getImagePipeline().evictFromCache(Uri.parse(strLJIIIIZZ));
        }
        return Unit.INSTANCE;
    }

    public static final Object call$17(ACallableS121S0200000_26 aCallableS121S0200000_26) {
        Boolean bool = Boolean.TRUE;
        Boolean boolValueOf = Boolean.valueOf(((Ref.BooleanRef) aCallableS121S0200000_26.l0).element);
        String distributeExtra = ((SideBarCaptionResponse) aCallableS121S0200000_26.l1).getDistributeExtra();
        if (distributeExtra == null) {
            distributeExtra = "";
        }
        return MicroAppApi.reportSideBarCaptionCallBack(bool, boolValueOf, distributeExtra);
    }

    public static final Object call$10(ACallableS121S0200000_26 aCallableS121S0200000_26) {
        int i = C218700m6.LIZ;
        if (i != 1) {
            if (i == 2) {
                SearchCommand.LIZJ((Uri) aCallableS121S0200000_26.l1, (SearchEnterParam) aCallableS121S0200000_26.l0);
            }
        } else if (C1168060gOP.LIZIZ((SearchEnterParam) aCallableS121S0200000_26.l0).LJII()) {
            SearchCommand.LIZJ((Uri) aCallableS121S0200000_26.l1, (SearchEnterParam) aCallableS121S0200000_26.l0);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$16(ACallableS121S0200000_26 aCallableS121S0200000_26) {
        Activity activity = (Activity) aCallableS121S0200000_26.l0;
        SearchEnterParam searchEnterParam = (SearchEnterParam) aCallableS121S0200000_26.l1;
        if (DynamicTool.LIZIZ()) {
            TraceEvent.beginSection(0L, "qqq#AnnieXCardTaskInBackground");
        }
        try {
            GlobalPropsHelper.INSTANCE.getPageGlobalPropsByActivity(activity);
            if (!C1168500gP7.LJFF(searchEnterParam)) {
                C1168940gPp.LIZ((FragmentActivity) activity);
            }
            return Unit.INSTANCE;
        } finally {
            if (DynamicTool.LIZIZ()) {
                TraceEvent.endSection(0L, "qqq#AnnieXCardTaskInBackground");
            }
        }
    }

    public static final Object call$4(ACallableS121S0200000_26 aCallableS121S0200000_26) {
        List<Aweme> arrayList;
        Aweme aweme = ((C2CardContext) aCallableS121S0200000_26.l0).l;
        if (aweme != null) {
            Intrinsics.checkNotNull(aweme);
            arrayList = CollectionsKt__CollectionsKt.mutableListOf(aweme);
        } else {
            arrayList = new ArrayList<>();
        }
        FeedsResponse feedsResponse = new FeedsResponse();
        feedsResponse.setList(arrayList);
        feedsResponse.setHasMore(true);
        C2MiddlePageInnerModel c2MiddlePageInnerModel = new C2MiddlePageInnerModel(feedsResponse);
        C562600LvD.LIZ = c2MiddlePageInnerModel;
        ((SmartRoute) aCallableS121S0200000_26.l1).open();
        c2MiddlePageInnerModel.mIsLoading = true;
        c2MiddlePageInnerModel.LJIILIIL(RequestType.LOAD_MORE);
        return Unit.INSTANCE;
    }

    public static final Object call$5(ACallableS121S0200000_26 aCallableS121S0200000_26) {
        String strOptString = ((JSONObject) aCallableS121S0200000_26.l0).optString("link_text");
        int iOptInt = ((JSONObject) aCallableS121S0200000_26.l0).optInt("link_index");
        AiTextMarkdownControlPresenter aiTextMarkdownControlPresenter = (AiTextMarkdownControlPresenter) aCallableS121S0200000_26.l1;
        Intrinsics.checkNotNull(strOptString);
        aiTextMarkdownControlPresenter.i0(iOptInt, strOptString, false);
        return Unit.INSTANCE;
    }

    public static final Object call$12(ACallableS121S0200000_26 aCallableS121S0200000_26) {
        PhotoEnterModel photoEnterModel;
        ((PhotoSearchFragment) aCallableS121S0200000_26.l0).EV((SearchPhotoRequest) aCallableS121S0200000_26.l1);
        if (Utils.LJIILLIIL(((PhotoSearchFragment) aCallableS121S0200000_26.l0).o)) {
            ((PhotoSearchFragment) aCallableS121S0200000_26.l0).HV();
        } else {
            C1189180gwT c1189180gwT = ((PhotoSearchFragment) aCallableS121S0200000_26.l0).o;
            if (c1189180gwT != null && (photoEnterModel = c1189180gwT.a) != null && photoEnterModel.getForbidBackgroundAnim()) {
                ((PhotoSearchFragment) aCallableS121S0200000_26.l0).AV();
            } else {
                ((PhotoSearchFragment) aCallableS121S0200000_26.l0).BV();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$14(ACallableS121S0200000_26 aCallableS121S0200000_26) {
        PhotoEnterModel photoEnterModel;
        ((PhotoSearchV1Fragment) aCallableS121S0200000_26.l0).EV((SearchPhotoRequest) aCallableS121S0200000_26.l1);
        if (Utils.LJIILLIIL(((PhotoSearchV1Fragment) aCallableS121S0200000_26.l0).o)) {
            ((PhotoSearchV1Fragment) aCallableS121S0200000_26.l0).HV();
        } else {
            C1189180gwT c1189180gwT = ((PhotoSearchV1Fragment) aCallableS121S0200000_26.l0).o;
            if (c1189180gwT != null && (photoEnterModel = c1189180gwT.a) != null && photoEnterModel.getForbidBackgroundAnim()) {
                ((PhotoSearchV1Fragment) aCallableS121S0200000_26.l0).AV();
            } else {
                ((PhotoSearchV1Fragment) aCallableS121S0200000_26.l0).BV();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS121S0200000_26 aCallableS121S0200000_26) {
        String strLIZJ;
        String enterSearchFrom;
        FragmentActivity fragmentActivity;
        if (((C1167880gO7) aCallableS121S0200000_26.l0).LJ) {
            Context context = ((SearchIntermediateBulletDelegate) aCallableS121S0200000_26.l1).a.getContext();
            SearchEnterParam searchEnterParam = null;
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                searchEnterParam = ((C1164630gIs) ViewModelProviders.of(fragmentActivity).get(C1164630gIs.class)).a;
            }
            SuggestWordsApi.LIZ.getClass();
            SuggestWordsApi suggestWordsApiLIZ = SuggestWordsApi.Companion.LIZ();
            SuggestWordResponse suggestWordResponseLIZ = ((C1167880gO7) aCallableS121S0200000_26.l0).LIZ();
            String str = "";
            if (suggestWordResponseLIZ == null || (strLIZJ = suggestWordResponseLIZ.LIZJ()) == null) {
                strLIZJ = "";
            }
            if (searchEnterParam != null && (enterSearchFrom = searchEnterParam.getEnterSearchFrom()) != null) {
                str = enterSearchFrom;
            }
            suggestWordsApiLIZ.searchTouchPrefetchAck(strLIZJ, str);
            C1167320gND.LIZ(searchEnterParam, (C1167880gO7) aCallableS121S0200000_26.l0);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS121S0200000_26 aCallableS121S0200000_26) {
        String strLIZJ;
        String enterSearchFrom;
        if (!C1167890gO8.LIZ && !C3266018j.LIZ && ((C1167880gO7) aCallableS121S0200000_26.l0).LJ) {
            SearchEnterParam searchEnterParam = ((C1164630gIs) ViewModelProviders.of(((C1169120gQ7) aCallableS121S0200000_26.l1).b).get(C1164630gIs.class)).a;
            SuggestWordsApi.LIZ.getClass();
            SuggestWordsApi suggestWordsApiLIZ = SuggestWordsApi.Companion.LIZ();
            SuggestWordResponse suggestWordResponseLIZ = ((C1167880gO7) aCallableS121S0200000_26.l0).LIZ();
            String str = "";
            if (suggestWordResponseLIZ == null || (strLIZJ = suggestWordResponseLIZ.LIZJ()) == null) {
                strLIZJ = "";
            }
            if (searchEnterParam != null && (enterSearchFrom = searchEnterParam.getEnterSearchFrom()) != null) {
                str = enterSearchFrom;
            }
            suggestWordsApiLIZ.searchTouchPrefetchAck(strLIZJ, str);
            C1167320gND.LIZ(searchEnterParam, (C1167880gO7) aCallableS121S0200000_26.l0);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$7(ACallableS121S0200000_26 aCallableS121S0200000_26) {
        Context context;
        String strLIZJ;
        String enterSearchFrom;
        FragmentActivity fragmentActivity;
        LynxView lynxView;
        if (!C1167890gO8.LIZ && ((C1167880gO7) aCallableS121S0200000_26.l0).LJ) {
            InterfaceC889820Yoj interfaceC889820YojLJIIJ = ((SearchIntermediateComponentLoadedAbility) aCallableS121S0200000_26.l1).LJIIJ();
            SearchEnterParam searchEnterParam = null;
            if (interfaceC889820YojLJIIJ != null && (lynxView = interfaceC889820YojLJIIJ.getLynxView()) != null) {
                context = lynxView.getContext();
            } else {
                context = null;
            }
            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                searchEnterParam = ((C1164630gIs) ViewModelProviders.of(fragmentActivity).get(C1164630gIs.class)).a;
            }
            SuggestWordsApi.LIZ.getClass();
            SuggestWordsApi suggestWordsApiLIZ = SuggestWordsApi.Companion.LIZ();
            SuggestWordResponse suggestWordResponseLIZ = ((C1167880gO7) aCallableS121S0200000_26.l0).LIZ();
            String str = "";
            if (suggestWordResponseLIZ == null || (strLIZJ = suggestWordResponseLIZ.LIZJ()) == null) {
                strLIZJ = "";
            }
            if (searchEnterParam != null && (enterSearchFrom = searchEnterParam.getEnterSearchFrom()) != null) {
                str = enterSearchFrom;
            }
            suggestWordsApiLIZ.searchTouchPrefetchAck(strLIZJ, str);
            C1167320gND.LIZ(((SearchIntermediateComponentLoadedAbility) aCallableS121S0200000_26.l1).LJIILLIIL(), (C1167880gO7) aCallableS121S0200000_26.l0);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS121S0200000_26 aCallableS121S0200000_26) {
        String queryId;
        TrendingShowMobEvent trendingShowMobEvent = new TrendingShowMobEvent();
        trendingShowMobEvent.LLIIL("guide_search");
        trendingShowMobEvent.LJZI(((C1179810ghM) aCallableS121S0200000_26.l0).getSearchPosition());
        trendingShowMobEvent.LJJIJIIJI(((C1179810ghM) aCallableS121S0200000_26.l0).getSearchPosition());
        C0YET c0yet = ISearchContext.LIZ;
        String searchLabel = ((C1179810ghM) aCallableS121S0200000_26.l0).getSearchLabel();
        c0yet.getClass();
        C0YET.LIZIZ(searchLabel);
        trendingShowMobEvent.LJJLIIIJ(C1176270gbe.LIZLLL());
        trendingShowMobEvent.LJJLIIJ(0);
        trendingShowMobEvent.LJZ(((C1179810ghM) aCallableS121S0200000_26.l0).getOriginalKeyword());
        C0YET.LIZIZ(((C1179810ghM) aCallableS121S0200000_26.l0).getSearchLabel());
        trendingShowMobEvent.LJJLL(C1176270gbe.LIZLLL());
        trendingShowMobEvent.LLIIJI(Integer.valueOf(((List) aCallableS121S0200000_26.l1).size()));
        GuideSearchWord guideSearchWord = (GuideSearchWord) CollectionsKt___CollectionsKt.firstOrNull((List) aCallableS121S0200000_26.l1);
        if (guideSearchWord != null) {
            queryId = guideSearchWord.getQueryId();
        } else {
            queryId = null;
        }
        trendingShowMobEvent.LJLLLLLL(queryId);
        trendingShowMobEvent.LJLLLL(((C1179810ghM) aCallableS121S0200000_26.l0).getOriginalKeyword());
        trendingShowMobEvent.LJLJLJ();
        trendingShowMobEvent.post();
        return Unit.INSTANCE;
    }

    public static final Object call$11(ACallableS121S0200000_26 aCallableS121S0200000_26) {
        String enterFrom;
        String enterMethod;
        String searchType;
        String searchChannel;
        String typeDetail;
        String enterMethod2;
        String enterFromSecond;
        SearchEnterParam searchEnterParamLJJJZ;
        PhotoEnterModel photoEnterModel;
        PhotoEnterModel photoEnterModel2;
        PhotoEnterModel photoEnterModel3;
        PhotoEnterModel photoEnterModel4;
        PhotoEnterModel photoEnterModel5;
        PhotoEnterModel photoEnterModel6;
        C1199820hDd.LJ = System.currentTimeMillis();
        C1189180gwT c1189180gwT = ((FindSimilarSearchResultFragment) aCallableS121S0200000_26.l0).h;
        if (c1189180gwT != null && (photoEnterModel6 = c1189180gwT.a) != null) {
            enterFrom = photoEnterModel6.getEnterFrom();
        } else {
            enterFrom = null;
        }
        C1199820hDd.LJJIIJZLJL = enterFrom;
        C1189180gwT c1189180gwT2 = ((FindSimilarSearchResultFragment) aCallableS121S0200000_26.l0).h;
        if (c1189180gwT2 != null && (photoEnterModel5 = c1189180gwT2.a) != null) {
            enterMethod = photoEnterModel5.getEnterMethod();
        } else {
            enterMethod = null;
        }
        C1199820hDd.LJJIIZ = enterMethod;
        C1189180gwT c1189180gwT3 = ((FindSimilarSearchResultFragment) aCallableS121S0200000_26.l0).h;
        if (c1189180gwT3 != null && (photoEnterModel4 = c1189180gwT3.a) != null) {
            searchType = photoEnterModel4.getSearchType();
        } else {
            searchType = null;
        }
        C1199820hDd.LJJIIZI = searchType;
        C1189180gwT c1189180gwT4 = ((FindSimilarSearchResultFragment) aCallableS121S0200000_26.l0).h;
        if (c1189180gwT4 != null && (photoEnterModel3 = c1189180gwT4.a) != null) {
            searchChannel = photoEnterModel3.getSearchChannel();
        } else {
            searchChannel = null;
        }
        C1199820hDd.LJJIJ = searchChannel;
        C1189180gwT c1189180gwT5 = ((FindSimilarSearchResultFragment) aCallableS121S0200000_26.l0).h;
        if (c1189180gwT5 != null && (photoEnterModel2 = c1189180gwT5.a) != null) {
            typeDetail = photoEnterModel2.getTypeDetail();
        } else {
            typeDetail = null;
        }
        C1199820hDd.LJJIJIIJI = typeDetail;
        PhotoSearchModel photoSearchModel = ((FindSimilarSearchResultFragment) aCallableS121S0200000_26.l0).g;
        if (photoSearchModel == null) {
            return null;
        }
        SearchPhotoRequest searchPhotoRequest = new SearchPhotoRequest();
        byte[] bArr = (byte[]) aCallableS121S0200000_26.l1;
        FindSimilarSearchResultFragment findSimilarSearchResultFragment = (FindSimilarSearchResultFragment) aCallableS121S0200000_26.l0;
        searchPhotoRequest.LIZ = bArr;
        searchPhotoRequest.LIZIZ = null;
        searchPhotoRequest.LIZLLL = null;
        searchPhotoRequest.LJ = null;
        C1189180gwT c1189180gwT6 = findSimilarSearchResultFragment.h;
        if (c1189180gwT6 != null && (photoEnterModel = c1189180gwT6.a) != null) {
            enterMethod2 = photoEnterModel.getEnterMethod();
        } else {
            enterMethod2 = null;
        }
        searchPhotoRequest.LJI = enterMethod2;
        searchPhotoRequest.LJFF = null;
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ != null && (searchEnterParamLJJJZ = iSearchBusinessServiceLIZIZ.LJJJZ(findSimilarSearchResultFragment.getContext())) != null) {
            enterFromSecond = searchEnterParamLJJJZ.getEnterFromSecond();
        } else {
            enterFromSecond = null;
        }
        searchPhotoRequest.LJIIIZ = enterFromSecond;
        return photoSearchModel.ol1(searchPhotoRequest, null);
    }

    public static final Object call$13(ACallableS121S0200000_26 aCallableS121S0200000_26) {
        String enterFrom;
        String enterMethod;
        String searchType;
        String searchChannel;
        String typeDetail;
        String enterMethod2;
        String enterFromSecond;
        SearchEnterParam searchEnterParamLJJJZ;
        PhotoEnterModel photoEnterModel;
        PhotoEnterModel photoEnterModel2;
        PhotoEnterModel photoEnterModel3;
        PhotoEnterModel photoEnterModel4;
        PhotoEnterModel photoEnterModel5;
        PhotoEnterModel photoEnterModel6;
        C1199820hDd.LJ = System.currentTimeMillis();
        C1189180gwT c1189180gwT = ((FindSimilarSearchResultV1Fragment) aCallableS121S0200000_26.l0).h;
        if (c1189180gwT != null && (photoEnterModel6 = c1189180gwT.a) != null) {
            enterFrom = photoEnterModel6.getEnterFrom();
        } else {
            enterFrom = null;
        }
        C1199820hDd.LJJIIJZLJL = enterFrom;
        C1189180gwT c1189180gwT2 = ((FindSimilarSearchResultV1Fragment) aCallableS121S0200000_26.l0).h;
        if (c1189180gwT2 != null && (photoEnterModel5 = c1189180gwT2.a) != null) {
            enterMethod = photoEnterModel5.getEnterMethod();
        } else {
            enterMethod = null;
        }
        C1199820hDd.LJJIIZ = enterMethod;
        C1189180gwT c1189180gwT3 = ((FindSimilarSearchResultV1Fragment) aCallableS121S0200000_26.l0).h;
        if (c1189180gwT3 != null && (photoEnterModel4 = c1189180gwT3.a) != null) {
            searchType = photoEnterModel4.getSearchType();
        } else {
            searchType = null;
        }
        C1199820hDd.LJJIIZI = searchType;
        C1189180gwT c1189180gwT4 = ((FindSimilarSearchResultV1Fragment) aCallableS121S0200000_26.l0).h;
        if (c1189180gwT4 != null && (photoEnterModel3 = c1189180gwT4.a) != null) {
            searchChannel = photoEnterModel3.getSearchChannel();
        } else {
            searchChannel = null;
        }
        C1199820hDd.LJJIJ = searchChannel;
        C1189180gwT c1189180gwT5 = ((FindSimilarSearchResultV1Fragment) aCallableS121S0200000_26.l0).h;
        if (c1189180gwT5 != null && (photoEnterModel2 = c1189180gwT5.a) != null) {
            typeDetail = photoEnterModel2.getTypeDetail();
        } else {
            typeDetail = null;
        }
        C1199820hDd.LJJIJIIJI = typeDetail;
        PhotoSearchModelV1 photoSearchModelV1 = ((FindSimilarSearchResultV1Fragment) aCallableS121S0200000_26.l0).g;
        if (photoSearchModelV1 == null) {
            return null;
        }
        SearchPhotoRequest searchPhotoRequest = new SearchPhotoRequest();
        byte[] bArr = (byte[]) aCallableS121S0200000_26.l1;
        FindSimilarSearchResultV1Fragment findSimilarSearchResultV1Fragment = (FindSimilarSearchResultV1Fragment) aCallableS121S0200000_26.l0;
        searchPhotoRequest.LIZ = bArr;
        searchPhotoRequest.LIZIZ = null;
        searchPhotoRequest.LIZLLL = null;
        searchPhotoRequest.LJ = null;
        C1189180gwT c1189180gwT6 = findSimilarSearchResultV1Fragment.h;
        if (c1189180gwT6 != null && (photoEnterModel = c1189180gwT6.a) != null) {
            enterMethod2 = photoEnterModel.getEnterMethod();
        } else {
            enterMethod2 = null;
        }
        searchPhotoRequest.LJI = enterMethod2;
        searchPhotoRequest.LJFF = null;
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ != null && (searchEnterParamLJJJZ = iSearchBusinessServiceLIZIZ.LJJJZ(findSimilarSearchResultV1Fragment.getContext())) != null) {
            enterFromSecond = searchEnterParamLJJJZ.getEnterFromSecond();
        } else {
            enterFromSecond = null;
        }
        searchPhotoRequest.LJIIIZ = enterFromSecond;
        return PhotoSearchModelV1.nl1(photoSearchModelV1, searchPhotoRequest, null, 0, 6);
    }

    public static final Object call$8(ACallableS121S0200000_26 aCallableS121S0200000_26) {
        String strLIZJ;
        String enterSearchFrom;
        String strLIZJ2;
        String enterSearchFrom2;
        C1167880gO7 c1167880gO7 = (C1167880gO7) aCallableS121S0200000_26.l0;
        String str = "";
        if (c1167880gO7.LJ) {
            SuggestWordsApi.LIZ.getClass();
            SuggestWordsApi suggestWordsApiLIZ = SuggestWordsApi.Companion.LIZ();
            SuggestWordResponse suggestWordResponseLIZ = ((C1167880gO7) aCallableS121S0200000_26.l0).LIZ();
            if (suggestWordResponseLIZ == null || (strLIZJ2 = suggestWordResponseLIZ.LIZJ()) == null) {
                strLIZJ2 = "";
            }
            SearchEnterParam searchEnterParamLJIILLIIL = ((SearchIntermediateSuggestDataAbility) aCallableS121S0200000_26.l1).LJIILLIIL();
            if (searchEnterParamLJIILLIIL != null && (enterSearchFrom2 = searchEnterParamLJIILLIIL.getEnterSearchFrom()) != null) {
                str = enterSearchFrom2;
            }
            suggestWordsApiLIZ.searchTouchPrefetchAck(strLIZJ2, str);
            C1167320gND.LIZ(((SearchIntermediateSuggestDataAbility) aCallableS121S0200000_26.l1).LJIILLIIL(), (C1167880gO7) aCallableS121S0200000_26.l0);
        } else if (Intrinsics.areEqual(c1167880gO7.LIZJ, "sse")) {
            SuggestWordsApi.LIZ.getClass();
            SuggestWordsApi suggestWordsApiLIZ2 = SuggestWordsApi.Companion.LIZ();
            SuggestWordResponse suggestWordResponseLIZ2 = ((C1167880gO7) aCallableS121S0200000_26.l0).LIZ();
            if (suggestWordResponseLIZ2 == null || (strLIZJ = suggestWordResponseLIZ2.LIZJ()) == null) {
                strLIZJ = "";
            }
            SearchEnterParam searchEnterParamLJIILLIIL2 = ((SearchIntermediateSuggestDataAbility) aCallableS121S0200000_26.l1).LJIILLIIL();
            if (searchEnterParamLJIILLIIL2 != null && (enterSearchFrom = searchEnterParamLJIILLIIL2.getEnterSearchFrom()) != null) {
                str = enterSearchFrom;
            }
            suggestWordsApiLIZ2.searchTouchPrefetchAck(strLIZJ, str);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [T, android.net.Uri] */
    public static final Object call$9(ACallableS121S0200000_26 aCallableS121S0200000_26) throws JSONException {
        boolean z;
        String searchJson;
        JSONObject jSONObjectLJFF;
        String searchFrom;
        String apiParam;
        String searchJson2;
        String searchFrom2;
        String groupId;
        SearchSynthesisFragment searchSynthesisFragment = (SearchSynthesisFragment) aCallableS121S0200000_26.l0;
        String str = searchSynthesisFragment.w;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        String groupId2 = null;
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("https://tsearch.toutiaoapi.com/search/");
            sb.append(C21593519Vy.LIZIZ(null));
            searchSynthesisFragment.w = StringBuilderCache.release(sb);
        }
        Uri.Builder builderBuildUpon = Uri.parse(searchSynthesisFragment.w).buildUpon();
        String string = "";
        if (builderBuildUpon != null) {
            String str2 = searchSynthesisFragment.AV().getKeyword().LIZ;
            SearchJson searchJson3 = SearchJson.LIZ;
            SearchEnterParam searchEnterParam = searchSynthesisFragment.p;
            if (searchEnterParam != null) {
                searchJson = searchEnterParam.getSearchJson();
            } else {
                searchJson = null;
            }
            searchJson3.getClass();
            JSONObject jSONObjectLJ = SearchJson.LJ(searchJson);
            if (!jSONObjectLJ.has("__logExtra__")) {
                jSONObjectLJFF = new JSONObject();
            } else {
                Object obj = jSONObjectLJ.get("__logExtra__");
                if (obj instanceof JSONObject) {
                    jSONObjectLJFF = (JSONObject) obj;
                } else {
                    jSONObjectLJFF = null;
                }
            }
            if (jSONObjectLJFF != null && !jSONObjectLJFF.has("group_id")) {
                SearchEnterParam searchEnterParam2 = searchSynthesisFragment.p;
                if (searchEnterParam2 != null) {
                    groupId = searchEnterParam2.getGroupId();
                } else {
                    groupId = null;
                }
                jSONObjectLJFF = SearchJson.LJFF(jSONObjectLJFF, "group_id", groupId);
                jSONObjectLJ = SearchJson.LJFF(jSONObjectLJ, "__logExtra__", jSONObjectLJFF);
            }
            if (jSONObjectLJFF != null && !jSONObjectLJFF.has("search_session_id")) {
                jSONObjectLJ = SearchJson.LJFF(jSONObjectLJ, "__logExtra__", SearchJson.LJFF(jSONObjectLJFF, "search_session_id", C1IUN.LIZJ.getSearchSessionId()));
            }
            SearchEnterParam searchEnterParam3 = searchSynthesisFragment.p;
            if (searchEnterParam3 != null) {
                searchEnterParam3.setSearchJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJ));
            }
            Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("pd", "synthesis").appendQueryParameter("from", "search_tab").appendQueryParameter("keyword", str2).appendQueryParameter("hide_headbar", ProfileManager.VERSION);
            String str3 = "0";
            Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("offset_height", "0").appendQueryParameter("cur_tab_title", "search_tab");
            SearchResultParam searchResultParam = searchSynthesisFragment.c;
            if (searchResultParam == null || (searchFrom = searchResultParam.getSearchFrom()) == null) {
                searchFrom = "";
            }
            Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("keyword_type", searchFrom).appendQueryParameter("search_start_time", String.valueOf(System.currentTimeMillis())).appendQueryParameter("search_sug", ProfileManager.VERSION).appendQueryParameter("forum", ProfileManager.VERSION).appendQueryParameter("_rticket", String.valueOf(System.currentTimeMillis()));
            SearchEnterParam searchEnterParam4 = searchSynthesisFragment.p;
            if (searchEnterParam4 != null) {
                apiParam = searchEnterParam4.getApiParam();
            } else {
                apiParam = null;
            }
            Uri.Builder builderAppendQueryParameter4 = builderAppendQueryParameter3.appendQueryParameter("api_param", apiParam);
            SearchEnterParam searchEnterParam5 = searchSynthesisFragment.p;
            if (searchEnterParam5 != null) {
                searchJson2 = searchEnterParam5.getSearchJson();
            } else {
                searchJson2 = null;
            }
            Uri.Builder builderAppendQueryParameter5 = builderAppendQueryParameter4.appendQueryParameter("search_json", searchJson2);
            SearchResultParam searchResultParam2 = searchSynthesisFragment.c;
            if (searchResultParam2 != null && (searchFrom2 = searchResultParam2.getSearchFrom()) != null) {
                string = searchFrom2;
            }
            Uri.Builder builderAppendQueryParameter6 = builderAppendQueryParameter5.appendQueryParameter("source", string).appendQueryParameter("search_position", "search_bar").appendQueryParameter("action_type", "input_keyword_search");
            if (!ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
                str3 = ProfileManager.VERSION;
            }
            Uri.Builder builderAppendQueryParameter7 = builderAppendQueryParameter6.appendQueryParameter("recommend_disable", str3);
            SearchEnterParam searchEnterParam6 = searchSynthesisFragment.p;
            if (searchEnterParam6 != null) {
                groupId2 = searchEnterParam6.getGroupId();
            }
            string = builderAppendQueryParameter7.appendQueryParameter("search_group_id", groupId2).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        }
        ((Ref.ObjectRef) aCallableS121S0200000_26.l1).element = new Uri.Builder().scheme("aweme").authority("webview").path("/").appendQueryParameter("url", string).appendQueryParameter("show_loading", ProfileManager.VERSION).appendQueryParameter("show_error", ProfileManager.VERSION).appendQueryParameter("bdhm_bid", "search_synthesis").appendQueryParameter("bdhm_pid", "synthesis_tab").build();
        return Unit.INSTANCE;
    }

    public ACallableS121S0200000_26(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    public ACallableS121S0200000_26(Context context, Uri uri, SearchEnterParam searchEnterParam, int i) {
        this.$t = i;
        this.l0 = searchEnterParam;
        this.l1 = uri;
    }

    public ACallableS121S0200000_26(C2CardContext c2CardContext, FragmentActivity fragmentActivity, SmartRoute smartRoute, int i) {
        this.$t = i;
        this.l0 = c2CardContext;
        this.l1 = smartRoute;
    }
}
