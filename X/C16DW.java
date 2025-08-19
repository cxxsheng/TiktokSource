package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.param.PoiFeedParam;
import com.ss.android.ugc.aweme.poi.model.PoiAddress;
import com.ss.android.ugc.aweme.poi.model.PoiFeedDouInnerCardConf;
import com.ss.android.ugc.aweme.poi.model.PoiSchema;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.16DW, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16DW {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LJIIL;
    public String LJIILIIL;
    public String LJIILJJIL;
    public String LJIILL;
    public String LJIILLIIL;
    public Integer LJIIZILJ;
    public Integer LJIJ;
    public Boolean LJIJI;
    public UrlModel LJIJJ;
    public String LJIJJLI;
    public Integer LJIL;
    public Integer LJJ;
    public String LJJI;
    public String LJJIFFI;
    public PoiFeedDouInnerCardConf LJJII;
    public boolean LJJIIJ;
    public String LJJIIJZLJL;
    public String LJJIIZ;
    public String LJJIJIIJIL;
    public String LJJIJIL;
    public String LJJIJL;
    public String LJJIJLIJ;
    public String LJJIL;
    public String LJJIZ;
    public String LJJJ;
    public String LJJJI;
    public UrlModel LJJJIL;
    public String LJJJJ;
    public String LJJJJI;
    public boolean LJJJJIZL;
    public String LJJJJJ;
    public PoiAddress LJJJJJL;
    public boolean LJJJJL;
    public String LJJJJLI;
    public String LJJJJLL;
    public Integer LJJJJZ;
    public int LJJJJZI;
    public PoiStruct LJJJLIIL;
    public String LJJJLL;
    public int LJJJLZIJ;
    public int LJJLIIIIJ;
    public boolean LJJLIIIJILLIZJL;
    public boolean LJJLIIIJJI;
    public Set<Integer> LJJLIIIJJIZ;
    public PoiSchema LJJLIIIJLJLI;
    public Integer LJJZ;
    public String LJJZZI;
    public String LJJZZIII;
    public String LJL;
    public String LJLI;
    public String LJLIIIL;
    public String LJLIIL;
    public String LJLIL;
    public String LJLILLLLZI;
    public String LJLJI;
    public Map<String, String> LJLJJI;
    public Map<String, String> LJLJJL;
    public Map<String, String> LJLJJLL;
    public Map<String, String> LJLJL;
    public final int LIZLLL = 1;
    public String LJ = "";
    public String LJFF = "";
    public String LJI = "";
    public String LJII = "";
    public String LJIIIIZZ = "";
    public String LJIIIZ = "";
    public String LJIIJ = "";
    public String LJIIJJI = "";
    public final Long LJJIII = 0L;
    public String LJJIIZI = "";
    public String LJJIJ = "";
    public String LJJIJIIJI = "";
    public String LJJJZ = "";
    public int LJJL = 20;
    public int LJJLI = 20;
    public Map<String, String> LJJLIIIJ = new LinkedHashMap();
    public String LJJLIIIJL = "";
    public String LJJLIIIJLLLLLLLZ = "";
    public String LJJLIIJ = "";
    public final String LJJLIL = "";
    public final String LJJLJ = "";
    public final JSONObject LJJLJLI = new JSONObject();
    public final String LJJLL = "";

    public final PoiFeedParam LIZIZ() {
        boolean z;
        boolean z2;
        boolean z3;
        PoiFeedParam poiFeedParam = new PoiFeedParam();
        poiFeedParam.setPoiId(this.LJIIL);
        poiFeedParam.setAwemeId(this.LJIILIIL);
        poiFeedParam.setBusinessId(null);
        poiFeedParam.setRelatedPoiId(this.LJ);
        poiFeedParam.setEnterFrom(this.LJIIIIZZ);
        poiFeedParam.setEnterMethod(this.LJFF);
        poiFeedParam.setPoiEnterPage(this.LJI);
        poiFeedParam.setPoiEnterMethod(this.LJII);
        poiFeedParam.setPreviousEnterFrom(this.LJIIIZ);
        poiFeedParam.setPreviousEnterMethod(this.LJIIJ);
        poiFeedParam.setPoiModuleName(this.LJIIJJI);
        poiFeedParam.setBusinessPoiId(null);
        poiFeedParam.setMTradeDouBottomBarIcon(this.LJIJJ);
        poiFeedParam.setMTradeInnerFeedUIExp(this.LJIIZILJ);
        poiFeedParam.setMTradeInnerCardConf(this.LJJII);
        poiFeedParam.setMTradeInnerFeedColorExp(this.LJIJ);
        poiFeedParam.setMIsInnerFeedAutoPopUp(this.LJIJI);
        poiFeedParam.setMTradeDouBottomBarText(this.LJIILL);
        poiFeedParam.setMTradeOuterGroupType(this.LJIILLIIL);
        poiFeedParam.setMTradeInnerFeedSubtile(this.LJIJJLI);
        poiFeedParam.setMTradeIsNameL3(this.LJIL);
        poiFeedParam.setMTradeRelatedFoodTextId(this.LJJ);
        poiFeedParam.setMTradeSortRes(this.LJJI);
        poiFeedParam.setMInnerVVCount(this.LJJIFFI);
        poiFeedParam.setMTradeDouBottomBarTitle(this.LJIILJJIL);
        poiFeedParam.setTotalVV(this.LJJIII);
        poiFeedParam.setAutoShowPanel(0);
        poiFeedParam.setEnterId(this.LIZIZ);
        poiFeedParam.setDouCityCode(this.LIZJ);
        poiFeedParam.setHasPoiTalent(this.LJJLIIIJILLIZJL);
        poiFeedParam.setFTask(this.LJJLIIIJLLLLLLLZ);
        poiFeedParam.setFTaskSceneName(this.LJJLIIJ);
        poiFeedParam.setFromTalent(false);
        poiFeedParam.setFromOgcCard(this.LJJLIIIJJI);
        poiFeedParam.setSplitList(this.LJJLIIIJJIZ);
        poiFeedParam.setFromPoiCityAweme(false);
        poiFeedParam.setPoiCityAwemeListStyle(this.LIZLLL);
        poiFeedParam.setShowVideoRank(this.LJJIIJ);
        poiFeedParam.setDistrictCode(null);
        poiFeedParam.setRankCode(this.LJJIIZI);
        poiFeedParam.setRankId(this.LJJIJ);
        poiFeedParam.setRankPois(this.LJJIJIIJI);
        poiFeedParam.setCanSwitch(null);
        poiFeedParam.setSubClass(null);
        poiFeedParam.setBackendType(this.LJJIIJZLJL);
        poiFeedParam.setPoiDeviceSameCity(this.LJJIIZ);
        poiFeedParam.setEnterSource(this.LJJIJIIJIL);
        poiFeedParam.setIntentionPage(this.LJJIJIL);
        poiFeedParam.setPagePoiId(this.LJJIJL);
        poiFeedParam.setPagePoiBackendType(this.LJJIJLIJ);
        poiFeedParam.setPagePoiDeviceSameCity(this.LJJIL);
        poiFeedParam.setPoiTabType(this.LJJIZ);
        poiFeedParam.setStreetId(null);
        poiFeedParam.setStreetName(null);
        poiFeedParam.setStreetLongitude(0.0d);
        poiFeedParam.setStreetLatitude(0.0d);
        poiFeedParam.setStreetAwemeId(0L);
        poiFeedParam.setShowPoiNews(false);
        poiFeedParam.setCardType(null);
        poiFeedParam.setObjectId(null);
        poiFeedParam.setPoiPageType(null);
        poiFeedParam.setCurPoiLat(this.LJJJ);
        poiFeedParam.setCurPoiLng(this.LJJJI);
        poiFeedParam.setCover(this.LJJJIL);
        poiFeedParam.setPoiName(this.LJJJJ);
        poiFeedParam.setCollectCount(this.LJJJJI);
        poiFeedParam.setCollected(this.LJJJJIZL);
        poiFeedParam.setViewCount(this.LJJJJJ);
        poiFeedParam.setAddress(this.LJJJJJL);
        poiFeedParam.setCity(this.LJJJJL);
        poiFeedParam.setFromGroupId(this.LJJJJLL);
        poiFeedParam.setImportantPoi(this.LJJJJLI);
        poiFeedParam.setNextCursor(this.LJJJJZ);
        poiFeedParam.setAwemeList(this.LJJJZ);
        poiFeedParam.setVideoStyle(this.LJJJJZI);
        poiFeedParam.setSceneType(this.LJJJLZIJ);
        poiFeedParam.setExtraParams(this.LJJJLL);
        poiFeedParam.setFallbackPoiStruct(this.LJJJLIIL);
        poiFeedParam.setInitCount(this.LJJL);
        poiFeedParam.setPageCount(this.LJJLI);
        poiFeedParam.setIndex(this.LJJLIIIIJ);
        poiFeedParam.setTravelTabSelected(false);
        boolean z4 = true;
        if (this.LJJJJZI == 1) {
            z = true;
        } else {
            z = false;
        }
        poiFeedParam.setShowRoomBook(z);
        int i = this.LJJJJZI;
        if (i != 3 && i != 4) {
            z2 = false;
        } else {
            z2 = true;
        }
        poiFeedParam.setShowFlippedRestaurant(z2);
        if (this.LJJJJZI == 5) {
            z3 = true;
        } else {
            z3 = false;
        }
        poiFeedParam.setShowLynxFeedCard(z3);
        poiFeedParam.setNeedCache(false);
        poiFeedParam.setTrackerData(this.LJJLIIIJ);
        poiFeedParam.setLabelStruct(null);
        poiFeedParam.setDitoSchema(this.LJJLIIIJLJLI);
        poiFeedParam.setAwemeList(this.LJJJZ);
        if (this.LJJJJZI != 3) {
            z4 = false;
        }
        poiFeedParam.setWarmUpStyle(z4);
        poiFeedParam.setSessionId(this.LJJLIIIJL);
        poiFeedParam.setRank(0);
        poiFeedParam.setSortOption(this.LJJLJ);
        poiFeedParam.setFilterOption(this.LJJLIL);
        poiFeedParam.setTopAwemeId(null);
        poiFeedParam.setTtLogId(this.LIZ);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.LJJLJLI);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        poiFeedParam.setImgShrinkJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        poiFeedParam.setSortId(this.LJJLL);
        poiFeedParam.setRankType(this.LJJZ);
        poiFeedParam.setIpName(this.LJJZZI);
        poiFeedParam.setIpTheme(this.LJJZZIII);
        poiFeedParam.setTab(this.LJL);
        poiFeedParam.setGenre(this.LJLI);
        poiFeedParam.setDetailRank(this.LJLIIIL);
        poiFeedParam.setReqSessionId(this.LJLIIL);
        poiFeedParam.setScanFrom(null);
        poiFeedParam.setEnterHotItemFeedPage(this.LJLIL);
        poiFeedParam.setPoiFeedClickEnterMethod(this.LJLILLLLZI);
        poiFeedParam.setPoiFeedSlideEnterMethod(this.LJLJI);
        poiFeedParam.setPoiFeedExtraParams(this.LJLJJI);
        poiFeedParam.setPoiFeedGrouponParams(this.LJLJJL);
        poiFeedParam.setPoiFeedEnterDetailParams(this.LJLJJLL);
        poiFeedParam.setPoiFeedEnterDetailGrouponParams(this.LJLJL);
        return poiFeedParam;
    }

    public final void LIZ(JSONObject shrinkJson) {
        Intrinsics.checkNotNullParameter(shrinkJson, "shrinkJson");
        JSONObject src = this.LJJLJLI;
        Intrinsics.checkNotNullParameter(src, "src");
        try {
            if (shrinkJson.length() > 0) {
                Iterator<String> itKeys = shrinkJson.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    src.put(next, shrinkJson.get(next));
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.com361", "mergeJsonObject$common_model_release", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
