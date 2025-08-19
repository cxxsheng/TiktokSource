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
import com.bytedance.memoryx.StringBuilderCache;
import com.coremedia.iso.boxes.UserBox;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.live.dsl.LiveLocalLifeDSLEngine;
import com.ss.android.ugc.aweme.live.dsl.LiveLocalLiveDSLSourceProvider;
import com.ss.android.ugc.aweme.live.dsl.card.LiveLocalLifeCardDSLEngine;
import com.ss.android.ugc.aweme.live.experiment.LiveLocalLifeDslCardPreloadExperiment;
import com.ss.android.ugc.aweme.live.model.GroupPurchaseFlashSale;
import com.ss.android.ugc.aweme.live.model.LiveLocalLifeRoomInfo;
import com.ss.android.ugc.aweme.live.msgcenter.MsgCenter;
import com.ss.android.ugc.aweme.live.util.LiveLocalLifeUtil;
import com.ss.android.ugc.aweme.live.view.LiveLifeSellAtmosphereView;
import com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel;
import com.ss.android.ugc.aweme.local_life_template_api.IGXEngineTemplateEngine;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Ggi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2342931Ggi extends C2342921Ggh {

    /* renamed from: m, reason: collision with root package name */
    public final Activity f4902m;
    public final C2343341GhN n;
    public final IRoomState o;
    public final InterfaceC2238221CcD p;
    public final LinearLayout q;
    public final C2320901FmH r;
    public final LiveLifeSellAtmosphereView s;

    /* renamed from: t, reason: collision with root package name */
    public long f4903t;
    public long u;
    public String v;
    public final C2243901ClN w;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.C2342921Ggh
    public final C2343341GhN LJI() {
        return this.n;
    }

    @Override // X.C2342921Ggh
    public final LinearLayout LJII() {
        return this.q;
    }

    @Override // X.C2342921Ggh
    public final long LJIIIZ() {
        return this.u;
    }

    @Override // X.C2342921Ggh
    public final long LJIIJJI() {
        return this.f4903t;
    }

    @Override // X.C2342921Ggh
    public final void LJFF() throws JSONException {
        String str;
        if (this.h) {
            return;
        }
        C2343341GhN c2343341GhN = this.n;
        if (c2343341GhN != null) {
            str = c2343341GhN.LJI;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, "update")) {
            LJJII();
        } else {
            C2343131Gh2.LJIIL("206");
        }
    }

    @Override // X.C2342921Ggh
    public final void LJIJJLI() {
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.a);
        if (liveLocalLifeViewModelLIZ != null && liveLocalLifeViewModelLIZ.l) {
            return;
        }
        LJJIII(false);
        MsgCenter msgCenter = MsgCenter.a;
        MsgCenter.LJII(this.w);
    }

    @Override // X.C2342921Ggh
    public final void LJIL() {
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.a);
        if (liveLocalLifeViewModelLIZ != null && liveLocalLifeViewModelLIZ.l) {
            return;
        }
        MsgCenter msgCenter = MsgCenter.a;
        MsgCenter.LJI(this.w);
        LJJIII(true);
    }

    @Override // X.C2342921Ggh
    public final void release() {
        super.release();
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.a);
        if (liveLocalLifeViewModelLIZ != null && liveLocalLifeViewModelLIZ.l) {
            return;
        }
        LJJIII(false);
        MsgCenter msgCenter = MsgCenter.a;
        MsgCenter.LJII(this.w);
    }

    public final String LJJIFFI() {
        LiveLocalLifeCardDSLEngine liveLocalLifeCardDSLEngine;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.a);
        if (liveLocalLifeViewModelLIZ != null && (liveLocalLifeCardDSLEngine = liveLocalLifeViewModelLIZ.f) != null) {
            if (Intrinsics.areEqual(liveLocalLifeCardDSLEngine.LJIIJ, GeckoXAdapter.INVALID_BUCKET_ID)) {
                liveLocalLifeCardDSLEngine.LJIIJ = LiveLocalLiveDSLSourceProvider.LIZJ();
            }
            String str = liveLocalLifeCardDSLEngine.LJIIJ;
            if (str != null) {
                return str;
            }
        }
        return LiveLocalLiveDSLSourceProvider.LIZJ();
    }

    @Override // X.C2342921Ggh
    public final void LJJ() {
        C2321041FmV c2321041FmVCl1;
        C1FZO.LIZ(this.r);
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.a);
        if (liveLocalLifeViewModelLIZ != null && (c2321041FmVCl1 = liveLocalLifeViewModelLIZ.cl1()) != null) {
            C2320901FmH cardView = this.r;
            Intrinsics.checkNotNullParameter(cardView, "cardView");
            C2321021FmT c2321021FmT = c2321041FmVCl1.LIZ;
            if (c2321021FmT != null && ((Number) LiveLocalLifeDslCardPreloadExperiment.LIZ.getValue()).intValue() > 0 && (cardView instanceof C2320901FmH) && c2321021FmT.LIZIZ == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("recycle dsl card ");
                sb.append(cardView);
                ALog.i("DSLCardCachedViewInfo", StringBuilderCache.release(sb));
                c2321021FmT.LIZIZ = cardView;
            }
        }
    }

    public final void LJJII() throws JSONException {
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ;
        C2343101Ggz c2343101GgzGl1;
        FragmentActivity fragmentActivity;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2;
        C2343101Ggz c2343101GgzGl12;
        FragmentActivity fragmentActivity2;
        C2343151Gh4 c2343151Gh4LIZ;
        C2343101Ggz c2343101GgzGl13;
        FragmentActivity fragmentActivity3;
        C2343151Gh4 c2343151Gh4LIZ2;
        C2341311Ge6 c2341311Ge6;
        LiveLocalLifeCardDSLEngine liveLocalLifeCardDSLEngine;
        C2343151Gh4 c2343151Gh4LIZ3 = null;
        if (!C2342311Gfi.LJIILIIL()) {
            LiveLocalLifeUtil.LJ();
            C19FC.LIZ.LIZIZ("othershow", this.o, null);
            Map mapLJJI = LJJI(null, "c2627.d0");
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("btm_info", mapLJJI);
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ3 = C857530Xdk.LIZ(this.a);
            if (liveLocalLifeViewModelLIZ3 != null && (liveLocalLifeCardDSLEngine = liveLocalLifeViewModelLIZ3.f) != null) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("should_disable_show_tracker", Boolean.FALSE);
                linkedHashMap2.put("track_info", linkedHashMap);
                liveLocalLifeCardDSLEngine.LIZLLL("expoundCardDidAppear", CollectionsKt__CollectionsJVMKt.listOf(linkedHashMap2));
            }
        } else {
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ4 = C857530Xdk.LIZ(this.a);
            if (liveLocalLifeViewModelLIZ4 != null && (c2343101GgzGl13 = liveLocalLifeViewModelLIZ4.gl1()) != null) {
                IRoomState iRoomState = this.o;
                Activity activity = this.f4902m;
                if (activity instanceof FragmentActivity) {
                    fragmentActivity3 = (FragmentActivity) activity;
                } else {
                    fragmentActivity3 = null;
                }
                C2341331Ge8 c2341331Ge8LJIIJ = LJIIJ();
                if (c2341331Ge8LJIIJ != null) {
                    c2343151Gh4LIZ2 = c2341331Ge8LJIIJ.LIZ();
                } else {
                    c2343151Gh4LIZ2 = null;
                }
                LinearLayout linearLayout = this.q;
                C2343341GhN c2343341GhN = this.n;
                if (c2343341GhN != null) {
                    c2341311Ge6 = c2343341GhN.LIZJ;
                } else {
                    c2341311Ge6 = null;
                }
                c2343101GgzGl13.LJIIIIZZ(iRoomState, fragmentActivity3, c2343151Gh4LIZ2, null, linearLayout, c2341311Ge6);
            }
            if (LJIILL() && (liveLocalLifeViewModelLIZ2 = C857530Xdk.LIZ(this.a)) != null && (c2343101GgzGl12 = liveLocalLifeViewModelLIZ2.gl1()) != null) {
                Activity activity2 = this.f4902m;
                if (activity2 instanceof FragmentActivity) {
                    fragmentActivity2 = (FragmentActivity) activity2;
                } else {
                    fragmentActivity2 = null;
                }
                C2341331Ge8 c2341331Ge8LJIIJ2 = LJIIJ();
                if (c2341331Ge8LJIIJ2 != null) {
                    c2343151Gh4LIZ = c2341331Ge8LJIIJ2.LIZ();
                } else {
                    c2343151Gh4LIZ = null;
                }
                c2343101GgzGl12.LJII(fragmentActivity2, c2343151Gh4LIZ);
            }
            if (LJIILJJIL() && (liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.a)) != null && (c2343101GgzGl1 = liveLocalLifeViewModelLIZ.gl1()) != null) {
                Activity activity3 = this.f4902m;
                if (activity3 instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) activity3;
                } else {
                    fragmentActivity = null;
                }
                C2341331Ge8 c2341331Ge8LJIIJ3 = LJIIJ();
                if (c2341331Ge8LJIIJ3 != null) {
                    c2343151Gh4LIZ3 = c2341331Ge8LJIIJ3.LIZ();
                }
                c2343101GgzGl1.LJI(fragmentActivity, c2343151Gh4LIZ3, "life_member_entrance_show");
            }
        }
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ5 = C857530Xdk.LIZ(this.a);
        if (liveLocalLifeViewModelLIZ5 != null && liveLocalLifeViewModelLIZ5.l) {
            HashMap map = new HashMap();
            map.put("module_name", "life_info_card");
            InterfaceC2238801Cd9 interfaceC2238801Cd9 = this.d;
            if (interfaceC2238801Cd9 != null) {
                interfaceC2238801Cd9.sendLogger("livesdk_preview_guide_show", map);
            }
        }
    }

    public final void LJJIII(boolean z) {
        String strLJIILLIIL;
        String str;
        C2343151Gh4 c2343151Gh4LIZ;
        if (z) {
            this.v = UUID.randomUUID().toString();
        }
        C2341331Ge8 c2341331Ge8LJIIJ = LJIIJ();
        String str2 = "";
        if (c2341331Ge8LJIIJ == null || (c2343151Gh4LIZ = c2341331Ge8LJIIJ.LIZ()) == null || (strLJIILLIIL = c2343151Gh4LIZ.LJIILLIIL()) == null) {
            strLJIILLIIL = "";
        }
        if (z) {
            str = "show";
        } else {
            str = "hide";
        }
        LiveLocalLifeRoomInfo liveLocalLifeRoomInfoLJFF = LiveLocalLifeUtil.LJFF(this.a);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("product_id", strLJIILLIIL);
        linkedHashMap.put("show_type", str);
        linkedHashMap.put("room_info", C513001sT.LJII(liveLocalLifeRoomInfoLJFF));
        String str3 = this.v;
        if (str3 != null) {
            str2 = str3;
        }
        linkedHashMap.put(UserBox.TYPE, str2);
        MsgCenter.a.LJFF(new C2236861Ca1("live_life_expound_card_life_cycle", linkedHashMap, null, 4));
    }

    public final void LJJIIJ(String str) throws JSONException {
        C2343151Gh4 c2343151Gh4LIZ;
        String strLJIILLIIL;
        C2343101Ggz c2343101GgzGl1;
        FragmentActivity fragmentActivity;
        C2343151Gh4 c2343151Gh4LIZ2;
        if (C2342311Gfi.LJIILIIL()) {
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.a);
            if (liveLocalLifeViewModelLIZ != null && (c2343101GgzGl1 = liveLocalLifeViewModelLIZ.gl1()) != null) {
                Activity activity = this.f4902m;
                C2341311Ge6 c2341311Ge6 = null;
                if (activity instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) activity;
                } else {
                    fragmentActivity = null;
                }
                C2341331Ge8 c2341331Ge8LJIIJ = LJIIJ();
                if (c2341331Ge8LJIIJ != null) {
                    c2343151Gh4LIZ2 = c2341331Ge8LJIIJ.LIZ();
                } else {
                    c2343151Gh4LIZ2 = null;
                }
                IRoomState iRoomState = this.o;
                boolean zLJIILIIL = LJIILIIL();
                boolean zLJIILLIIL = LJIILLIIL();
                LinearLayout linearLayout = this.q;
                C2343341GhN c2343341GhN = this.n;
                if (c2343341GhN != null) {
                    c2341311Ge6 = c2343341GhN.LIZJ;
                }
                c2343101GgzGl1.LIZLLL(str, fragmentActivity, c2343151Gh4LIZ2, iRoomState, zLJIILIIL, null, zLJIILLIIL, linearLayout, c2341311Ge6);
            }
        } else {
            LiveLocalLifeUtil.LJ();
            C19FC c19fc = C19FC.LIZ;
            IRoomState iRoomState2 = this.o;
            JSONObject jSONObject = new JSONObject();
            C2341331Ge8 c2341331Ge8LJIIJ2 = LJIIJ();
            if (c2341331Ge8LJIIJ2 != null && (c2343151Gh4LIZ = c2341331Ge8LJIIJ2.LIZ()) != null && (strLJIILLIIL = c2343151Gh4LIZ.LJIILLIIL()) != null) {
                jSONObject.put("groupon_id", strLJIILLIIL);
            }
            c19fc.LIZIZ("live_life_card_click", iRoomState2, jSONObject);
        }
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C857530Xdk.LIZ(this.a);
        if (liveLocalLifeViewModelLIZ2 != null && liveLocalLifeViewModelLIZ2.l) {
            HashMap map = new HashMap();
            map.put("module_name", "life_info_card");
            InterfaceC2238801Cd9 interfaceC2238801Cd9 = this.d;
            if (interfaceC2238801Cd9 != null) {
                interfaceC2238801Cd9.sendLogger("livesdk_preview_guide_click", map);
            }
        }
    }

    public final Map LJJI(Boolean bool, String str) {
        C1015900cQz c1015900cQz = new C1015900cQz(str, bool);
        c1015900cQz.LIZIZ(this.q);
        c1015900cQz.LIZJ.setAddBtmChain(true);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!C2342311Gfi.LJI()) {
            C1015870cQw.LIZJ(linkedHashMap, c1015900cQz);
        }
        return linkedHashMap;
    }

    @Override // X.C2342921Ggh
    public final void LIZ(C2341331Ge8 c2341331Ge8, int i) throws JSONException {
        MutableLiveData<C1FAQ> mutableLiveData;
        C1FAQ value;
        Map linkedHashMap;
        LiveLocalLifeCardDSLEngine liveLocalLifeCardDSLEngine;
        C2343101Ggz c2343101GgzGl1;
        FragmentActivity fragmentActivity;
        LiveLocalLifeCardDSLEngine liveLocalLifeCardDSLEngine2;
        String str;
        C2343151Gh4 c2343151Gh4LIZ;
        long jLongValue;
        String endTime;
        Long lLIZIZ;
        String startTime;
        Long lLIZIZ2;
        MutableLiveData<C1FAQ> mutableLiveData2;
        C1FAQ value2;
        Map<String, String> map;
        MutableLiveData<C1FAQ> mutableLiveData3;
        C1FAQ value3;
        Map<String, String> map2;
        this.k = c2341331Ge8;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.a);
        C2343151Gh4 c2343151Gh4LIZ2 = null;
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
            Map<String, Object> mapLIZLLL = C513001sT.LIZLLL(linkedHashMap, "expound_card_session");
            if (mapLIZLLL != null) {
                for (Map.Entry<String, Object> entry : mapLIZLLL.entrySet()) {
                    String key = entry.getKey();
                    Object value4 = entry.getValue();
                    LiveLocalLifeViewModel liveLocalLifeViewModelLIZ2 = C857530Xdk.LIZ(this.a);
                    if (liveLocalLifeViewModelLIZ2 != null && (mutableLiveData3 = liveLocalLifeViewModelLIZ2.h) != null && (value3 = mutableLiveData3.getValue()) != null && (map2 = value3.LJ) != null) {
                        map2.put(key, value4.toString());
                    }
                }
            }
            Map<String, Object> mapLIZLLL2 = C513001sT.LIZLLL(linkedHashMap, "expound_card_track");
            if (mapLIZLLL2 != null) {
                for (Map.Entry<String, Object> entry2 : mapLIZLLL2.entrySet()) {
                    String key2 = entry2.getKey();
                    Object value5 = entry2.getValue();
                    LiveLocalLifeViewModel liveLocalLifeViewModelLIZ3 = C857530Xdk.LIZ(this.a);
                    if (liveLocalLifeViewModelLIZ3 != null && (mutableLiveData2 = liveLocalLifeViewModelLIZ3.h) != null && (value2 = mutableLiveData2.getValue()) != null && (map = value2.LJFF) != null) {
                        map.put(key2, value5.toString());
                    }
                }
            }
            IGXEngineTemplateEngine iGXEngineTemplateEngine = LiveLocalLifeDSLEngine.LIZIZ;
            if (iGXEngineTemplateEngine != null) {
                View templateView = this.r.getTemplateView();
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.Map<*, *>");
                GXTemplateData gXTemplateData = new GXTemplateData(new JSONObject((Map) obj));
                gXTemplateData.setEventListener(new GXIEventListener() { // from class: X.1GhF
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
                        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ4 = C857530Xdk.LIZ(this.LIZ.a);
                        if (liveLocalLifeViewModelLIZ4 != null && (liveLocalLifeCardDSLEngine3 = liveLocalLifeViewModelLIZ4.f) != null) {
                            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                            linkedHashMap3.put("view_id", gxGesture.getNodeId());
                            linkedHashMap3.put("type", gxGesture.getGestureType());
                            linkedHashMap3.put("event_params", gxGesture.getEventParams());
                            linkedHashMap3.put("event_type", Integer.valueOf(!C2342311Gfi.LJIILIIL() ? 1 : 0));
                            linkedHashMap3.put("track_info", linkedHashMap2);
                            liveLocalLifeCardDSLEngine3.LIZLLL("expoundCardModuleClickEvent", CollectionsKt__CollectionsJVMKt.listOf(linkedHashMap3));
                        }
                    }
                });
                IGXTemplateEngine.DefaultImpls.bindData$default(iGXEngineTemplateEngine, templateView, gXTemplateData, null, false, null, 28, null);
            }
            C2341331Ge8 c2341331Ge8LJIIJ = LJIIJ();
            if (c2341331Ge8LJIIJ != null && (c2343151Gh4LIZ = c2341331Ge8LJIIJ.LIZ()) != null) {
                GroupPurchaseFlashSale groupPurchaseFlashSaleLJIILL = c2343151Gh4LIZ.LJIILL();
                long jLongValue2 = 0;
                if (groupPurchaseFlashSaleLJIILL != null && (startTime = groupPurchaseFlashSaleLJIILL.getStartTime()) != null && (lLIZIZ2 = C2238781Cd7.LIZIZ(startTime, "DSLCard#startTime", 3)) != null) {
                    jLongValue = lLIZIZ2.longValue();
                } else {
                    jLongValue = 0;
                }
                long j = 1000;
                this.f4903t = jLongValue * j;
                GroupPurchaseFlashSale groupPurchaseFlashSaleLJIILL2 = c2343151Gh4LIZ.LJIILL();
                if (groupPurchaseFlashSaleLJIILL2 != null && (endTime = groupPurchaseFlashSaleLJIILL2.getEndTime()) != null && (lLIZIZ = C2238781Cd7.LIZIZ(endTime, "DslCard#endTime", 3)) != null) {
                    jLongValue2 = lLIZIZ.longValue();
                }
                this.u = jLongValue2 * j;
            }
            if (i == 2) {
                C2343341GhN c2343341GhN = this.n;
                if (c2343341GhN != null) {
                    str = c2343341GhN.LJI;
                } else {
                    str = null;
                }
                if (!Intrinsics.areEqual(str, "update")) {
                    LJJII();
                } else {
                    C2343131Gh2.LJIIL("206");
                }
            }
            if (LJIILIIL()) {
                if (!C2342311Gfi.LJIILIIL()) {
                    LiveLocalLifeViewModel liveLocalLifeViewModelLIZ4 = C857530Xdk.LIZ(this.a);
                    if (liveLocalLifeViewModelLIZ4 != null && (liveLocalLifeCardDSLEngine2 = liveLocalLifeViewModelLIZ4.f) != null) {
                        liveLocalLifeCardDSLEngine2.LIZLLL("expoundCardSeckillShowTracker", null);
                    }
                } else {
                    LiveLocalLifeViewModel liveLocalLifeViewModelLIZ5 = C857530Xdk.LIZ(this.a);
                    if (liveLocalLifeViewModelLIZ5 != null && (c2343101GgzGl1 = liveLocalLifeViewModelLIZ5.gl1()) != null) {
                        Activity activity = this.f4902m;
                        if (activity instanceof FragmentActivity) {
                            fragmentActivity = (FragmentActivity) activity;
                        } else {
                            fragmentActivity = null;
                        }
                        C2341331Ge8 c2341331Ge8LJIIJ2 = LJIIJ();
                        if (c2341331Ge8LJIIJ2 != null) {
                            c2343151Gh4LIZ2 = c2341331Ge8LJIIJ2.LIZ();
                        }
                        c2343101GgzGl1.LJFF(fragmentActivity, c2343151Gh4LIZ2, LJIILLIIL());
                    }
                }
            }
            C2341331Ge8 c2341331Ge8LJIIJ3 = LJIIJ();
            if (c2341331Ge8LJIIJ3 != null) {
                c2341331Ge8LJIIJ3.LIZ();
            }
            if (LJIIJ() == null) {
                this.p.LIZ();
                return;
            }
            LiveLocalLifeViewModel liveLocalLifeViewModelLIZ6 = C857530Xdk.LIZ(this.a);
            if (liveLocalLifeViewModelLIZ6 == null || (liveLocalLifeCardDSLEngine = liveLocalLifeViewModelLIZ6.f) == null) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("registerCardRef ");
            sb.append(liveLocalLifeCardDSLEngine.LIZ);
            ALog.i("LiveLocalLifeCardDSLEngine", StringBuilderCache.release(sb));
            if (!C01JS.LIZ()) {
                return;
            }
            liveLocalLifeCardDSLEngine.LJIIIIZZ = new WeakReference<>(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:17:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C2342931Ggi(java.lang.String r10, android.app.Activity r11, X.C2343341GhN r12, com.bytedance.android.livesdkapi.room.state.IRoomState r13, X.InterfaceC2238221CcD r14, X.InterfaceC2238801Cd9 r15) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2342931Ggi.<init>(java.lang.String, android.app.Activity, X.1GhN, com.bytedance.android.livesdkapi.room.state.IRoomState, X.1CcD, X.1Cd9):void");
    }
}
