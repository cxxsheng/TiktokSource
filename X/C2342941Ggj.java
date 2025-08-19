package X;

import android.app.Activity;
import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.alibaba.gaiax.api.GXIEventListener;
import com.alibaba.gaiax.api.IGXTemplateEngine;
import com.alibaba.gaiax.model.GXAnimation;
import com.alibaba.gaiax.model.GXGesture;
import com.alibaba.gaiax.model.GXScroll;
import com.alibaba.gaiax.model.GXTemplateData;
import com.bytedance.android.livesdkapi.room.state.IRoomState;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.locallife.biz.utils.ToastUtils;
import com.bytedance.locallife.live.dsl.LiveLocalLifeDSLEngine;
import com.bytedance.locallife.live.dsl.card.LiveLocalLifeCardDSLEngine;
import com.bytedance.locallife.live.experiment.LiveLocalLifeDslCardPreloadExperiment;
import com.bytedance.locallife.live.model.GroupPurchaseFlashSale;
import com.bytedance.locallife.live.model.LiveLocalLifeRoomInfo;
import com.bytedance.locallife.live.msgcenter.MsgCenter;
import com.bytedance.locallife.live.tracker.LiveGoodShelvesShowAndClickTrackerKt;
import com.bytedance.locallife.live.tracker.LiveLocalLifeCardTracker;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.locallife.live.view.LiveLifeSellAtmosphereView;
import com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.coremedia.iso.boxes.UserBox;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Ggj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2342941Ggj extends C2342951Ggk {

    /* renamed from: m, reason: collision with root package name */
    public final Activity f4904m;
    public final C2343331GhM n;
    public final IRoomState o;
    public final InterfaceC2238211CcC p;
    public final LinearLayout q;
    public final C2320911FmI r;
    public final LiveLifeSellAtmosphereView s;

    /* renamed from: t, reason: collision with root package name */
    public long f4905t;
    public long u;
    public String v;
    public final C2243891ClM w;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.C2342951Ggk
    public final C2343331GhM LJI() {
        return this.n;
    }

    @Override // X.C2342951Ggk
    public final LinearLayout LJII() {
        return this.q;
    }

    @Override // X.C2342951Ggk
    public final long LJIIIZ() {
        return this.u;
    }

    @Override // X.C2342951Ggk
    public final long LJIIJJI() {
        return this.f4905t;
    }

    @Override // X.C2342951Ggk
    public final void LJIJJLI() {
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.a);
        if (liveLocalLifeViewModelLIZ != null && liveLocalLifeViewModelLIZ.l) {
            return;
        }
        LJJIII(false);
        MsgCenter msgCenter = MsgCenter.a;
        MsgCenter.LJII(this.w);
    }

    @Override // X.C2342951Ggk
    public final void LJIL() {
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.a);
        if (liveLocalLifeViewModelLIZ != null && liveLocalLifeViewModelLIZ.l) {
            return;
        }
        MsgCenter msgCenter = MsgCenter.a;
        MsgCenter.LJI(this.w);
        LJJIII(true);
    }

    @Override // X.C2342951Ggk
    public final void release() {
        super.release();
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.a);
        if (liveLocalLifeViewModelLIZ != null && liveLocalLifeViewModelLIZ.l) {
            return;
        }
        LJJIII(false);
        MsgCenter msgCenter = MsgCenter.a;
        MsgCenter.LJII(this.w);
    }

    @Override // X.C2342951Ggk
    public final void LJFF() throws JSONException {
        String str;
        if (this.h) {
            return;
        }
        C2343331GhM c2343331GhM = this.n;
        if (c2343331GhM != null) {
            str = c2343331GhM.LJI;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, "update")) {
            if (LiveLifeSaaSUtil.LJIIIIZZ()) {
                Lazy lazy = ToastUtils.LIZ;
                ToastUtils.LIZ(LiveLifeSaaSUtil.LIZ(), "saas讲解卡展示", 0);
            }
            LJJII();
            return;
        }
        LiveGoodShelvesShowAndClickTrackerKt.sendCardShowErrorLog("206");
    }

    public final String LJJIFFI() {
        LiveLocalLifeCardDSLEngine liveLocalLifeCardDSLEngine;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.a);
        if (liveLocalLifeViewModelLIZ != null && (liveLocalLifeCardDSLEngine = liveLocalLifeViewModelLIZ.f) != null) {
            if (Intrinsics.areEqual(liveLocalLifeCardDSLEngine.LJIIJ, GeckoXAdapter.INVALID_BUCKET_ID)) {
                liveLocalLifeCardDSLEngine.LJIIJ = C1FAI.LIZJ();
            }
            String str = liveLocalLifeCardDSLEngine.LJIIJ;
            if (str != null) {
                return str;
            }
        }
        return C1FAI.LIZJ();
    }

    @Override // X.C2342951Ggk
    public final void LJJ() {
        C2321051FmW c2321051FmWCl1;
        C2321321Fmx.LIZ(this.r);
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.a);
        if (liveLocalLifeViewModelLIZ != null && (c2321051FmWCl1 = liveLocalLifeViewModelLIZ.cl1()) != null) {
            C2320911FmI cardView = this.r;
            Intrinsics.checkNotNullParameter(cardView, "cardView");
            C2321011FmS c2321011FmS = c2321051FmWCl1.LIZ;
            if (c2321011FmS != null && ((Number) LiveLocalLifeDslCardPreloadExperiment.LIZ.getValue()).intValue() > 0 && (cardView instanceof C2320911FmI) && c2321011FmS.LIZIZ == null) {
                InterfaceC1912620zlJ interfaceC1912620zlJLJ = LiveLifeSaaSUtil.LJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("recycle dsl card ");
                sb.append(cardView);
                interfaceC1912620zlJLJ.i("DSLCardCachedViewInfo", StringBuilderCache.release(sb));
                c2321011FmS.LIZIZ = cardView;
            }
        }
    }

    public final void LJJII() throws JSONException {
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ;
        LiveLocalLifeCardTracker liveLocalLifeCardTrackerGl1;
        FragmentActivity fragmentActivity;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2;
        LiveLocalLifeCardTracker liveLocalLifeCardTrackerGl12;
        FragmentActivity fragmentActivity2;
        C2343141Gh3 c2343141Gh3LIZ;
        LiveLocalLifeCardTracker liveLocalLifeCardTrackerGl13;
        FragmentActivity fragmentActivity3;
        C2343141Gh3 c2343141Gh3LIZ2;
        C2341301Ge5 c2341301Ge5;
        LiveLocalLifeCardDSLEngine liveLocalLifeCardDSLEngine;
        C2343141Gh3 c2343141Gh3LIZ3 = null;
        if (!C2342301Gfh.LJIIIZ()) {
            C2340481Gcl c2340481Gcl = C2340481Gcl.LIZ;
            LiveLifeSaaSUtil.LJI().LIZIZ("othershow", null, this.o);
            Map mapLJJI = LJJI(null, "c2627.d0");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("btm_info", mapLJJI);
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ3 = C1511300pK1.LIZ(this.a);
            if (liveLocalLifeViewModelLIZ3 != null && (liveLocalLifeCardDSLEngine = liveLocalLifeViewModelLIZ3.f) != null) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("should_disable_show_tracker", Boolean.FALSE);
                linkedHashMap2.put("track_info", linkedHashMap);
                liveLocalLifeCardDSLEngine.LIZLLL("expoundCardDidAppear", CollectionsKt__CollectionsJVMKt.listOf(linkedHashMap2));
            }
        } else {
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ4 = C1511300pK1.LIZ(this.a);
            if (liveLocalLifeViewModelLIZ4 != null && (liveLocalLifeCardTrackerGl13 = liveLocalLifeViewModelLIZ4.gl1()) != null) {
                IRoomState iRoomState = this.o;
                Activity activity = this.f4904m;
                if (activity instanceof FragmentActivity) {
                    fragmentActivity3 = (FragmentActivity) activity;
                } else {
                    fragmentActivity3 = null;
                }
                C2341321Ge7 c2341321Ge7LJIIJ = LJIIJ();
                if (c2341321Ge7LJIIJ != null) {
                    c2343141Gh3LIZ2 = c2341321Ge7LJIIJ.LIZ();
                } else {
                    c2343141Gh3LIZ2 = null;
                }
                LinearLayout linearLayout = this.q;
                C2343331GhM c2343331GhM = this.n;
                if (c2343331GhM != null) {
                    c2341301Ge5 = c2343331GhM.LIZJ;
                } else {
                    c2341301Ge5 = null;
                }
                liveLocalLifeCardTrackerGl13.LJIIIIZZ(iRoomState, fragmentActivity3, c2343141Gh3LIZ2, null, linearLayout, c2341301Ge5);
            }
            if (LJIILL() && (liveLocalLifeViewModelLIZ2 = C1511300pK1.LIZ(this.a)) != null && (liveLocalLifeCardTrackerGl12 = liveLocalLifeViewModelLIZ2.gl1()) != null) {
                Activity activity2 = this.f4904m;
                if (activity2 instanceof FragmentActivity) {
                    fragmentActivity2 = (FragmentActivity) activity2;
                } else {
                    fragmentActivity2 = null;
                }
                C2341321Ge7 c2341321Ge7LJIIJ2 = LJIIJ();
                if (c2341321Ge7LJIIJ2 != null) {
                    c2343141Gh3LIZ = c2341321Ge7LJIIJ2.LIZ();
                } else {
                    c2343141Gh3LIZ = null;
                }
                liveLocalLifeCardTrackerGl12.LJII(fragmentActivity2, c2343141Gh3LIZ);
            }
            if (LJIILJJIL() && (liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.a)) != null && (liveLocalLifeCardTrackerGl1 = liveLocalLifeViewModelLIZ.gl1()) != null) {
                Activity activity3 = this.f4904m;
                if (activity3 instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) activity3;
                } else {
                    fragmentActivity = null;
                }
                C2341321Ge7 c2341321Ge7LJIIJ3 = LJIIJ();
                if (c2341321Ge7LJIIJ3 != null) {
                    c2343141Gh3LIZ3 = c2341321Ge7LJIIJ3.LIZ();
                }
                liveLocalLifeCardTrackerGl1.LJI(fragmentActivity, c2343141Gh3LIZ3, "life_member_entrance_show");
            }
        }
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ5 = C1511300pK1.LIZ(this.a);
        if (liveLocalLifeViewModelLIZ5 != null && liveLocalLifeViewModelLIZ5.l) {
            HashMap map = new HashMap();
            map.put("module_name", "life_info_card");
            InterfaceC2238831CdC interfaceC2238831CdC = this.d;
            if (interfaceC2238831CdC != null) {
                interfaceC2238831CdC.sendLogger("livesdk_preview_guide_show", map);
            }
        }
    }

    public final void LJJIII(boolean z) {
        String strLJIILLIIL;
        String str;
        C2343141Gh3 c2343141Gh3LIZ;
        if (z) {
            this.v = UUID.randomUUID().toString();
        }
        C2341321Ge7 c2341321Ge7LJIIJ = LJIIJ();
        String str2 = "";
        if (c2341321Ge7LJIIJ == null || (c2343141Gh3LIZ = c2341321Ge7LJIIJ.LIZ()) == null || (strLJIILLIIL = c2343141Gh3LIZ.LJIILLIIL()) == null) {
            strLJIILLIIL = "";
        }
        if (z) {
            str = "show";
        } else {
            str = "hide";
        }
        LiveLocalLifeRoomInfo liveLocalLifeRoomInfoLIZLLL = C2340481Gcl.LIZLLL(this.a);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("product_id", strLJIILLIIL);
        linkedHashMap.put("show_type", str);
        linkedHashMap.put("room_info", C02MG.LJII(liveLocalLifeRoomInfoLIZLLL));
        String str3 = this.v;
        if (str3 != null) {
            str2 = str3;
        }
        linkedHashMap.put(UserBox.TYPE, str2);
        MsgCenter.a.LJFF(new C2236851Ca0("live_life_expound_card_life_cycle", linkedHashMap, null, 4));
    }

    public final void LJJIIJ(String str) throws JSONException {
        C2343141Gh3 c2343141Gh3LIZ;
        String strLJIILLIIL;
        LiveLocalLifeCardTracker liveLocalLifeCardTrackerGl1;
        FragmentActivity fragmentActivity;
        C2343141Gh3 c2343141Gh3LIZ2;
        if (C2342301Gfh.LJIIIZ()) {
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.a);
            if (liveLocalLifeViewModelLIZ != null && (liveLocalLifeCardTrackerGl1 = liveLocalLifeViewModelLIZ.gl1()) != null) {
                Activity activity = this.f4904m;
                C2341301Ge5 c2341301Ge5 = null;
                if (activity instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) activity;
                } else {
                    fragmentActivity = null;
                }
                C2341321Ge7 c2341321Ge7LJIIJ = LJIIJ();
                if (c2341321Ge7LJIIJ != null) {
                    c2343141Gh3LIZ2 = c2341321Ge7LJIIJ.LIZ();
                } else {
                    c2343141Gh3LIZ2 = null;
                }
                IRoomState iRoomState = this.o;
                boolean zLJIILIIL = LJIILIIL();
                boolean zLJIILLIIL = LJIILLIIL();
                LinearLayout linearLayout = this.q;
                C2343331GhM c2343331GhM = this.n;
                if (c2343331GhM != null) {
                    c2341301Ge5 = c2343331GhM.LIZJ;
                }
                liveLocalLifeCardTrackerGl1.LIZLLL(str, fragmentActivity, c2343141Gh3LIZ2, iRoomState, zLJIILIIL, null, zLJIILLIIL, linearLayout, c2341301Ge5);
            }
        } else {
            C2340481Gcl c2340481Gcl = C2340481Gcl.LIZ;
            InterfaceC2341191Gdu interfaceC2341191GduLJI = LiveLifeSaaSUtil.LJI();
            IRoomState iRoomState2 = this.o;
            JSONObject jSONObject = new JSONObject();
            C2341321Ge7 c2341321Ge7LJIIJ2 = LJIIJ();
            if (c2341321Ge7LJIIJ2 != null && (c2343141Gh3LIZ = c2341321Ge7LJIIJ2.LIZ()) != null && (strLJIILLIIL = c2343141Gh3LIZ.LJIILLIIL()) != null) {
                jSONObject.put("groupon_id", strLJIILLIIL);
            }
            interfaceC2341191GduLJI.LIZIZ("live_life_card_click", jSONObject, iRoomState2);
        }
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C1511300pK1.LIZ(this.a);
        if (liveLocalLifeViewModelLIZ2 != null && liveLocalLifeViewModelLIZ2.l) {
            HashMap map = new HashMap();
            map.put("module_name", "life_info_card");
            InterfaceC2238831CdC interfaceC2238831CdC = this.d;
            if (interfaceC2238831CdC != null) {
                interfaceC2238831CdC.sendLogger("livesdk_preview_guide_click", map);
            }
        }
    }

    public final Map LJJI(Boolean bool, String str) {
        C1015800cQp c1015800cQp = new C1015800cQp(str, bool);
        LinearLayout linearLayout = this.q;
        c1015800cQp.LIZLLL = linearLayout;
        c1015800cQp.LIZJ.withView(linearLayout);
        c1015800cQp.LIZJ.setAddBtmChain(true);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!C2342301Gfh.LJ()) {
            C1015820cQr.LIZ(linkedHashMap, c1015800cQp);
        }
        return linkedHashMap;
    }

    @Override // X.C2342951Ggk
    public final void LIZ(C2341321Ge7 c2341321Ge7, int i) throws JSONException {
        MutableLiveData<C1FAP> mutableLiveData;
        C1FAP value;
        Map linkedHashMap;
        LiveLocalLifeCardDSLEngine liveLocalLifeCardDSLEngine;
        LiveLocalLifeCardTracker liveLocalLifeCardTrackerGl1;
        FragmentActivity fragmentActivity;
        LiveLocalLifeCardDSLEngine liveLocalLifeCardDSLEngine2;
        String str;
        C2343141Gh3 c2343141Gh3LIZ;
        long jLongValue;
        String endTime;
        Long lLIZIZ;
        String startTime;
        Long lLIZIZ2;
        MutableLiveData<C1FAP> mutableLiveData2;
        C1FAP value2;
        Map<String, String> map;
        MutableLiveData<C1FAP> mutableLiveData3;
        C1FAP value3;
        Map<String, String> map2;
        this.k = c2341321Ge7;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.a);
        C2343141Gh3 c2343141Gh3LIZ2 = null;
        if (liveLocalLifeViewModelLIZ != null && (mutableLiveData = liveLocalLifeViewModelLIZ.h) != null && (value = mutableLiveData.getValue()) != null) {
            if (value.LIZLLL != null) {
                linkedHashMap = value.LIZLLL;
                if (linkedHashMap == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("expoundCardData");
                    return;
                }
            } else {
                linkedHashMap = new LinkedHashMap();
            }
            if (linkedHashMap.get("expound_card_UI") == null || this.r.getTemplateView() == null) {
                return;
            }
            Object obj = linkedHashMap.get("expound_card_UI");
            Map<String, Object> mapLIZLLL = C02MG.LIZLLL(linkedHashMap, "expound_card_session");
            if (mapLIZLLL != null) {
                for (Map.Entry<String, Object> entry : mapLIZLLL.entrySet()) {
                    String key = entry.getKey();
                    Object value4 = entry.getValue();
                    LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C1511300pK1.LIZ(this.a);
                    if (liveLocalLifeViewModelLIZ2 != null && (mutableLiveData3 = liveLocalLifeViewModelLIZ2.h) != null && (value3 = mutableLiveData3.getValue()) != null && (map2 = value3.LJ) != null) {
                        map2.put(key, value4.toString());
                    }
                }
            }
            Map<String, Object> mapLIZLLL2 = C02MG.LIZLLL(linkedHashMap, "expound_card_track");
            if (mapLIZLLL2 != null) {
                for (Map.Entry<String, Object> entry2 : mapLIZLLL2.entrySet()) {
                    String key2 = entry2.getKey();
                    Object value5 = entry2.getValue();
                    LiveLocalLifeViewModel liveLocalLifeViewModelLIZ3 = C1511300pK1.LIZ(this.a);
                    if (liveLocalLifeViewModelLIZ3 != null && (mutableLiveData2 = liveLocalLifeViewModelLIZ3.h) != null && (value2 = mutableLiveData2.getValue()) != null && (map = value2.LJFF) != null) {
                        map.put(key2, value5.toString());
                    }
                }
            }
            IGXTemplateEngine iGXTemplateEngine = LiveLocalLifeDSLEngine.LIZIZ;
            if (iGXTemplateEngine != null) {
                View templateView = this.r.getTemplateView();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                GXTemplateData gXTemplateData = new GXTemplateData(new JSONObject((Map) obj));
                gXTemplateData.setEventListener(new GXIEventListener() { // from class: X.1GhE
                    @Override // com.alibaba.gaiax.api.GXIEventListener
                    public void onAnimationEvent(GXAnimation gXAnimation) {
                        GXIEventListener.DefaultImpls.onAnimationEvent(this, gXAnimation);
                    }

                    @Override // com.alibaba.gaiax.api.GXIEventListener
                    public void onScrollEvent(GXScroll gXScroll) {
                        GXIEventListener.DefaultImpls.onScrollEvent(this, gXScroll);
                    }

                    @Override // com.alibaba.gaiax.api.GXIEventListener
                    public void onGestureEvent(GXGesture gxGesture) {
                        String str2;
                        LiveLocalLifeCardDSLEngine liveLocalLifeCardDSLEngine3;
                        Intrinsics.checkNotNullParameter(gxGesture, "gxGesture");
                        String nodeId = gxGesture.getNodeId();
                        if (Intrinsics.areEqual(nodeId, "live_life_expound_card")) {
                            str2 = "c2627.d4434";
                        } else if (Intrinsics.areEqual(nodeId, "buy_button_container")) {
                            str2 = "c2627.d6587";
                        } else {
                            str2 = "";
                        }
                        Map mapLJJI = this.LIZ.LJJI(Boolean.TRUE, str2);
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        linkedHashMap2.put("btm_info", mapLJJI);
                        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ4 = C1511300pK1.LIZ(this.LIZ.a);
                        if (liveLocalLifeViewModelLIZ4 != null && (liveLocalLifeCardDSLEngine3 = liveLocalLifeViewModelLIZ4.f) != null) {
                            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                            linkedHashMap3.put("view_id", gxGesture.getNodeId());
                            linkedHashMap3.put("type", gxGesture.getGestureType());
                            linkedHashMap3.put("event_params", gxGesture.getEventParams());
                            linkedHashMap3.put("event_type", Integer.valueOf(!C2342301Gfh.LJIIIZ() ? 1 : 0));
                            linkedHashMap3.put("track_info", linkedHashMap2);
                            liveLocalLifeCardDSLEngine3.LIZLLL("expoundCardModuleClickEvent", CollectionsKt__CollectionsJVMKt.listOf(linkedHashMap3));
                        }
                    }
                });
                IGXTemplateEngine.DefaultImpls.bindData$default(iGXTemplateEngine, templateView, gXTemplateData, null, false, null, 28, null);
            }
            C2341321Ge7 c2341321Ge7LJIIJ = LJIIJ();
            if (c2341321Ge7LJIIJ != null && (c2343141Gh3LIZ = c2341321Ge7LJIIJ.LIZ()) != null) {
                GroupPurchaseFlashSale groupPurchaseFlashSaleLJIILL = c2343141Gh3LIZ.LJIILL();
                long jLongValue2 = 0;
                if (groupPurchaseFlashSaleLJIILL != null && (startTime = groupPurchaseFlashSaleLJIILL.getStartTime()) != null && (lLIZIZ2 = C2238771Cd6.LIZIZ(startTime, "DSLCard#startTime", 3)) != null) {
                    jLongValue = lLIZIZ2.longValue();
                } else {
                    jLongValue = 0;
                }
                long j = 1000;
                this.f4905t = jLongValue * j;
                GroupPurchaseFlashSale groupPurchaseFlashSaleLJIILL2 = c2343141Gh3LIZ.LJIILL();
                if (groupPurchaseFlashSaleLJIILL2 != null && (endTime = groupPurchaseFlashSaleLJIILL2.getEndTime()) != null && (lLIZIZ = C2238771Cd6.LIZIZ(endTime, "DslCard#endTime", 3)) != null) {
                    jLongValue2 = lLIZIZ.longValue();
                }
                this.u = jLongValue2 * j;
            }
            if (i == 2) {
                C2343331GhM c2343331GhM = this.n;
                if (c2343331GhM != null) {
                    str = c2343331GhM.LJI;
                } else {
                    str = null;
                }
                if (!Intrinsics.areEqual(str, "update")) {
                    LJJII();
                } else {
                    LiveGoodShelvesShowAndClickTrackerKt.sendCardShowErrorLog("206");
                }
            }
            if (LJIILIIL()) {
                if (!C2342301Gfh.LJIIIZ()) {
                    LiveLocalLifeViewModel liveLocalLifeViewModelLIZ4 = C1511300pK1.LIZ(this.a);
                    if (liveLocalLifeViewModelLIZ4 != null && (liveLocalLifeCardDSLEngine2 = liveLocalLifeViewModelLIZ4.f) != null) {
                        liveLocalLifeCardDSLEngine2.LIZLLL("expoundCardSeckillShowTracker", null);
                    }
                } else {
                    LiveLocalLifeViewModel liveLocalLifeViewModelLIZ5 = C1511300pK1.LIZ(this.a);
                    if (liveLocalLifeViewModelLIZ5 != null && (liveLocalLifeCardTrackerGl1 = liveLocalLifeViewModelLIZ5.gl1()) != null) {
                        Activity activity = this.f4904m;
                        if (activity instanceof FragmentActivity) {
                            fragmentActivity = (FragmentActivity) activity;
                        } else {
                            fragmentActivity = null;
                        }
                        C2341321Ge7 c2341321Ge7LJIIJ2 = LJIIJ();
                        if (c2341321Ge7LJIIJ2 != null) {
                            c2343141Gh3LIZ2 = c2341321Ge7LJIIJ2.LIZ();
                        }
                        liveLocalLifeCardTrackerGl1.LJFF(fragmentActivity, c2343141Gh3LIZ2, LJIILLIIL());
                    }
                }
            }
            C2341321Ge7 c2341321Ge7LJIIJ3 = LJIIJ();
            if (c2341321Ge7LJIIJ3 != null) {
                c2341321Ge7LJIIJ3.LIZ();
            }
            if (LJIIJ() == null) {
                this.p.LIZ();
                return;
            }
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ6 = C1511300pK1.LIZ(this.a);
            if (liveLocalLifeViewModelLIZ6 == null || (liveLocalLifeCardDSLEngine = liveLocalLifeViewModelLIZ6.f) == null) {
                return;
            }
            InterfaceC1912620zlJ interfaceC1912620zlJLJ = LiveLifeSaaSUtil.LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("registerCardRef ");
            sb.append(liveLocalLifeCardDSLEngine.LIZ);
            interfaceC1912620zlJLJ.i("LiveLocalLifeCardDSLEngine", StringBuilderCache.release(sb));
            if (!C5830028z.LIZ()) {
                return;
            }
            liveLocalLifeCardDSLEngine.LJIIIIZZ = new WeakReference<>(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:17:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C2342941Ggj(java.lang.String r11, android.app.Activity r12, X.C2343331GhM r13, com.bytedance.android.livesdkapi.room.state.IRoomState r14, X.InterfaceC2238211CcC r15, X.InterfaceC2238831CdC r16) {
        /*
            Method dump skipped, instructions count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2342941Ggj.<init>(java.lang.String, android.app.Activity, X.1GhM, com.bytedance.android.livesdkapi.room.state.IRoomState, X.1CcC, X.1CdC):void");
    }
}
