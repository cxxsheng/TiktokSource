package X;

import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.commercialize.search.service.SearchAdDataService;
import com.ss.android.ugc.aweme.commercialize.utils.SearchAdDataUtils;
import com.ss.android.ugc.aweme.discover.absettings.OptimizeAutoExperiment;
import com.ss.android.ugc.aweme.discover.alading.SearchSpot;
import com.ss.android.ugc.aweme.discover.alading.SearchSpotInfo;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.mob.ISearchContext;
import com.ss.android.ugc.aweme.discover.model.CardTag;
import com.ss.android.ugc.aweme.discover.model.Data;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.mix.SearchKeywordUseModuleContext;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchMultiColumnOptV1;
import com.ss.android.ugc.aweme.search.channelmob.ChannelLogData;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0YIB, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YIB {
    public static final /* synthetic */ int LIZ = 0;

    public static ItemMobParam LIZ(SearchMixFeed searchMixFeed, int i, int i2, C0ZHL c0zhl, JSONObject jSONObject) {
        PageConfig pageConfig;
        String strLJIIJ;
        String strLJIIIIZZ;
        String strLJ;
        String strLJI;
        String strLJIIJ2;
        String cardTypeName;
        FragmentActivity fragmentActivity;
        String strLIZJ;
        String strLJIIJ3;
        int iHashCode;
        String aid;
        Fragment fragment;
        SearchSpotInfo searchSpotInfo;
        String sentenceId;
        List<CardTag> cardTags;
        C0Z2H c0z2h;
        TabFeedModel tabFeedModel;
        String str;
        Intrinsics.checkNotNullParameter(searchMixFeed, "searchMixFeed");
        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
        if (c0zhl != null) {
            pageConfig = c0zhl.LJ;
        } else {
            pageConfig = null;
        }
        boolean z = pageConfig instanceof C0Z2H;
        String str2 = "general";
        if (c0zhl == null || (strLJIIJ = C897930Z4i.LJIIJ(c0zhl)) == null) {
            strLJIIJ = "general";
        }
        int iLIZIZ = C1165780gKj.LIZIZ(strLJIIJ);
        String str3 = "";
        if (iSearchCommonMobParamProviderLIZ == null) {
            strLJIIIIZZ = "";
            strLJ = "";
        } else {
            if (c0zhl != null) {
                try {
                    strLJIIIIZZ = C897930Z4i.LJIIIIZZ(c0zhl);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mix1.ite4", "neitmpar", "java/lang/Exception", ProfileManager.VERSION);
                    strLJIIIIZZ = iSearchCommonMobParamProviderLIZ.LJII(iLIZIZ).LIZ;
                }
            } else {
                strLJIIIIZZ = null;
            }
            if (OptimizeAutoExperiment.LIZ() && !TextUtils.isEmpty(strLJIIIIZZ)) {
                if (strLJIIIIZZ == null) {
                    strLJIIIIZZ = "";
                }
            } else {
                strLJIIIIZZ = iSearchCommonMobParamProviderLIZ.LJII(iLIZIZ).LIZ;
            }
            strLJ = iSearchCommonMobParamProviderLIZ.LJII(iLIZIZ).LIZIZ;
        }
        if (((Boolean) SearchKeywordUseModuleContext.LIZ.getValue()).booleanValue() && strLJ.length() == 0 && (c0zhl == null || (strLJ = C897930Z4i.LJ(c0zhl)) == null)) {
            strLJ = "";
        }
        LogPbBean lobPb = searchMixFeed.getLobPb();
        if (lobPb == null) {
            lobPb = new LogPbBean();
            lobPb.setImprId(strLJIIIIZZ);
        }
        String imprId = lobPb.getImprId();
        String strLJFF = C1972707hK.LIZ.LJFF(imprId);
        if (c0zhl == null || (strLJI = C897930Z4i.LJI(c0zhl)) == null) {
            strLJI = "general_search";
        }
        C0YET c0yet = ISearchContext.LIZ;
        if (c0zhl == null || (strLJIIJ2 = C897930Z4i.LJIIJ(c0zhl)) == null) {
            strLJIIJ2 = "general";
        }
        c0yet.getClass();
        int iLIZIZ2 = C0YET.LIZIZ(strLJIIJ2);
        C0Y5X.LIZ.getClass();
        String strLIZ = C0YEU.LIZ(iLIZIZ2);
        String strLIZ2 = C0YET.LIZ(iLIZIZ2);
        if (searchMixFeed.isLynx() && searchMixFeed.getDynamicPatch() != null) {
            SearchDynamicPatch dynamicPatch = searchMixFeed.getDynamicPatch();
            Intrinsics.checkNotNull(dynamicPatch);
            cardTypeName = dynamicPatch.getCardTypeName();
        } else {
            cardTypeName = null;
        }
        ChannelLogData channelLogData = searchMixFeed.channelLogData;
        if (channelLogData == null) {
            channelLogData = new ChannelLogData(null, null, null);
        }
        if (SearchMultiColumnOptV1.LIZ()) {
            SearchCardUiInfo cardUiInfo = searchMixFeed.getCardUiInfo();
            if (cardUiInfo != null) {
                strLIZJ = C0Y1F.LIZ(cardUiInfo);
            } else {
                strLIZJ = null;
            }
        } else {
            Lazy<Keva> lazy = MultiColumnViewModel.f9482m;
            if (c0zhl != null) {
                fragmentActivity = c0zhl.LIZJ;
            } else {
                fragmentActivity = null;
            }
            strLIZJ = C886210Yiu.LIZJ(searchMixFeed, C886210Yiu.LIZIZ(fragmentActivity));
        }
        ItemMobParam.LJLIL.getClass();
        ItemMobParam itemMobParam = new ItemMobParam();
        itemMobParam.LJII = strLJI;
        itemMobParam.LIZ = true;
        itemMobParam.LJIIZILJ(strLJIIIIZZ);
        Intrinsics.checkNotNull(imprId);
        itemMobParam.LJIIJ(imprId);
        Intrinsics.checkNotNull(strLJFF);
        itemMobParam.LJIILL(strLJFF);
        itemMobParam.LJIILL = lobPb;
        itemMobParam.LJIIZILJ = i;
        itemMobParam.LJIJ(strLJ);
        itemMobParam.LIZIZ = iLIZIZ2;
        itemMobParam.LJJ(strLIZ);
        if (c0zhl == null || (strLJIIJ3 = C897930Z4i.LJIIJ(c0zhl)) == null) {
            strLJIIJ3 = "general";
        }
        itemMobParam.LJIIJ = strLJIIJ3;
        if (c0zhl != null) {
            PageConfig pageConfig2 = c0zhl.LJ;
            if ((pageConfig2 instanceof C0Z2H) && (c0z2h = (C0Z2H) pageConfig2) != null && (tabFeedModel = c0z2h.LJ) != null && (str = tabFeedModel.tabName) != null) {
                str2 = str;
            }
        }
        itemMobParam.LJIIJJI = str2;
        itemMobParam.LJIJI(strLIZ2);
        itemMobParam.LJIJ = i2;
        if (TextUtils.isEmpty(cardTypeName) || (str3 = cardTypeName) != null) {
            itemMobParam.LJIJI = str3;
        }
        itemMobParam.LJJIJIIJI = searchMixFeed.getAdInfoList();
        itemMobParam.LJJIJIIJIL = searchMixFeed.getSearchSource();
        itemMobParam.LJIILIIL(searchMixFeed.getServerLogData());
        itemMobParam.LJJJJ = jSONObject;
        itemMobParam.LJJJJI = channelLogData;
        itemMobParam.LJJIL = searchMixFeed.traceIsChunk;
        itemMobParam.LJJIJLIJ = searchMixFeed.traceIsRefresh;
        itemMobParam.LJJIZ = searchMixFeed.tracePosition;
        itemMobParam.LJJJ = searchMixFeed.traceSource;
        itemMobParam.LJJJLL = strLIZJ;
        itemMobParam.LJJLIIIJLLLLLLLZ = Integer.valueOf(searchMixFeed.getDocType());
        Data data = searchMixFeed.getData();
        if (data != null && (cardTags = data.getCardTags()) != null && !cardTags.isEmpty()) {
            CardTag cardTag = cardTags.get(0);
            if (cardTag.getTagType() != null) {
                cardTag.getTagType();
            }
            if (cardTag.getTagDes() != null) {
                itemMobParam.LJJLIIIJ = cardTag.getTagDes();
            }
        }
        SearchSpot hotSpot = searchMixFeed.getHotSpot();
        if (hotSpot != null && (searchSpotInfo = hotSpot.getSearchSpotInfo()) != null && (sentenceId = searchSpotInfo.getSentenceId()) != null) {
            itemMobParam.LJJIJIL = sentenceId;
        }
        if (c0zhl != null && (fragment = c0zhl.LIZIZ) != null) {
            iHashCode = fragment.hashCode();
        } else {
            iHashCode = 0;
        }
        itemMobParam.LIZJ = iHashCode;
        if (searchMixFeed.isAweme() && !C1975207hj.LIZ(searchMixFeed.getAweme())) {
            Aweme aweme = searchMixFeed.getAweme();
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            SearchAdDataService.LJI().LJ(aid, SearchAdDataUtils.getAdExtraData(itemMobParam, aid));
        }
        List<Comment> commentList = searchMixFeed.getCommentList();
        if (commentList != null && !commentList.isEmpty()) {
            itemMobParam.LJLI = 1;
            itemMobParam.LJLIIIL = searchMixFeed.getCommentList().get(0).getCid();
            return itemMobParam;
        }
        itemMobParam.LJLI = 0;
        return itemMobParam;
    }
}
