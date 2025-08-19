package X;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.ecom.arch.slice.render.ISlcActionHandler;
import com.bytedance.android.ecom.arch.slice.render.SlcCreateViewInfo;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo;
import com.bytedance.android.ecom.arch.slice.render.SliceRender;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.ConfigCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.discover.commodity.helper.VideoInfoExtraHelper;
import com.ss.android.ugc.aweme.discover.model.SearchSugEntity;
import com.ss.android.ugc.aweme.discover.model.suggest.EcSearchSliceBffData;
import com.ss.android.ugc.aweme.discover.model.suggest.EcomSearchLynxData;
import com.ss.android.ugc.aweme.discover.model.suggest.GoodsType;
import com.ss.android.ugc.aweme.discover.model.suggest.SugExtraInfo;
import com.ss.android.ugc.aweme.discover.model.suggest.SugGoodsKt;
import com.ss.android.ugc.aweme.discover.model.suggest.Word;
import com.ss.android.ugc.aweme.search.common.ECSearchViewModel;
import com.ss.android.ugc.aweme.search.common.bean.ECSearchParam;
import com.ss.android.ugc.aweme.search.common.result.sug.ECSearchSugFragment;
import com.ss.android.ugc.aweme.search.mob.SearchGuideRobotClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchGuideRobotShowMobEvent;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsShowMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0gK1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1165340gK1 extends RecyclerView.ViewHolder implements InterfaceC1165160gJj {
    public static final /* synthetic */ int i = 0;
    public final FrameLayout a;
    public final InterfaceC1164620gIr b;
    public final SlcRenderContext c;
    public final SearchEnterParam d;
    public View e;
    public SlcTemplateViewInfo f;
    public C1163950gHm g;
    public final C1165350gK2 h;

    public final void i2(int i2, SearchSugEntity searchSugEntity) {
        String id;
        String specialType;
        String tagText;
        String id2;
        String poiId;
        String previousPage;
        String sugType;
        EcSearchSliceBffData ecSearchSliceBffData;
        HashMap<String, Object> trendingEventParams;
        String str;
        ArrayList<String> ecomInterveneQuerySpreadIds;
        EcomSearchLynxData ecomSearchLynxData;
        TrendingWordsClickMobEvent trendingWordsClickMobEvent = new TrendingWordsClickMobEvent();
        Word wordLJI = searchSugEntity.LJI();
        if (wordLJI != null) {
            id = wordLJI.getId();
        } else {
            id = null;
        }
        trendingWordsClickMobEvent.LJJIJIL(id);
        trendingWordsClickMobEvent.LLIIL("sug");
        trendingWordsClickMobEvent.LLIIIZ(searchSugEntity.LIZ());
        trendingWordsClickMobEvent.LLIIJLIL(Integer.valueOf(i2));
        SugExtraInfo sugExtraInfoLJ = searchSugEntity.LJ();
        if (sugExtraInfoLJ != null) {
            specialType = sugExtraInfoLJ.getSpecialType();
        } else {
            specialType = null;
        }
        trendingWordsClickMobEvent.LLFZ(specialType);
        SugExtraInfo sugExtraInfoLJ2 = searchSugEntity.LJ();
        if (sugExtraInfoLJ2 != null) {
            tagText = sugExtraInfoLJ2.getTagText();
        } else {
            tagText = null;
        }
        trendingWordsClickMobEvent.LLIIIL(tagText);
        trendingWordsClickMobEvent.LLF(SugGoodsKt.LIZLLL(searchSugEntity));
        trendingWordsClickMobEvent.LL(GoodsType.LIZ(searchSugEntity));
        Word wordLJI2 = searchSugEntity.LJI();
        if (wordLJI2 != null) {
            id2 = wordLJI2.getId();
        } else {
            id2 = null;
        }
        trendingWordsClickMobEvent.LJLLLLLL(id2);
        SearchEnterParam searchEnterParam = this.d;
        if (searchEnterParam != null) {
            poiId = searchEnterParam.getPoiId();
        } else {
            poiId = null;
        }
        trendingWordsClickMobEvent.LJJLIIIJLLLLLLLZ(poiId);
        trendingWordsClickMobEvent.LJJL(searchSugEntity.LIZJ());
        Map<String, String> mapLIZIZ = searchSugEntity.LIZIZ();
        if (mapLIZIZ == null) {
            mapLIZIZ = MapsKt__MapsKt.emptyMap();
        }
        trendingWordsClickMobEvent.appendExtraParams(mapLIZIZ);
        TrendingWordsClickMobEvent trendingWordsClickMobEvent2 = trendingWordsClickMobEvent;
        trendingWordsClickMobEvent2.LJJLJLI(C1165310gJy.LIZJ(searchSugEntity));
        trendingWordsClickMobEvent2.LJJLIL(C1165310gJy.LIZLLL(searchSugEntity));
        trendingWordsClickMobEvent2.LJJLJ(C1165310gJy.LJ(searchSugEntity));
        trendingWordsClickMobEvent2.LJLJL(VideoInfoExtraHelper.LIZ(this.d));
        trendingWordsClickMobEvent2.LLD(3);
        trendingWordsClickMobEvent2.LJLLL(C1176270gbe.LJIJ);
        SearchEnterParam searchEnterParam2 = this.d;
        if (searchEnterParam2 != null) {
            previousPage = searchEnterParam2.getPreviousPage();
        } else {
            previousPage = null;
        }
        trendingWordsClickMobEvent2.LJJJ(previousPage);
        trendingWordsClickMobEvent2.LLIIIJ("0");
        C1IUN c1iun = C1IUN.LIZJ;
        trendingWordsClickMobEvent2.LJLLI(c1iun.LLLLZI().getGoldTypeMobParam("search"));
        trendingWordsClickMobEvent2.LJLJLLL();
        trendingWordsClickMobEvent2.LLIFFJFJJ(C1165310gJy.LJI(searchSugEntity, this.d));
        trendingWordsClickMobEvent2.LJLZ(C1165310gJy.LJFF(searchSugEntity));
        trendingWordsClickMobEvent2.LLII(C1165310gJy.LJII(searchSugEntity));
        trendingWordsClickMobEvent2.LJJI("search_session_id", c1iun.getSearchSessionId());
        SugExtraInfo sugExtraInfoLJ3 = searchSugEntity.LJ();
        if (sugExtraInfoLJ3 == null || (ecomSearchLynxData = sugExtraInfoLJ3.getEcomSearchLynxData()) == null || (sugType = ecomSearchLynxData.getSugType()) == null) {
            sugType = "";
        }
        trendingWordsClickMobEvent2.LJJI("ecom_lynx_type", sugType);
        trendingWordsClickMobEvent2.LJJI("session_id", C1166260gLV.LIZ());
        SugExtraInfo sugExtraInfoLJ4 = searchSugEntity.LJ();
        if (sugExtraInfoLJ4 != null && (ecomInterveneQuerySpreadIds = sugExtraInfoLJ4.getEcomInterveneQuerySpreadIds()) != null && !ecomInterveneQuerySpreadIds.isEmpty()) {
            trendingWordsClickMobEvent2.LJJI("ecom_intervene_query_spread_ids", ECHybridGsonUtilKt.toJSONString(ecomInterveneQuerySpreadIds));
        }
        SugExtraInfo sugExtraInfoLJ5 = searchSugEntity.LJ();
        if (sugExtraInfoLJ5 != null && (ecSearchSliceBffData = sugExtraInfoLJ5.getEcSearchSliceBffData()) != null && (trendingEventParams = ecSearchSliceBffData.getTrendingEventParams()) != null) {
            for (Map.Entry<String, Object> entry : trendingEventParams.entrySet()) {
                Object value = entry.getValue();
                if (value instanceof String) {
                    str = (String) value;
                } else {
                    str = null;
                }
                if (entry.getKey().length() > 0 && str != null && str.length() != 0) {
                    trendingWordsClickMobEvent2.LJJI(entry.getKey(), str);
                }
            }
        }
        trendingWordsClickMobEvent2.post();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0gK2] */
    public C1165340gK1(FrameLayout rootView, InterfaceC1164620gIr interfaceC1164620gIr, Fragment fragment, SlcRenderContext slcRenderContext) {
        Fragment parentFragment;
        ECSearchParam eCSearchParam;
        super(rootView);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = rootView;
        this.b = interfaceC1164620gIr;
        this.c = slcRenderContext;
        this.h = new ISlcActionHandler() { // from class: X.0gK2
            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            @Override // com.bytedance.android.ecom.arch.slice.render.ISlcActionHandler
            public final void handleAction(IAction action, View targetView) {
                C1163950gHm c1163950gHm;
                Object obj;
                final String str;
                Map map;
                String str2;
                String str3;
                C1163950gHm c1163950gHm2;
                C1163950gHm c1163950gHm3;
                String enterSearchFrom;
                String enterFromSecond;
                Context context;
                C1163950gHm c1163950gHm4;
                Object obj2;
                Map map2;
                Object obj3;
                String str4;
                String str5;
                String string;
                SlcCommonAction slcCommonAction;
                Map<String, Object> data;
                Intrinsics.checkNotNullParameter(action, "action");
                Intrinsics.checkNotNullParameter(targetView, "targetView");
                C1165340gK1 c1165340gK1 = this.a;
                c1165340gK1.getClass();
                String type = action.getType();
                String str6 = "";
                String ecomSceneId = null;
                switch (type.hashCode()) {
                    case -1462734911:
                        if (type.equals("PredictSearch") && (c1163950gHm = c1165340gK1.g) != null) {
                            SearchSugEntity searchSugEntity = c1163950gHm.LIZ;
                            String str7 = c1163950gHm.LIZIZ;
                            int i2 = c1163950gHm.LIZJ;
                            InterfaceC1164620gIr interfaceC1164620gIr2 = c1165340gK1.b;
                            if (interfaceC1164620gIr2 != null) {
                                String strLIZJ = C21579419Qn.LIZJ();
                                if (strLIZJ != null) {
                                    str6 = strLIZJ;
                                }
                                interfaceC1164620gIr2.Dh(i2, searchSugEntity, str7, str6);
                                break;
                            }
                        }
                        break;
                    case -1169095749:
                        if (type.equals("OnShowAppLogEvent")) {
                            Map<String, Object> params = action.getParams();
                            if (params != null) {
                                obj = params.get("event_name");
                            } else {
                                obj = null;
                            }
                            if ((obj instanceof String) && (str = (String) obj) != null && str.length() != 0) {
                                AbstractC621880OKp<C1165360gK3> abstractC621880OKp = new AbstractC621880OKp<C1165360gK3>(str) { // from class: X.0gK3
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(str);
                                        Intrinsics.checkNotNullParameter(str, "event");
                                    }
                                };
                                Object obj4 = params.get("event_params");
                                if ((obj4 instanceof Map) && (map = (Map) obj4) != null) {
                                    for (Map.Entry entry : map.entrySet()) {
                                        Object key = entry.getKey();
                                        if (key instanceof String) {
                                            str2 = (String) key;
                                        } else {
                                            str2 = null;
                                        }
                                        Object value = entry.getValue();
                                        if (value instanceof String) {
                                            str3 = (String) value;
                                        } else {
                                            str3 = null;
                                        }
                                        if (str2 != null && str2.length() != 0 && str3 != null && str3.length() != 0) {
                                            abstractC621880OKp.LIZJ(str2, str3);
                                        }
                                    }
                                }
                                abstractC621880OKp.LIZLLL();
                                break;
                            }
                        }
                        break;
                    case 1225644955:
                        if (type.equals("ClickDoSearch") && (c1163950gHm2 = c1165340gK1.g) != null) {
                            SearchSugEntity searchSugEntity2 = c1163950gHm2.LIZ;
                            String str8 = c1163950gHm2.LIZIZ;
                            int i3 = c1163950gHm2.LIZJ;
                            c1165340gK1.i2(i3, searchSugEntity2);
                            InterfaceC1164620gIr interfaceC1164620gIr3 = c1165340gK1.b;
                            if (interfaceC1164620gIr3 != null) {
                                interfaceC1164620gIr3.qK(i3, searchSugEntity2, str8);
                                break;
                            }
                        }
                        break;
                    case 1359334486:
                        if (type.equals("ClickGuideRobot") && (c1163950gHm3 = c1165340gK1.g) != null) {
                            SearchSugEntity searchSugEntity3 = c1163950gHm3.LIZ;
                            int i4 = c1163950gHm3.LIZJ;
                            View itemView = c1165340gK1.itemView;
                            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                            if (C1165310gJy.LJIIIIZZ(searchSugEntity3)) {
                                SearchGuideRobotClickMobEvent searchGuideRobotClickMobEvent = new SearchGuideRobotClickMobEvent();
                                searchGuideRobotClickMobEvent.LJJI("words_source", "sug");
                                searchGuideRobotClickMobEvent.LJJI("words_content", searchSugEntity3.LIZ());
                                searchGuideRobotClickMobEvent.LJJI("words_position", String.valueOf(Integer.valueOf(i4)));
                                SearchEnterParam searchEnterParam = c1165340gK1.d;
                                if (searchEnterParam == null || (enterSearchFrom = searchEnterParam.getEnterSearchFrom()) == null) {
                                    enterSearchFrom = "";
                                }
                                searchGuideRobotClickMobEvent.LJJIJIIJI(enterSearchFrom);
                                SearchEnterParam searchEnterParam2 = c1165340gK1.d;
                                if (searchEnterParam2 != null && (enterFromSecond = searchEnterParam2.getEnterFromSecond()) != null) {
                                    str6 = enterFromSecond;
                                }
                                searchGuideRobotClickMobEvent.LJJJLL(str6);
                                searchGuideRobotClickMobEvent.LJJLIIIJL(C1165310gJy.LIZIZ(searchSugEntity3.LIZIZ()));
                                searchGuideRobotClickMobEvent.LJJLIIIJ(C1165310gJy.LIZ(searchSugEntity3.LIZIZ()));
                                searchGuideRobotClickMobEvent.LJJIIJ("a1128.b37436.c627258.d704348");
                                searchGuideRobotClickMobEvent.post();
                                Context context2 = itemView.getContext();
                                if (context2 != null) {
                                    C1165310gJy.LJIIIZ(context2, searchSugEntity3, itemView);
                                    break;
                                }
                            }
                        }
                        break;
                    case 1638529043:
                        if (type.equals("ClickOpenSchema") && (context = c1165340gK1.itemView.getContext()) != null && (c1163950gHm4 = c1165340gK1.g) != null) {
                            if ((action instanceof SlcCommonAction) && (slcCommonAction = (SlcCommonAction) action) != null && (data = slcCommonAction.getData()) != null) {
                                obj2 = data.get("fields");
                            } else {
                                obj2 = null;
                            }
                            if (obj2 instanceof Map) {
                                map2 = (Map) obj2;
                                if (map2 != null) {
                                    obj3 = map2.get("schema");
                                }
                                if (!(obj3 instanceof String) && (str4 = (String) obj3) != null && str4.length() != 0) {
                                    Object obj5 = map2.get("btm");
                                    if (obj5 instanceof String) {
                                        str5 = (String) obj5;
                                    } else {
                                        str5 = null;
                                    }
                                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, str4);
                                    if (str5 != null && str5.length() != 0) {
                                        BtmSDK btmSDK = BtmSDK.INSTANCE;
                                        PageFinder pageFinderVia = PageFinder.via(c1165340gK1.itemView);
                                        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                                        smartRouteBuildRoute.withParam("source_btm_token", btmSDK.createJumpSourceBtmToken(str5, pageFinderVia, null));
                                    }
                                    Object obj6 = map2.get("trans_ecom_scene_id");
                                    if (obj6 != null) {
                                        string = obj6.toString();
                                    } else {
                                        string = null;
                                    }
                                    if (Intrinsics.areEqual(string, ProfileManager.VERSION)) {
                                        SearchEnterParam searchEnterParam3 = c1165340gK1.d;
                                        if (searchEnterParam3 != null) {
                                            ecomSceneId = searchEnterParam3.getEcomSceneId();
                                        }
                                        if (StringExtKt.isNotNullOrEmpty(ecomSceneId)) {
                                            smartRouteBuildRoute.withParam("ecom_scene_id", ecomSceneId);
                                        }
                                    }
                                    smartRouteBuildRoute.open();
                                    c1165340gK1.i2(c1163950gHm4.LIZJ, c1163950gHm4.LIZ);
                                    break;
                                }
                            } else {
                                map2 = null;
                            }
                            obj3 = null;
                            if (!(obj3 instanceof String)) {
                            }
                        }
                        break;
                }
            }
        };
        if (fragment != null) {
            fragment.getActivity();
        }
        SearchEnterParam searchEnterParam = null;
        if (fragment != null && !fragment.isDetached() && (fragment instanceof ECSearchSugFragment)) {
            parentFragment = fragment.getParentFragment();
        } else {
            parentFragment = null;
        }
        ECSearchViewModel eCSearchViewModelLIZ = C0YJD.LIZ(parentFragment);
        if (eCSearchViewModelLIZ != null && (eCSearchParam = eCSearchViewModelLIZ.j) != null) {
            searchEnterParam = eCSearchParam.getSearchEnterParam();
        }
        this.d = searchEnterParam;
    }

    @Override // X.InterfaceC1165160gJj
    public final void LLFZ(final int i2, final SearchSugEntity searchSugEntity, String str, String str2) {
        String str3;
        int itemHeight;
        EcSearchSliceBffData ecSearchSliceBffData;
        View view;
        EcSearchSliceBffData ecSearchSliceBffData2;
        if (searchSugEntity == null) {
            return;
        }
        String str4 = "";
        if (str == null) {
            str3 = "";
        } else {
            str3 = str;
        }
        if (str2 != null) {
            str4 = str2;
        }
        this.g = new C1163950gHm(i2, searchSugEntity, str3, str4);
        SugExtraInfo sugExtraInfoLJ = searchSugEntity.LJ();
        if (sugExtraInfoLJ != null && (ecSearchSliceBffData2 = sugExtraInfoLJ.getEcSearchSliceBffData()) != null) {
            itemHeight = ecSearchSliceBffData2.getItemHeight();
        } else {
            itemHeight = 44;
        }
        UIUtils.updateLayout(this.itemView, -3, UnitUtils.dp2px(itemHeight));
        TimonTransmit.android_view_View_post(this.itemView, new Runnable() { // from class: X.0gJw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String id;
                String specialType;
                String tagText;
                String id2;
                String poiId;
                String previousPage;
                EcSearchSliceBffData ecSearchSliceBffData3;
                HashMap<String, Object> trendingEventParams;
                String str5;
                ArrayList<String> ecomInterveneQuerySpreadIds;
                EcomSearchLynxData ecomSearchLynxData;
                String sugType;
                String enterSearchFrom;
                String enterFromSecond;
                C1165340gK1 c1165340gK1 = this.a;
                int i3 = i2;
                SearchSugEntity searchSugEntity2 = searchSugEntity;
                c1165340gK1.getClass();
                if (!searchSugEntity2.LJIIIIZZ()) {
                    searchSugEntity2.LJIIL(true);
                    String str6 = "";
                    if (C1165310gJy.LJIIIIZZ(searchSugEntity2)) {
                        SearchGuideRobotShowMobEvent searchGuideRobotShowMobEvent = new SearchGuideRobotShowMobEvent();
                        searchGuideRobotShowMobEvent.LJJI("words_source", "sug");
                        searchGuideRobotShowMobEvent.LJJI("words_content", searchSugEntity2.LIZ());
                        searchGuideRobotShowMobEvent.LJJI("words_position", String.valueOf(Integer.valueOf(i3)));
                        SearchEnterParam searchEnterParam = c1165340gK1.d;
                        if (searchEnterParam == null || (enterSearchFrom = searchEnterParam.getEnterSearchFrom()) == null) {
                            enterSearchFrom = "";
                        }
                        searchGuideRobotShowMobEvent.LJJIJIIJI(enterSearchFrom);
                        SearchEnterParam searchEnterParam2 = c1165340gK1.d;
                        if (searchEnterParam2 != null && (enterFromSecond = searchEnterParam2.getEnterFromSecond()) != null) {
                            str6 = enterFromSecond;
                        }
                        searchGuideRobotShowMobEvent.LJJJLL(str6);
                        searchGuideRobotShowMobEvent.LJJLIIIJL(C1165310gJy.LIZIZ(searchSugEntity2.LIZIZ()));
                        searchGuideRobotShowMobEvent.LJJLIIIJ(C1165310gJy.LIZ(searchSugEntity2.LIZIZ()));
                        searchGuideRobotShowMobEvent.LJJIIJ("a1128.b37436.c627258.d704348");
                        searchGuideRobotShowMobEvent.post();
                        return;
                    }
                    TrendingWordsShowMobEvent trendingWordsShowMobEvent = new TrendingWordsShowMobEvent();
                    Word wordLJI = searchSugEntity2.LJI();
                    if (wordLJI != null) {
                        id = wordLJI.getId();
                    } else {
                        id = null;
                    }
                    trendingWordsShowMobEvent.LJJIJIL(id);
                    trendingWordsShowMobEvent.LLIIL("sug");
                    trendingWordsShowMobEvent.LLIIIZ(searchSugEntity2.LIZ());
                    trendingWordsShowMobEvent.LLIIJLIL(Integer.valueOf(i3));
                    trendingWordsShowMobEvent.LLF(GoodsType.LIZIZ(searchSugEntity2));
                    trendingWordsShowMobEvent.LJJL(searchSugEntity2.LIZJ());
                    SugExtraInfo sugExtraInfoLJ2 = searchSugEntity2.LJ();
                    if (sugExtraInfoLJ2 != null) {
                        specialType = sugExtraInfoLJ2.getSpecialType();
                    } else {
                        specialType = null;
                    }
                    trendingWordsShowMobEvent.LLFZ(specialType);
                    SugExtraInfo sugExtraInfoLJ3 = searchSugEntity2.LJ();
                    if (sugExtraInfoLJ3 != null) {
                        tagText = sugExtraInfoLJ3.getTagText();
                    } else {
                        tagText = null;
                    }
                    trendingWordsShowMobEvent.LLIIIL(tagText);
                    Word wordLJI2 = searchSugEntity2.LJI();
                    if (wordLJI2 != null) {
                        id2 = wordLJI2.getId();
                    } else {
                        id2 = null;
                    }
                    trendingWordsShowMobEvent.LJLLLLLL(id2);
                    SearchEnterParam searchEnterParam3 = c1165340gK1.d;
                    if (searchEnterParam3 != null) {
                        poiId = searchEnterParam3.getPoiId();
                    } else {
                        poiId = null;
                    }
                    trendingWordsShowMobEvent.LJJLIIIJLLLLLLLZ(poiId);
                    trendingWordsShowMobEvent.LJJLJLI(C1165310gJy.LIZJ(searchSugEntity2));
                    trendingWordsShowMobEvent.LJJLIL(C1165310gJy.LIZLLL(searchSugEntity2));
                    trendingWordsShowMobEvent.LJJLJ(C1165310gJy.LJ(searchSugEntity2));
                    trendingWordsShowMobEvent.LJLJL(VideoInfoExtraHelper.LIZ(c1165340gK1.d));
                    trendingWordsShowMobEvent.LLD(3);
                    trendingWordsShowMobEvent.LJLLL(C1176270gbe.LJIJ);
                    SearchEnterParam searchEnterParam4 = c1165340gK1.d;
                    if (searchEnterParam4 != null) {
                        previousPage = searchEnterParam4.getPreviousPage();
                    } else {
                        previousPage = null;
                    }
                    trendingWordsShowMobEvent.LJJJ(previousPage);
                    Map<String, String> mapLIZIZ = searchSugEntity2.LIZIZ();
                    if (mapLIZIZ == null) {
                        mapLIZIZ = MapsKt__MapsKt.emptyMap();
                    }
                    trendingWordsShowMobEvent.appendExtraParams(mapLIZIZ);
                    TrendingWordsShowMobEvent trendingWordsShowMobEvent2 = trendingWordsShowMobEvent;
                    trendingWordsShowMobEvent2.LLIIIJ("0");
                    C1IUN c1iun = C1IUN.LIZJ;
                    trendingWordsShowMobEvent2.LJLLI(c1iun.LLLLZI().getGoldTypeMobParam("search"));
                    trendingWordsShowMobEvent2.LJLJLLL();
                    trendingWordsShowMobEvent2.LLIFFJFJJ(C1165310gJy.LJI(searchSugEntity2, c1165340gK1.d));
                    trendingWordsShowMobEvent2.LJLZ(C1165310gJy.LJFF(searchSugEntity2));
                    trendingWordsShowMobEvent2.LLII(C1165310gJy.LJII(searchSugEntity2));
                    trendingWordsShowMobEvent2.LJJI("search_session_id", c1iun.getSearchSessionId());
                    SugExtraInfo sugExtraInfoLJ4 = searchSugEntity2.LJ();
                    if (sugExtraInfoLJ4 != null && (ecomSearchLynxData = sugExtraInfoLJ4.getEcomSearchLynxData()) != null && (sugType = ecomSearchLynxData.getSugType()) != null) {
                        str6 = sugType;
                    }
                    trendingWordsShowMobEvent2.LJJI("ecom_lynx_type", str6);
                    trendingWordsShowMobEvent2.LJJI("session_id", C1166260gLV.LIZ());
                    SugExtraInfo sugExtraInfoLJ5 = searchSugEntity2.LJ();
                    if (sugExtraInfoLJ5 != null && (ecomInterveneQuerySpreadIds = sugExtraInfoLJ5.getEcomInterveneQuerySpreadIds()) != null && !ecomInterveneQuerySpreadIds.isEmpty()) {
                        trendingWordsShowMobEvent2.LJJI("ecom_intervene_query_spread_ids", ECHybridGsonUtilKt.toJSONString(ecomInterveneQuerySpreadIds));
                    }
                    SugExtraInfo sugExtraInfoLJ6 = searchSugEntity2.LJ();
                    if (sugExtraInfoLJ6 != null && (ecSearchSliceBffData3 = sugExtraInfoLJ6.getEcSearchSliceBffData()) != null && (trendingEventParams = ecSearchSliceBffData3.getTrendingEventParams()) != null) {
                        for (Map.Entry<String, Object> entry : trendingEventParams.entrySet()) {
                            Object value = entry.getValue();
                            if (value instanceof String) {
                                str5 = (String) value;
                            } else {
                                str5 = null;
                            }
                            if (entry.getKey().length() > 0 && str5 != null && str5.length() != 0) {
                                trendingWordsShowMobEvent2.LJJI(entry.getKey(), str5);
                            }
                        }
                    }
                    trendingWordsShowMobEvent2.post();
                }
            }
        });
        if (this.e == null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.a);
            SugExtraInfo sugExtraInfoLJ2 = searchSugEntity.LJ();
            SlcTemplateViewInfo slcTemplateViewInfoCreateView$default = null;
            if (sugExtraInfoLJ2 != null && (ecSearchSliceBffData = sugExtraInfoLJ2.getEcSearchSliceBffData()) != null) {
                String sliceOnlineUrl = ecSearchSliceBffData.getSliceOnlineUrl();
                SlcRenderContext slcRenderContext = this.c;
                if (slcRenderContext != null && (slcTemplateViewInfoCreateView$default = SlcRenderContext.createView$default(slcRenderContext, new SlcCreateViewInfo(sliceOnlineUrl, ecSearchSliceBffData.getSliceName(), ProfileManager.VERSION), null, 2, null)) != null) {
                    slcTemplateViewInfoCreateView$default.setActionHandler(this.h);
                    Map<String, ? extends Object> mapH2 = h2(i2, searchSugEntity, str, str2);
                    StringBuilder sb = StringBuilderCache.get();
                    if (str == null) {
                        str = "null_requestId";
                    }
                    sb.append(str);
                    sb.append('_');
                    sb.append(searchSugEntity.hashCode());
                    slcTemplateViewInfoCreateView$default.bindData(mapH2, StringBuilderCache.release(sb));
                }
                this.f = slcTemplateViewInfoCreateView$default;
                if (slcTemplateViewInfoCreateView$default != null && (view = slcTemplateViewInfoCreateView$default.getView()) != null) {
                    this.a.addView(view);
                    this.e = view;
                    return;
                }
                return;
            }
            return;
        }
        SlcTemplateViewInfo slcTemplateViewInfo = this.f;
        if (slcTemplateViewInfo == null) {
            return;
        }
        Map<String, ? extends Object> mapH22 = h2(i2, searchSugEntity, str, str2);
        StringBuilder sb2 = StringBuilderCache.get();
        if (str == null) {
            str = "null_requestId";
        }
        sb2.append(str);
        sb2.append('_');
        sb2.append(searchSugEntity.hashCode());
        slcTemplateViewInfo.bindData(mapH22, StringBuilderCache.release(sb2));
    }

    public final Map h2(int i2, SearchSugEntity searchSugEntity, String str, String str2) {
        String enterSearchFrom;
        String enterFromSecond;
        Object objEmptyMap;
        EcSearchSliceBffData ecSearchSliceBffData;
        HashMap map = new HashMap();
        if (searchSugEntity == null) {
            return map;
        }
        SearchEnterParam searchEnterParam = this.d;
        if (searchEnterParam == null || (enterSearchFrom = searchEnterParam.getEnterSearchFrom()) == null) {
            enterSearchFrom = "";
        }
        map.put("enter_from", enterSearchFrom);
        SearchEnterParam searchEnterParam2 = this.d;
        if (searchEnterParam2 == null || (enterFromSecond = searchEnterParam2.getEnterFromSecond()) == null) {
            enterFromSecond = "";
        }
        map.put("enter_from_second", enterFromSecond);
        map.put("is_saas", 1);
        map.put("position", Integer.valueOf(i2));
        if (str == null) {
            str = "";
        }
        map.put("request_id", str);
        if (str2 == null) {
            str2 = "";
        }
        map.put("keyword", str2);
        SugExtraInfo sugExtraInfoLJ = searchSugEntity.LJ();
        if (sugExtraInfoLJ == null || (ecSearchSliceBffData = sugExtraInfoLJ.getEcSearchSliceBffData()) == null || (objEmptyMap = ecSearchSliceBffData.getRawData()) == null) {
            objEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        map.put("raw_data", objEmptyMap);
        C1166320gLb.LIZ.getClass();
        C1166340gLd c1166340gLdLIZIZ = C1166320gLb.LIZIZ();
        HashMap map2 = new HashMap();
        Iterator<String> it = c1166340gLdLIZIZ.LIZJ().iterator();
        while (it.hasNext()) {
            String next = it.next();
            Object valueByKey = ConfigCenter.getInstance().getValueByKey(next);
            if (valueByKey == null) {
                valueByKey = "";
            }
            map2.put(next, valueByKey);
        }
        Iterator<String> it2 = c1166340gLdLIZIZ.LJ().iterator();
        while (it2.hasNext()) {
            String next2 = it2.next();
            Object valueByKey2 = ConfigCenter.getInstance().getValueByKey(next2);
            if (valueByKey2 == null) {
                valueByKey2 = "";
            }
            map2.put(next2, valueByKey2);
        }
        map.put("settings", map2);
        return SliceRender.LIZ(map);
    }
}
