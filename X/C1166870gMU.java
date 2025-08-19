package X;

import Y.ACListenerS8S1201000_26;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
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
import com.lynx.tasm.ThreadStrategyForRendering;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.discover.commodity.helper.VideoInfoExtraHelper;
import com.ss.android.ugc.aweme.discover.model.SearchSugEntity;
import com.ss.android.ugc.aweme.discover.model.suggest.EcomSearchLynxData;
import com.ss.android.ugc.aweme.discover.model.suggest.GoodsType;
import com.ss.android.ugc.aweme.discover.model.suggest.SugExtraInfo;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.search.common.ECSearchViewModel;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.result.sug.ECSearchSugFragment;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsShowMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* renamed from: X.0gMU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1166870gMU extends RecyclerView.ViewHolder implements InterfaceC1165160gJj {
    public static final /* synthetic */ int h = 0;
    public final InterfaceC1164620gIr a;
    public long b;
    public final SearchEnterParam c;
    public final ViewGroup d;
    public AnnieXLynxView e;
    public final View f;
    public final double g;

    public final double h2(SearchSugEntity searchSugEntity) {
        C1166900gMX c1166900gMX = C1166890gMW.LIZ().LIZ().get(j2(searchSugEntity));
        if (c1166900gMX != null) {
            return c1166900gMX.LIZIZ();
        }
        return this.g;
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
    public C1166870gMU(View itemView, InterfaceC1164620gIr interfaceC1164620gIr, Fragment fragment) {
        ECSearchParam eCSearchParam;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = interfaceC1164620gIr;
        this.d = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.g2q);
        this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.g2r);
        this.g = 44.0d;
        UIUtils.updateLayout(itemView, -3, UnitUtils.dp2px(44.0d));
        if (itemView.getContext() instanceof FragmentActivity) {
            Fragment parentFragment = null;
            if (fragment != null && !fragment.isDetached() && (fragment instanceof ECSearchSugFragment)) {
                parentFragment = fragment.getParentFragment();
            }
            ECSearchViewModel eCSearchViewModelLIZ = C0YJD.LIZ(parentFragment);
            if (eCSearchViewModelLIZ != null && (eCSearchParam = eCSearchViewModelLIZ.j) != null) {
                this.c = eCSearchParam.getSearchEnterParam();
            }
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
        SugExtraInfo sugExtraInfoLJ = searchSugEntity.LJ();
        if (sugExtraInfoLJ != null && (ecomSearchLynxData = sugExtraInfoLJ.getEcomSearchLynxData()) != null) {
            jumpType = ecomSearchLynxData.getJumpType();
        } else {
            jumpType = null;
        }
        if (Intrinsics.areEqual(jumpType, "search")) {
            View view = this.f;
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = this.f;
            if (view2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS8S1201000_26(i, this, searchSugEntity, str, 4));
            }
        } else {
            View view3 = this.f;
            if (view3 != null) {
                view3.setVisibility(8);
            }
            View view4 = this.f;
            if (view4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, null);
            }
        }
        UIUtils.updateLayout(this.itemView, -3, UnitUtils.dp2px(h2(searchSugEntity)));
        TimonTransmit.android_view_View_post(this.itemView, new Runnable() { // from class: X.0gJu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String id;
                String specialType;
                String tagText;
                String poiId;
                String previousPage;
                ArrayList<String> ecomInterveneQuerySpreadIds;
                C1166870gMU c1166870gMU = this.a;
                int i2 = i;
                SearchSugEntity searchSugEntity2 = searchSugEntity;
                c1166870gMU.getClass();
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
                    SugExtraInfo sugExtraInfoLJ3 = searchSugEntity2.LJ();
                    if (sugExtraInfoLJ3 != null) {
                        tagText = sugExtraInfoLJ3.getTagText();
                    } else {
                        tagText = null;
                    }
                    String str3 = C1176270gbe.LJIJ;
                    TrendingWordsShowMobEvent trendingWordsShowMobEvent = new TrendingWordsShowMobEvent();
                    trendingWordsShowMobEvent.LJJIJIL(id);
                    trendingWordsShowMobEvent.LLIIL("sug");
                    trendingWordsShowMobEvent.LLIIIZ(searchSugEntity2.LIZ());
                    trendingWordsShowMobEvent.LLIIJLIL(Integer.valueOf(i2));
                    trendingWordsShowMobEvent.LLF(GoodsType.LIZIZ(searchSugEntity2));
                    trendingWordsShowMobEvent.LJJL(searchSugEntity2.LIZJ());
                    trendingWordsShowMobEvent.LLFZ(specialType);
                    trendingWordsShowMobEvent.LLIIIL(tagText);
                    trendingWordsShowMobEvent.LJLLLLLL(id);
                    SearchEnterParam searchEnterParam = c1166870gMU.c;
                    if (searchEnterParam != null) {
                        poiId = searchEnterParam.getPoiId();
                    } else {
                        poiId = null;
                    }
                    trendingWordsShowMobEvent.LJJLIIIJLLLLLLLZ(poiId);
                    trendingWordsShowMobEvent.LJJLJLI(C1165310gJy.LIZJ(searchSugEntity2));
                    trendingWordsShowMobEvent.LJJLIL(C1165310gJy.LIZLLL(searchSugEntity2));
                    trendingWordsShowMobEvent.LJJLJ(C1165310gJy.LJ(searchSugEntity2));
                    trendingWordsShowMobEvent.LJLJL(VideoInfoExtraHelper.LIZ(c1166870gMU.c));
                    trendingWordsShowMobEvent.LLD(3);
                    trendingWordsShowMobEvent.LJLLL(str3);
                    SearchEnterParam searchEnterParam2 = c1166870gMU.c;
                    if (searchEnterParam2 == null) {
                        previousPage = null;
                    } else {
                        previousPage = searchEnterParam2.getPreviousPage();
                    }
                    trendingWordsShowMobEvent.LJJJ(previousPage);
                    trendingWordsShowMobEvent.appendExtraParams(searchSugEntity2.LIZIZ());
                    TrendingWordsShowMobEvent trendingWordsShowMobEvent2 = trendingWordsShowMobEvent;
                    trendingWordsShowMobEvent2.LLIIIJ("0");
                    C1IUN c1iun = C1IUN.LIZJ;
                    trendingWordsShowMobEvent2.LJLLI(c1iun.LLLLZI().getGoldTypeMobParam("search"));
                    trendingWordsShowMobEvent2.LJLJLLL();
                    trendingWordsShowMobEvent2.LLIFFJFJJ(C1165310gJy.LJI(searchSugEntity2, c1166870gMU.c));
                    trendingWordsShowMobEvent2.LJLZ(C1165310gJy.LJFF(searchSugEntity2));
                    trendingWordsShowMobEvent2.LLII(C1165310gJy.LJII(searchSugEntity2));
                    String searchSessionId = c1iun.getSearchSessionId();
                    C8398039t c8398039t = InterfaceC1992507kW.LIZ;
                    trendingWordsShowMobEvent2.LJ("search_session_id", searchSessionId, c8398039t);
                    trendingWordsShowMobEvent2.LJ("ecom_lynx_type", c1166870gMU.j2(searchSugEntity2), c8398039t);
                    SugExtraInfo sugExtraInfoLJ4 = searchSugEntity2.LJ();
                    if (sugExtraInfoLJ4 != null && (ecomInterveneQuerySpreadIds = sugExtraInfoLJ4.getEcomInterveneQuerySpreadIds()) != null) {
                        jSONString = ECHybridGsonUtilKt.toJSONString(ecomInterveneQuerySpreadIds);
                    }
                    trendingWordsShowMobEvent2.LJ("ecom_intervene_query_spread_ids", jSONString, c8398039t);
                    trendingWordsShowMobEvent2.post();
                }
            }
        });
        if (this.e == null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.d);
            Context context = this.itemView.getContext();
            if (context != null && (annieXLynxModelI2 = i2(i, searchSugEntity, str, str2)) != null) {
                AnnieXLynxView annieXLynxViewCreateLynxView = AnnieXApiKt.createLynxView(AnnieX.INSTANCE, context, annieXLynxModelI2);
                annieXLynxViewCreateLynxView.load(annieXLynxModelI2, null, null);
                this.d.addView(annieXLynxViewCreateLynxView);
                this.e = annieXLynxViewCreateLynxView;
                return;
            }
            return;
        }
        AnnieXLynxModel annieXLynxModelI22 = i2(i, searchSugEntity, str, str2);
        if (annieXLynxModelI22 == null || (annieXLynxView = this.e) == null) {
            return;
        }
        annieXLynxView.load(annieXLynxModelI22, null, null);
    }

    public final AnnieXLynxModel i2(int i, SearchSugEntity searchSugEntity, String str, String str2) {
        SugExtraInfo sugExtraInfoLJ;
        EcomSearchLynxData ecomSearchLynxData;
        String sugType;
        C1166900gMX c1166900gMX;
        String strLIZ;
        SearchEnterParam searchEnterParam;
        String str3;
        String str4 = str;
        if (searchSugEntity == null || (sugExtraInfoLJ = searchSugEntity.LJ()) == null || (ecomSearchLynxData = sugExtraInfoLJ.getEcomSearchLynxData()) == null || (sugType = ecomSearchLynxData.getSugType()) == null || StringsKt__StringsKt.isBlank(sugType) || (c1166900gMX = C1166890gMW.LIZ().LIZ().get(sugType)) == null || (strLIZ = c1166900gMX.LIZ()) == null || StringsKt__StringsKt.isBlank(strLIZ)) {
            return null;
        }
        AnnieXLynxModelBuilder annieXLynxModelBuilder = new AnnieXLynxModelBuilder("default_bid", MapsKt__MapsKt.emptyMap(), new LynxViewBuilderParams(false, ThreadStrategyForRendering.ALL_ON_UI, null, null, 0, 0, 1.0f, false, false, null, true, -1, -1, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), MapsKt__MapsKt.emptyMap(), null, false, true, false, false, null, false, 1.0f), false);
        Uri uri = Uri.parse(strLIZ);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        HashMap map = new HashMap();
        if ((searchSugEntity instanceof SearchSugEntity) && (searchEnterParam = this.c) != null) {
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
            map.put("is_saas", 1);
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
            C1167010gMi c1167010gMiLIZ = C1166930gMa.LIZ(str2);
            HashMap map3 = new HashMap();
            map3.put("start_time", Long.valueOf(c1167010gMiLIZ.LIZIZ));
            map3.put("network_start_time", Long.valueOf(c1167010gMiLIZ.LIZJ));
            map3.put("network_end_time", Long.valueOf(c1167010gMiLIZ.LIZLLL));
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
