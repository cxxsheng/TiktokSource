package X;

import Y.ACListenerS8S1201000_26;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.api.AnnieXApiKt;
import com.bytedance.android.anniex.api.AnnieXLynxModelBuilder;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.model.LynxViewBuilderParams;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.ConfigCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.lynx.tasm.ThreadStrategyForRendering;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.discover.commodity.helper.VideoInfoExtraHelper;
import com.ss.android.ugc.aweme.discover.model.SearchSugEntity;
import com.ss.android.ugc.aweme.discover.model.suggest.EcomSearchLynxData;
import com.ss.android.ugc.aweme.discover.model.suggest.GoodsType;
import com.ss.android.ugc.aweme.discover.model.suggest.SugExtraInfo;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestViewModel;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsShowMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* renamed from: X.0gMT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1166860gMT extends RecyclerView.ViewHolder implements InterfaceC1165160gJj {
    public static final /* synthetic */ int l = 0;
    public final InterfaceC1164900gJJ a;
    public long b;
    public SearchSugEntity c;
    public C1165070gJa d;
    public final Context e;
    public final SearchEnterParam f;
    public final SuggestViewModel g;
    public final ViewGroup h;
    public AnnieXLynxView i;
    public final View j;
    public final double k;

    public final double h2(SearchSugEntity searchSugEntity) {
        C1166900gMX c1166900gMX = C1166890gMW.LIZ().LIZ().get(j2(searchSugEntity));
        if (c1166900gMX != null) {
            return c1166900gMX.LIZIZ();
        }
        return this.k;
    }

    public final String j2(SearchSugEntity searchSugEntity) {
        EcomSearchLynxData ecomSearchLynxData;
        String sugType;
        Intrinsics.checkNotNullParameter(searchSugEntity, "<this>");
        SugExtraInfo sugExtraInfoLJ = searchSugEntity.LJ();
        if (sugExtraInfoLJ == null || (ecomSearchLynxData = sugExtraInfoLJ.getEcomSearchLynxData()) == null || (sugType = ecomSearchLynxData.getSugType()) == null) {
            return "";
        }
        return sugType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1166860gMT(View itemView, InterfaceC1164900gJJ interfaceC1164900gJJ) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = interfaceC1164900gJJ;
        Context context = itemView.getContext();
        this.e = context;
        this.h = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.g2q);
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.g2r);
        this.k = 44.0d;
        boolean z = context instanceof FragmentActivity;
        Context context2 = this.itemView.getContext();
        if (context2 instanceof FragmentActivity) {
            this.d = (C1165070gJa) ViewModelProviders.of((FragmentActivity) context2).get(C1165070gJa.class);
        }
        UIUtils.updateLayout(itemView, -3, UnitUtils.dp2px(44.0d));
        Context context3 = itemView.getContext();
        if (context3 instanceof FragmentActivity) {
            FragmentActivity fragmentActivity = (FragmentActivity) context3;
            this.f = C1168140gOX.LJIJJLI(fragmentActivity);
            this.g = (SuggestViewModel) ViewModelProviders.of(fragmentActivity).get(SuggestViewModel.class);
        }
    }

    @Override // X.InterfaceC1165160gJj
    public final void LLFZ(final int i, final SearchSugEntity searchSugEntity, String str, String str2) {
        String jumpType;
        AnnieXLynxView annieXLynxView;
        AnnieXLynxModel annieXLynxModelI2;
        EcomSearchLynxData ecomSearchLynxData;
        if (searchSugEntity == null) {
            return;
        }
        this.c = searchSugEntity;
        SugExtraInfo sugExtraInfoLJ = searchSugEntity.LJ();
        if (sugExtraInfoLJ != null && (ecomSearchLynxData = sugExtraInfoLJ.getEcomSearchLynxData()) != null) {
            jumpType = ecomSearchLynxData.getJumpType();
        } else {
            jumpType = null;
        }
        if (Intrinsics.areEqual(jumpType, "search")) {
            View view = this.j;
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = this.j;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS8S1201000_26(i, this, searchSugEntity, str, 0));
            }
        } else {
            View view3 = this.j;
            if (view3 != null) {
                view3.setVisibility(8);
            }
            View view4 = this.j;
            if (view4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, null);
            }
        }
        UIUtils.updateLayout(this.itemView, -3, UnitUtils.dp2px(h2(searchSugEntity)));
        TimonTransmit.android_view_View_post(this.itemView, new Runnable() { // from class: X.0gJd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String id;
                String specialType;
                String experQueryTag;
                String tagText;
                int iIntValue;
                String poiId;
                FragmentActivity fragmentActivity;
                String previousPage;
                ArrayList<String> ecomInterveneQuerySpreadIds;
                NextLiveData<Integer> nextLiveDataBl1;
                Integer value;
                C1166860gMT c1166860gMT = this.a;
                int i2 = i;
                SearchSugEntity searchSugEntity2 = searchSugEntity;
                c1166860gMT.getClass();
                if (!searchSugEntity2.LJIIIIZZ()) {
                    searchSugEntity2.LJIIL(true);
                    Word wordLJI = searchSugEntity2.LJI();
                    if (wordLJI != null) {
                        id = wordLJI.getId();
                    } else {
                        id = "";
                    }
                    SugExtraInfo sugExtraInfoLJ2 = searchSugEntity2.LJ();
                    String jSONString = null;
                    if (sugExtraInfoLJ2 != null) {
                        specialType = sugExtraInfoLJ2.getSpecialType();
                    } else {
                        specialType = null;
                    }
                    C835720Wjf.LIZ.getClass();
                    String str3 = "marketing_tag";
                    if (C835720Wjf.LIZJ(specialType)) {
                        specialType = "marketing_tag";
                    }
                    SugExtraInfo sugExtraInfoLJ3 = searchSugEntity2.LJ();
                    if (sugExtraInfoLJ3 != null) {
                        experQueryTag = sugExtraInfoLJ3.getExperQueryTag();
                    } else {
                        experQueryTag = null;
                    }
                    if (!Intrinsics.areEqual("sub_icon_exp", experQueryTag) && !Intrinsics.areEqual("sub_text_exp", experQueryTag) && !Intrinsics.areEqual("sub_goods_exp", experQueryTag)) {
                        str3 = null;
                    }
                    SugExtraInfo sugExtraInfoLJ4 = searchSugEntity2.LJ();
                    if (sugExtraInfoLJ4 != null) {
                        tagText = sugExtraInfoLJ4.getTagText();
                    } else {
                        tagText = null;
                    }
                    String str4 = C1176270gbe.LJIJ;
                    SuggestViewModel suggestViewModel = c1166860gMT.g;
                    if (suggestViewModel != null && (nextLiveDataBl1 = suggestViewModel.bl1()) != null && (value = nextLiveDataBl1.getValue()) != null) {
                        iIntValue = value.intValue();
                    } else {
                        iIntValue = 3;
                    }
                    TrendingWordsShowMobEvent trendingWordsShowMobEvent = new TrendingWordsShowMobEvent();
                    trendingWordsShowMobEvent.LJJIJIL(id);
                    trendingWordsShowMobEvent.LLIIIILZ(C1168140gOX.LIZ());
                    trendingWordsShowMobEvent.LLIIL("sug");
                    trendingWordsShowMobEvent.LLIIIZ(searchSugEntity2.LIZ());
                    trendingWordsShowMobEvent.LLIIJLIL(Integer.valueOf(i2));
                    trendingWordsShowMobEvent.LLF(GoodsType.LIZIZ(searchSugEntity2));
                    trendingWordsShowMobEvent.LJJL(searchSugEntity2.LIZJ());
                    trendingWordsShowMobEvent.LLFZ(specialType);
                    trendingWordsShowMobEvent.LLI(str3);
                    trendingWordsShowMobEvent.LLIIIL(tagText);
                    trendingWordsShowMobEvent.LJLLLLLL(id);
                    SearchEnterParam searchEnterParam = c1166860gMT.f;
                    if (searchEnterParam != null) {
                        poiId = searchEnterParam.getPoiId();
                    } else {
                        poiId = null;
                    }
                    trendingWordsShowMobEvent.LJJLIIIJLLLLLLLZ(poiId);
                    trendingWordsShowMobEvent.LJJLJLI(C1165260gJt.LIZ(searchSugEntity2));
                    trendingWordsShowMobEvent.LJJLIL(C1165260gJt.LIZIZ(searchSugEntity2));
                    trendingWordsShowMobEvent.LJJLJ(C1165260gJt.LIZJ(searchSugEntity2));
                    trendingWordsShowMobEvent.LJLJL(VideoInfoExtraHelper.LIZ(c1166860gMT.f));
                    trendingWordsShowMobEvent.LLD(Integer.valueOf(iIntValue));
                    trendingWordsShowMobEvent.LJLLL(str4);
                    Context context = c1166860gMT.itemView.getContext();
                    if (context instanceof FragmentActivity) {
                        fragmentActivity = (FragmentActivity) context;
                    } else {
                        fragmentActivity = null;
                    }
                    trendingWordsShowMobEvent.LJLLJ(C1164640gIt.LIZ(fragmentActivity));
                    SearchEnterParam searchEnterParam2 = c1166860gMT.f;
                    if (searchEnterParam2 == null) {
                        previousPage = null;
                    } else {
                        previousPage = searchEnterParam2.getPreviousPage();
                    }
                    trendingWordsShowMobEvent.LJJJ(previousPage);
                    trendingWordsShowMobEvent.LLIFFJFJJ(C1165260gJt.LJ(searchSugEntity2, c1166860gMT.f));
                    trendingWordsShowMobEvent.LJLZ(C1165260gJt.LIZLLL(searchSugEntity2));
                    trendingWordsShowMobEvent.LLII(C1165260gJt.LJFF(searchSugEntity2));
                    C1IUN c1iun = C1IUN.LIZJ;
                    trendingWordsShowMobEvent.LJLLI(c1iun.LLLLZI().getGoldTypeMobParam("search"));
                    trendingWordsShowMobEvent.LLIIII(c1iun.LLLLZI().getGoldTaskTypeParam());
                    trendingWordsShowMobEvent.appendExtraParams(searchSugEntity2.LIZIZ());
                    TrendingWordsShowMobEvent trendingWordsShowMobEvent2 = trendingWordsShowMobEvent;
                    trendingWordsShowMobEvent2.LJLJLJ();
                    String strLIZ = C1166270gLW.LIZ();
                    C8398039t c8398039t = InterfaceC1992507kW.LIZ;
                    trendingWordsShowMobEvent2.LJ("session_id", strLIZ, c8398039t);
                    trendingWordsShowMobEvent2.LJ("ecom_lynx_type", c1166860gMT.j2(searchSugEntity2), c8398039t);
                    SugExtraInfo sugExtraInfoLJ5 = searchSugEntity2.LJ();
                    if (sugExtraInfoLJ5 != null && (ecomInterveneQuerySpreadIds = sugExtraInfoLJ5.getEcomInterveneQuerySpreadIds()) != null) {
                        jSONString = ECHybridGsonUtilKt.toJSONString(ecomInterveneQuerySpreadIds);
                    }
                    trendingWordsShowMobEvent2.LIZLLL("ecom_intervene_query_spread_ids", jSONString);
                    C1165070gJa c1165070gJa = c1166860gMT.d;
                    if (c1165070gJa != null) {
                        c1165070gJa.Yk1(trendingWordsShowMobEvent, c1166860gMT.c);
                    }
                    SugExtraInfo sugExtraInfoLJ6 = searchSugEntity2.LJ();
                    if (sugExtraInfoLJ6 != null && sugExtraInfoLJ6.getTrackerExtra() != null) {
                        trendingWordsShowMobEvent.appendExtraParams(sugExtraInfoLJ6.getTrackerExtra());
                    }
                    Map<String, C0ZDI> map = C1163810gHY.LIZ;
                    C1162890gG4.LIZ(c1166860gMT.e, trendingWordsShowMobEvent);
                    trendingWordsShowMobEvent.post();
                }
            }
        });
        if (this.i == null) {
            ViewGroup viewGroup = this.h;
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
            }
            Context context = this.itemView.getContext();
            if (context != null && (annieXLynxModelI2 = i2(i, searchSugEntity, str, str2)) != null) {
                AnnieXLynxView annieXLynxViewCreateLynxView = AnnieXApiKt.createLynxView(AnnieX.INSTANCE, context, annieXLynxModelI2);
                annieXLynxViewCreateLynxView.load(annieXLynxModelI2, null, null);
                ViewGroup viewGroup2 = this.h;
                if (viewGroup2 != null) {
                    viewGroup2.addView(annieXLynxViewCreateLynxView);
                }
                this.i = annieXLynxViewCreateLynxView;
                return;
            }
            return;
        }
        AnnieXLynxModel annieXLynxModelI22 = i2(i, searchSugEntity, str, str2);
        if (annieXLynxModelI22 == null || (annieXLynxView = this.i) == null) {
            return;
        }
        annieXLynxView.load(annieXLynxModelI22, null, null);
    }

    public final AnnieXLynxModel i2(int i, SearchSugEntity searchSugEntity, String str, String str2) {
        C1166900gMX c1166900gMX;
        String strLIZ;
        String str3;
        String str4 = str;
        String strJ2 = j2(searchSugEntity);
        if (StringsKt__StringsKt.isBlank(strJ2) || (c1166900gMX = C1166890gMW.LIZ().LIZ().get(strJ2)) == null || (strLIZ = c1166900gMX.LIZ()) == null || StringsKt__StringsKt.isBlank(strLIZ)) {
            return null;
        }
        AnnieXLynxModelBuilder annieXLynxModelBuilder = new AnnieXLynxModelBuilder("default_bid", MapsKt__MapsKt.emptyMap(), new LynxViewBuilderParams(false, ThreadStrategyForRendering.ALL_ON_UI, null, null, 0, 0, 1.0f, false, false, null, true, -1, -1, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), MapsKt__MapsKt.emptyMap(), null, false, true, false, false, null, false, 1.0f), false);
        Uri uri = Uri.parse(strLIZ);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        HashMap map = new HashMap();
        SearchEnterParam searchEnterParam = this.f;
        if (searchEnterParam != null) {
            String enterSearchFrom = searchEnterParam.getEnterSearchFrom();
            if (enterSearchFrom == null) {
                enterSearchFrom = "";
            }
            map.put("enter_from", enterSearchFrom);
            String enterFromSecond = searchEnterParam.getEnterFromSecond();
            if (enterFromSecond == null) {
                enterFromSecond = "";
            }
            map.put("enter_from_second", enterFromSecond);
            String searchStyle = searchEnterParam.getSearchStyle();
            if (searchStyle == null) {
                searchStyle = "";
            }
            map.put("globalProps", searchStyle);
            map.put("is_saas", 0);
            C1166880gMV c1166880gMVLIZ = C1166890gMW.LIZ();
            map.put("item_height", Double.valueOf(h2(searchSugEntity)));
            HashMap map2 = new HashMap();
            map2.put("middle_info_extra", searchEnterParam.getIntermediatePageParams());
            map2.put("sug_entity", ECHybridGsonUtilKt.toJSONString(searchSugEntity));
            map2.put("position", Integer.valueOf(i));
            if (str4 == null) {
                str4 = "";
            }
            map2.put("requestId", str4);
            if (str2 == null) {
                str3 = "";
            } else {
                str3 = str2;
            }
            map2.put("keyword", str3);
            map.put("biz", map2);
            if (str2 == null) {
                str2 = "";
            }
            C1167060gMn c1167060gMnLIZ = C1166910gMY.LIZ(str2);
            HashMap map3 = new HashMap();
            map3.put("start_time", Long.valueOf(c1167060gMnLIZ.LIZIZ));
            map3.put("network_start_time", Long.valueOf(c1167060gMnLIZ.LIZJ));
            map3.put("network_end_time", Long.valueOf(c1167060gMnLIZ.LIZLLL));
            map.put("sug_performance", map3);
            HashMap map4 = new HashMap();
            Iterator<String> it = c1166880gMVLIZ.LIZIZ().iterator();
            while (it.hasNext()) {
                String next = it.next();
                Object valueByKey = ConfigCenter.getInstance().getValueByKey(next);
                if (valueByKey == null) {
                    valueByKey = "";
                }
                map4.put(next, valueByKey);
            }
            Iterator<String> it2 = c1166880gMVLIZ.LIZJ().iterator();
            while (it2.hasNext()) {
                String next2 = it2.next();
                Object valueByKey2 = ConfigCenter.getInstance().getValueByKey(next2);
                if (valueByKey2 == null) {
                    valueByKey2 = "";
                }
                map4.put(next2, valueByKey2);
            }
            map.put("settings", map4);
        }
        return annieXLynxModelBuilder.build(uri, false, null, map, "annieXCard");
    }
}
