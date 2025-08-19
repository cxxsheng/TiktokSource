package X;

import android.content.Context;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseResultModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.discover.lynx.SearchLynxListenerRefHolder;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchCardUiInfo;
import com.ss.android.ugc.aweme.discover.mob.helpers.AwemeParameterGetter;
import com.ss.android.ugc.aweme.discover.ui.background.MixSearchChangeColorManager;
import com.ss.android.ugc.aweme.discover.ui.search.ItemListChangeViewRefHolder;
import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.UpdateGeneralSearchBackgroundMethod;
import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges.XGetCardLocationMethod;
import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges.XGetCardTopScreenOffsetMethod;
import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges.XInsertSuggestWordsAtSearchCardMethod;
import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges.XOpenMixVideoSelectChaptersMethod;
import com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl_bridges.XScrollSearchCardToTopMethod;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.search.api.business.OnScrollListenerOnce;
import com.ss.android.ugc.aweme.search.dynamic.ability.mix.MixSupportAbility;
import com.ss.android.ugc.aweme.search.dynamic.ability.mix.RecommendWordsAbility;
import com.ss.android.ugc.aweme.search.dynamic.base.model.DynamicCardData;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicDocument;
import com.ss.android.ugc.aweme.search.dynamic.core.ability.SearchAbilityDispatcher;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Deprecated;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KClass;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

@Deprecated(message = "历史功能逻辑，处理jsb消息单独实现功能模块处理")
/* renamed from: X.0YtC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C892590YtC extends AbstractC892640YtH implements InterfaceC892860Ytd, InterfaceC892990Ytq {
    public boolean c;

    @Override // com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final String getName() {
        return "JsHandleAbility";
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onViewRecycled() {
    }

    @Override // X.AbstractC892640YtH
    public final void LJIILIIL() {
        super.LJIILIIL();
        EventBusWrapper.unregister(this);
        SearchLynxListenerRefHolder searchLynxListenerRefHolder = SearchLynxListenerRefHolder.LIZ;
        SearchLynxListenerRefHolder.LIZJ(this);
        ItemListChangeViewRefHolder.LIZ.LIZLLL(this);
    }

    public final InterfaceC892650YtI LJIILLIIL() {
        DynamicDocument dynamicDocument;
        if (LJIIJJI() != null) {
            DynamicCardContext dynamicCardContextLJIIJJI = LJIIJJI();
            if (dynamicCardContextLJIIJJI != null && (dynamicDocument = dynamicCardContextLJIIJJI.c) != null) {
                return dynamicDocument.d;
            }
            return null;
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    public final View LJIILL() {
        View view = LJIJ().itemView;
        while (view != null) {
            if (view.getParent() != null && !(view.getParent() instanceof RecyclerView)) {
                Object parent = view.getParent();
                if (!(parent instanceof View)) {
                    break;
                }
                view = (View) parent;
            } else {
                return view;
            }
        }
        View itemView = LJIJ().itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        return itemView;
    }

    public final C893560Yul LJIJ() {
        if (LJIIJ() != null) {
            InterfaceC889820Yoj interfaceC889820YojLJIIJ = LJIIJ();
            Intrinsics.checkNotNull(interfaceC889820YojLJIIJ);
            InterfaceC889970Yoy interfaceC889970YoyLIZJ = interfaceC889820YojLJIIJ.LIZJ();
            Intrinsics.checkNotNull(interfaceC889970YoyLIZJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.dynamic.business.vh.GenericDynamicCard");
            return (C893560Yul) interfaceC889970YoyLIZJ;
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void LJII() {
        DynamicCardData dynamicCardDataLIZ;
        int lightThemeStyle;
        DynamicCardContext dynamicCardContextLJIIJJI;
        C893960YvP c893960YvP = this.b;
        Context context = null;
        if (c893960YvP != null && (dynamicCardDataLIZ = C889660YoT.LIZ(c893960YvP)) != null) {
            InterfaceC889820Yoj interfaceC889820YojLJIIJ = LJIIJ();
            if (interfaceC889820YojLJIIJ != null && (dynamicCardContextLJIIJJI = interfaceC889820YojLJIIJ.LJIIJJI()) != null) {
                context = dynamicCardContextLJIIJJI.a;
            }
            if (C0Z8X.LIZ(context)) {
                SearchCardUiInfo uiInfo = dynamicCardDataLIZ.getUiInfo();
                if (uiInfo != null) {
                    lightThemeStyle = uiInfo.getDarkThemeStyle();
                } else {
                    return;
                }
            } else {
                SearchCardUiInfo uiInfo2 = dynamicCardDataLIZ.getUiInfo();
                if (uiInfo2 == null) {
                    return;
                } else {
                    lightThemeStyle = uiInfo2.getLightThemeStyle();
                }
            }
            if (lightThemeStyle != 0) {
                LJIJI("__updateGlobalProps", new JSONObject());
            }
        }
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void LJ(C893960YvP cardData) {
        Intrinsics.checkNotNullParameter(cardData, "cardData");
        this.b = cardData;
    }

    @Override // X.AbstractC892640YtH
    public final void LJIILJJIL(SearchAbilityDispatcher owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.LJIILJJIL(owner);
        EventBusWrapper.register(this);
    }

    @Subscribe
    public final void onEvent(C892830Yta event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJIJI("playMusicStart", event.LIZ);
    }

    @Subscribe
    public final void onUpdateCollectStatusEvent(C892920Ytj event) {
        Intrinsics.checkNotNullParameter(event, "event");
        new JSONObject();
        throw null;
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.c = false;
    }

    @Override // X.AbstractC892640YtH, com.ss.android.ugc.aweme.search.dynamic.core.ability.ISearchDynamicAbility
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.c = true;
    }

    @Subscribe
    public final void onEvent(C786990UnG event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.c) {
            return;
        }
        LJIJI(event.LIZ, event.LIZIZ);
    }

    @Subscribe
    public final void onEvent(C527020Kev event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJIJI("onSearchWebviewClose", event.LIZ);
    }

    @Subscribe
    public final void onEvent(C894860Ywr event) throws JSONException {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(event, "event");
        if (C892790YtW.LIZ()) {
            Integer num = event.LIZJ;
            if (num != null) {
                DynamicCardContext dynamicCardContextLJIIJJI = LJIIJJI();
                if (dynamicCardContextLJIIJJI != null) {
                    numValueOf = Integer.valueOf(dynamicCardContextLJIIJJI.LIZLLL());
                } else {
                    numValueOf = null;
                }
                if (!Intrinsics.areEqual(num, numValueOf)) {
                    return;
                }
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(event.LIZ, event.LIZIZ);
            LJIJI("search_performance", jSONObject);
        }
    }

    @Subscribe
    public final void onEvent(C892800YtX event) {
        String sessionId;
        C0YD0 c0yd0LIZ;
        InterfaceC893540Yuj interfaceC893540Yuj;
        AnnieXLynxModel annieXLynxModel;
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZ;
        C893960YvP c893960YvP = this.b;
        ItemMobParam itemMobParam = null;
        if (c893960YvP != null && (annieXLynxModel = c893960YvP.LIZ) != null) {
            sessionId = annieXLynxModel.getSessionId();
        } else {
            sessionId = null;
        }
        if (TextUtils.equals(str, sessionId)) {
            ItemListChangeViewRefHolder.LIZ.LIZJ(this);
        }
        final JSONObject jSONObject = event.LIZIZ;
        DynamicCardContext dynamicCardContextLJIIJJI = LJIIJJI();
        if (dynamicCardContextLJIIJJI != null && (interfaceC893540Yuj = dynamicCardContextLJIIJJI.l) != null) {
            c0yd0LIZ = interfaceC893540Yuj.LIZ();
        } else {
            c0yd0LIZ = null;
        }
        if ((c0yd0LIZ instanceof C0YD0) && c0yd0LIZ != null) {
            itemMobParam = c0yd0LIZ.LIZLLL;
        }
        if (jSONObject != null) {
            if (itemMobParam != null) {
                itemMobParam.LJIL = new Function1<Aweme, String>() { // from class: com.ss.android.ugc.aweme.search.dynamic.ability.common.JsbMessageBusAbility$onEnterDetailActivity$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ String invoke(Aweme aweme) {
                        String strOptString = jSONObject.optString("search_result_id");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        return strOptString;
                    }
                };
            }
            if (itemMobParam != null) {
                String strOptString = jSONObject.optString("impr_id");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                itemMobParam.LJIIJ(strOptString);
                String strOptString2 = jSONObject.optString("search_id");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                itemMobParam.LJIIZILJ(strOptString2);
            }
            String strOptString3 = jSONObject.optString("log");
            if (!TextUtils.isEmpty(strOptString3) && itemMobParam != null) {
                Intrinsics.checkNotNull(strOptString3);
                Map<String, String> mapLIZIZ = C888920YnH.LIZIZ(strOptString3);
                Intrinsics.checkNotNullParameter(mapLIZIZ, "<set-?>");
                itemMobParam.LJJIIJZLJL = mapLIZIZ;
            }
            String strOptString4 = jSONObject.optString("dynamic_params");
            if (!TextUtils.isEmpty(strOptString4) && itemMobParam != null) {
                Intrinsics.checkNotNull(strOptString4);
                Map<String, ? extends Function1<? super Aweme, String>> mapLIZ = AwemeParameterGetter.LIZ(C888920YnH.LIZIZ(strOptString4));
                Intrinsics.checkNotNullParameter(mapLIZ, "<set-?>");
                itemMobParam.LJJIIZ = mapLIZ;
            }
        }
        C878160YQh.LIZ.LIZ(itemMobParam);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void openXigua(C863940Xo5 event) {
        SearchDynamicPatch searchDynamicPatchLIZIZ;
        List<Aweme> awemeList;
        Aweme aweme;
        Context context;
        ItemMobParam itemMobParamLJ;
        Intrinsics.checkNotNullParameter(event, "event");
        if (LJIIJJI() != null) {
            C893960YvP c893960YvP = this.b;
            if (c893960YvP != null && (searchDynamicPatchLIZIZ = C889660YoT.LIZIZ(c893960YvP)) != null && (awemeList = searchDynamicPatchLIZIZ.getAwemeList()) != null && (aweme = awemeList.get(0)) != null && TextUtils.equals(event.LIZ.getAid(), aweme.getAid()) && event.LIZIZ == 2) {
                DynamicCardContext dynamicCardContextLJIIJJI = LJIIJJI();
                Integer numLIZJ = null;
                if (dynamicCardContextLJIIJJI != null) {
                    context = dynamicCardContextLJIIJJI.a;
                } else {
                    context = null;
                }
                C893960YvP c893960YvP2 = this.b;
                if (c893960YvP2 != null) {
                    numLIZJ = C889660YoT.LIZJ(c893960YvP2);
                }
                C893960YvP c893960YvP3 = this.b;
                if (c893960YvP3 != null && (itemMobParamLJ = C889660YoT.LJ(c893960YvP3)) != null) {
                    if (context != null) {
                        C861980Xkv.LIZ(context, aweme, itemMobParamLJ, new C861990Xkw(itemMobParamLJ.LJFF, event.LIZJ, numLIZJ));
                        return;
                    } else {
                        "Required value was null.".toString();
                        throw new IllegalStateException("Required value was null.");
                    }
                }
                "Required value was null.".toString();
                throw new IllegalStateException("Required value was null.");
            }
            return;
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    @Subscribe
    public final void onEvent(C892840Ytb event) {
        String sessionId;
        AnnieXLynxModel annieXLynxModel;
        Intrinsics.checkNotNullParameter(event, "event");
        String str = event.LIZ;
        C893960YvP c893960YvP = this.b;
        if (c893960YvP != null && (annieXLynxModel = c893960YvP.LIZ) != null) {
            sessionId = annieXLynxModel.getSessionId();
        } else {
            sessionId = null;
        }
        if (TextUtils.equals(str, sessionId)) {
            SearchLynxListenerRefHolder searchLynxListenerRefHolder = SearchLynxListenerRefHolder.LIZ;
            SearchLynxListenerRefHolder.LIZIZ(this);
        }
    }

    @Subscribe
    public final void onEvent(C892810YtY event) {
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        DynamicCardContext dynamicCardContextLJIIJJI = LJIIJJI();
        if (dynamicCardContextLJIIJJI != null) {
            str = dynamicCardContextLJIIJJI.d;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, event.LIZ)) {
            LJIJI("search_refresh_monitor", event.LIZIZ);
        }
    }

    public final void LJIJI(String str, JSONObject jSONObject) {
        if (LJIIJ() != null) {
            InterfaceC889820Yoj interfaceC889820YojLJIIJ = LJIIJ();
            Intrinsics.checkNotNull(interfaceC889820YojLJIIJ);
            interfaceC889820YojLJIIJ.sendEvent(str, jSONObject);
            return;
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    public final void LJIJJ(Aweme aweme, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("scroll_aweme_id", aweme.getAid());
        jSONObject.put("cid", aweme.getChallengeId());
        if (str != null && str.length() != 0) {
            jSONObject.put("close_from", str);
        }
        LJIJI("updateVideoCloseState", jSONObject);
    }

    @Override // X.InterfaceC892990Ytq
    public final void LIZIZ(Aweme aweme, String enterFrom) throws JSONException {
        C0YD0 c0yd0LIZ;
        InterfaceC893540Yuj interfaceC893540Yuj;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        ItemMobParam itemMobParam = null;
        LJIJJ(aweme, null);
        ItemListChangeViewRefHolder.LIZ.LIZLLL(this);
        DynamicCardContext dynamicCardContextLJIIJJI = LJIIJJI();
        if (dynamicCardContextLJIIJJI != null && (interfaceC893540Yuj = dynamicCardContextLJIIJJI.l) != null) {
            c0yd0LIZ = interfaceC893540Yuj.LIZ();
        } else {
            c0yd0LIZ = null;
        }
        if ((c0yd0LIZ instanceof C0YD0) && c0yd0LIZ != null) {
            itemMobParam = c0yd0LIZ.LIZLLL;
        }
        C878160YQh.LIZ.getClass();
        ConcurrentHashMap<String, WeakReference<ItemMobParam>> concurrentHashMap = C878160YQh.LJJJJ;
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        concurrentHashMap.put(aid, new WeakReference<>(itemMobParam));
        String cityId = aweme.getCityId();
        String tabId = aweme.getTabId();
        String collectionId = aweme.getCollectionId();
        if (cityId != null && tabId != null && collectionId != null) {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("city_id", cityId);
            jSONObject2.put("tab_id", tabId);
            jSONObject2.put("collection_id", collectionId);
            jSONObject.put("city_info", jSONObject2);
            LJIJI("backFromSearchVideoList", jSONObject);
        }
    }

    @Override // X.AbstractC892640YtH, X.InterfaceC894050YvY
    public final JSONObject LIZJ(Class<?> bridge, JSONObject param) throws JSONException {
        int iLIZLLL;
        int iLIZLLL2;
        Pair<Integer, Integer> pairLIZIZ;
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        Intrinsics.checkNotNullParameter(param, "param");
        if (Intrinsics.areEqual(bridge, XGetCardLocationMethod.class)) {
            View viewLJIILL = LJIILL();
            int iLIZLLL3 = C850710XIs.LIZLLL(viewLJIILL.getTop());
            int iLIZLLL4 = C850710XIs.LIZLLL(viewLJIILL.getBottom());
            InterfaceC892650YtI interfaceC892650YtILJIILLIIL = LJIILLIIL();
            if (interfaceC892650YtILJIILLIIL != null && (pairLIZIZ = interfaceC892650YtILJIILLIIL.LIZIZ()) != null) {
                iLIZLLL = C850710XIs.LIZLLL(pairLIZIZ.getFirst().intValue());
                iLIZLLL2 = C850710XIs.LIZLLL(pairLIZIZ.getSecond().intValue());
            } else {
                iLIZLLL = 0;
                iLIZLLL2 = 0;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("card_top_offset", iLIZLLL3 - iLIZLLL);
            jSONObject.put("card_bottom_offset", iLIZLLL4 - iLIZLLL);
            jSONObject.put("container_height", iLIZLLL2 - iLIZLLL);
            return jSONObject;
        }
        super.LIZJ(bridge, param);
        return null;
    }

    @Override // X.AbstractC892640YtH, X.InterfaceC894050YvY
    public final void LJIIIIZZ(Class<?> bridge, JSONObject param) throws JSONException {
        Boolean bool;
        Object next;
        Object next2;
        Integer numLIZJ;
        Integer numLIZJ2;
        Pair<Integer, Integer> pair;
        int iLJJJJZ;
        Object next3;
        C893960YvP c893960YvP;
        Integer numLIZJ3;
        InterfaceC892650YtI interfaceC892650YtI;
        RecyclerView recyclerView;
        InterfaceC889820Yoj interfaceC889820YojLJIIJ;
        C890430Ypi c890430YpiLJII;
        InterfaceC889500YoD interfaceC889500YoD;
        DynamicDocument dynamicDocument;
        Intrinsics.checkNotNullParameter(bridge, "bridge");
        Intrinsics.checkNotNullParameter(param, "param");
        super.LJIIIIZZ(bridge, param);
        Object objLJIIIIZZ = null;
        if (Intrinsics.areEqual(bridge, UpdateGeneralSearchBackgroundMethod.class)) {
            SearchAbilityDispatcher searchAbilityDispatcher = this.a;
            if (searchAbilityDispatcher != null) {
                Iterator<T> it = searchAbilityDispatcher.LJI().iterator();
                while (true) {
                    if (it.hasNext()) {
                        next3 = it.next();
                        if (next3 instanceof MixSupportAbility) {
                            break;
                        }
                    } else {
                        next3 = null;
                        break;
                    }
                }
                if (!(next3 instanceof MixSupportAbility)) {
                    next3 = null;
                }
                MixSupportAbility mixSupportAbility = (MixSupportAbility) next3;
                if (mixSupportAbility != null && (c893960YvP = mixSupportAbility.b) != null && (numLIZJ3 = C889660YoT.LIZJ(c893960YvP)) != null && numLIZJ3.intValue() == 0) {
                    DynamicCardContext dynamicCardContextLJIIJJI = mixSupportAbility.LJIIJJI();
                    if (dynamicCardContextLJIIJJI != null && (dynamicDocument = dynamicCardContextLJIIJJI.c) != null) {
                        interfaceC892650YtI = dynamicDocument.d;
                    } else {
                        interfaceC892650YtI = null;
                    }
                    if ((interfaceC892650YtI instanceof InterfaceC889500YoD) && (interfaceC889500YoD = (InterfaceC889500YoD) interfaceC892650YtI) != null) {
                        objLJIIIIZZ = interfaceC889500YoD.LJIIIIZZ();
                    }
                    if ((objLJIIIIZZ instanceof RecyclerView) && (recyclerView = (RecyclerView) objLJIIIIZZ) != null && (interfaceC889820YojLJIIJ = mixSupportAbility.LJIIJ()) != null && (c890430YpiLJII = interfaceC889820YojLJIIJ.LJII()) != null) {
                        String strOptString = param.optString("bgColor");
                        String strOptString2 = param.optString("centerColor");
                        MixSearchChangeColorManager mixSearchChangeColorManager = (MixSearchChangeColorManager) mixSupportAbility.d.getValue();
                        if (mixSearchChangeColorManager != null) {
                            Intrinsics.checkNotNull(strOptString);
                            mixSearchChangeColorManager.LIZ(new C1219170hiq(strOptString, strOptString2, recyclerView, c890430YpiLJII, true));
                        }
                        c890430YpiLJII.requestLayout();
                        recyclerView.requestLayout();
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (Intrinsics.areEqual(bridge, InterfaceC892910Yti.class)) {
            C878160YQh.LIZ.LIZ(LJIJ().LJJJIL());
            return;
        }
        if (Intrinsics.areEqual(bridge, XScrollSearchCardToTopMethod.class)) {
            Object obj = param.get("offset");
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Float");
            float fFloatValue = ((Float) obj).floatValue();
            Object obj2 = param.get("animation");
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Boolean");
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            int iOptInt = param.optInt("needCompletionCallback", 0);
            Object obj3 = param.get("callback");
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.bytedance.ies.xbridge.model.idl.CompletionBlock<com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl.AbsScrollSearchCardToTopMethodIDL.ScrollSearchCardToTopResultModel>");
            final CompletionBlock completionBlock = (CompletionBlock) obj3;
            if (iOptInt > 0) {
                int iLIZLLL = C850710XIs.LIZLLL(LJIILL().getTop());
                InterfaceC892650YtI interfaceC892650YtILJIILLIIL = LJIILLIIL();
                if (interfaceC892650YtILJIILLIIL == null || (pair = interfaceC892650YtILJIILLIIL.LJJJLIIL()) == null) {
                    pair = new Pair<>(0, 0);
                }
                int iIntValue = pair.getFirst().intValue();
                InterfaceC892650YtI interfaceC892650YtILJIILLIIL2 = LJIILLIIL();
                if (interfaceC892650YtILJIILLIIL2 != null) {
                    iLJJJJZ = interfaceC892650YtILJIILLIIL2.LJJJJZ();
                } else {
                    iLJJJJZ = 0;
                }
                if (iLIZLLL - (iIntValue + C850710XIs.LIZLLL(iLJJJJZ)) == (-fFloatValue)) {
                    CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC893120Yu3.class)), null, 2, null);
                    return;
                } else {
                    InterfaceC892650YtI interfaceC892650YtILJIILLIIL3 = LJIILLIIL();
                    if (interfaceC892650YtILJIILLIIL3 != null) {
                        interfaceC892650YtILJIILLIIL3.LJI(new OnScrollListenerOnce() { // from class: X.0YtK
                            @Override // com.ss.android.ugc.aweme.search.api.business.OnScrollListenerOnce
                            public final boolean shouldRemove(int i) {
                                return i == 0;
                            }

                            @Override // com.ss.android.ugc.aweme.search.api.business.OnScrollListenerOnce
                            public final void onScrollStateChanged(int i) {
                                if (i == 0) {
                                    CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, (XBaseResultModel) XBridgeKTXKt.createXModel(Reflection.getOrCreateKotlinClass(InterfaceC893120Yu3.class)), null, 2, null);
                                }
                            }
                        });
                    }
                }
            }
            if (zBooleanValue) {
                C893960YvP c893960YvP2 = this.b;
                if (c893960YvP2 == null || (numLIZJ2 = C889660YoT.LIZJ(c893960YvP2)) == null) {
                    return;
                }
                int iIntValue2 = numLIZJ2.intValue();
                int i = -MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fFloatValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                InterfaceC892650YtI interfaceC892650YtILJIILLIIL4 = LJIILLIIL();
                if (interfaceC892650YtILJIILLIIL4 == null) {
                    return;
                }
                interfaceC892650YtILJIILLIIL4.LIZ(iIntValue2, i);
                return;
            }
            C893960YvP c893960YvP3 = this.b;
            if (c893960YvP3 == null || (numLIZJ = C889660YoT.LIZJ(c893960YvP3)) == null) {
                return;
            }
            int iIntValue3 = numLIZJ.intValue();
            int i2 = -MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fFloatValue, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            InterfaceC892650YtI interfaceC892650YtILJIILLIIL5 = LJIILLIIL();
            if (interfaceC892650YtILJIILLIIL5 == null) {
                return;
            }
            interfaceC892650YtILJIILLIIL5.scrollToPositionWithOffset(iIntValue3, i2);
            return;
        }
        if (Intrinsics.areEqual(bridge, XInsertSuggestWordsAtSearchCardMethod.class)) {
            Object obj4 = param.get(Scene.SCENE_SERVICE);
            if (!(obj4 instanceof Integer) || 1 != ((Number) obj4).intValue()) {
                return;
            }
            if (LJIIJ() != null) {
                InterfaceC889820Yoj interfaceC889820YojLJIIJ2 = LJIIJ();
                Intrinsics.checkNotNull(interfaceC889820YojLJIIJ2);
                if (!(interfaceC889820YojLJIIJ2.LIZJ() instanceof C893560Yul)) {
                    return;
                }
                Object obj5 = param.get("requestExtra");
                if (obj5 == null) {
                    obj5 = null;
                }
                Object obj6 = param.get("logExtra");
                if (obj6 == null) {
                    obj6 = null;
                }
                SearchAbilityDispatcher searchAbilityDispatcher2 = this.a;
                if (searchAbilityDispatcher2 == null) {
                    return;
                }
                Iterator<T> it2 = searchAbilityDispatcher2.LJI().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next2 = it2.next();
                        if (next2 instanceof RecommendWordsAbility) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                if (next2 instanceof RecommendWordsAbility) {
                    objLJIIIIZZ = next2;
                }
                RecommendWordsAbility recommendWordsAbility = (RecommendWordsAbility) objLJIIIIZZ;
                if (recommendWordsAbility == null) {
                    return;
                }
                RecommendWordsAbility.LJIJ(recommendWordsAbility, (HashMap) obj5, (HashMap) obj6, 0, null, 12);
                return;
            }
            "Required value was null.".toString();
            throw new IllegalStateException("Required value was null.");
        }
        if (Intrinsics.areEqual(bridge, C1216670heo.class)) {
            SearchAbilityDispatcher searchAbilityDispatcher3 = this.a;
            if (searchAbilityDispatcher3 == null) {
                return;
            }
            Iterator<T> it3 = searchAbilityDispatcher3.LJI().iterator();
            while (true) {
                if (it3.hasNext()) {
                    next = it3.next();
                    if (next instanceof RecommendWordsAbility) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next instanceof RecommendWordsAbility) {
                objLJIIIIZZ = next;
            }
            RecommendWordsAbility recommendWordsAbility2 = (RecommendWordsAbility) objLJIIIIZZ;
            if (recommendWordsAbility2 == null) {
                return;
            }
            RecommendWordsAbility.LJIJ(recommendWordsAbility2, null, null, 1, new C0CZW(param), 3);
            return;
        }
        if (Intrinsics.areEqual(bridge, XOpenMixVideoSelectChaptersMethod.class)) {
            Object obj7 = param.get("isShow");
            if (!(obj7 instanceof Boolean) || (bool = (Boolean) obj7) == null || bool.booleanValue()) {
                return;
            }
            LJIJI("mixVideoSelectChaptersClosed", new JSONObject());
            return;
        }
        if (!Intrinsics.areEqual(bridge, XGetCardTopScreenOffsetMethod.class)) {
            return;
        }
        Object obj8 = param.get("callback");
        Intrinsics.checkNotNull(obj8, "null cannot be cast to non-null type com.bytedance.ies.xbridge.model.idl.CompletionBlock<com.ss.android.ugc.aweme.discover.ui.search.jsbridge.xbridge.idl.AbsGetCardTopScreenOffsetMethodIDL.GetCardTopScreenOffsetResultModel>");
        int[] iArr = {0, 0};
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(LJIJ().itemView, iArr);
        int i3 = iArr[1];
        XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((KClass<XBaseModel>) Reflection.getOrCreateKotlinClass(InterfaceC892710YtO.class));
        ((InterfaceC892710YtO) xBaseModelCreateXModel).setOffset(Integer.valueOf(i3));
        CompletionBlock.DefaultImpls.onSuccess$default((CompletionBlock) obj8, (XBaseResultModel) xBaseModelCreateXModel, null, 2, null);
    }

    @Override // X.InterfaceC892860Ytd
    public final void LJIIL(Aweme aweme, String enterFrom, String reactId) throws JSONException {
        String sessionId;
        AnnieXLynxModel annieXLynxModel;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(reactId, "reactId");
        C893960YvP c893960YvP = this.b;
        if (c893960YvP != null && (annieXLynxModel = c893960YvP.LIZ) != null) {
            sessionId = annieXLynxModel.getSessionId();
        } else {
            sessionId = null;
        }
        if (TextUtils.equals(reactId, sessionId)) {
            LJIJJ(aweme, "hotspot");
            SearchLynxListenerRefHolder searchLynxListenerRefHolder = SearchLynxListenerRefHolder.LIZ;
            SearchLynxListenerRefHolder.LIZJ(this);
        }
    }
}
