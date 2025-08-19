package X;

import Y.AConsumerS135S0100000_48;
import Y.AFunctionS476S0100000_44;
import android.app.Activity;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.room.state.IRoomState;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.Gson;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.live.api.Api;
import com.ss.android.ugc.aweme.live.api.GroupPurchaseApi;
import com.ss.android.ugc.aweme.live.experiment.LiveLocalLifePreloadOrderPageExperiment;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.DisplayControl;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.DrawTicketParamsInfo;
import com.ss.android.ugc.aweme.live.model.GroupPurchaseFlashSale;
import com.ss.android.ugc.aweme.live.model.GroupPurchaseMinusSale;
import com.ss.android.ugc.aweme.live.model.LiveLocalLifeRoomInfo;
import com.ss.android.ugc.aweme.live.msgcenter.MsgCenter;
import com.ss.android.ugc.aweme.live.util.LiveLocalLifeUtil;
import com.ss.android.ugc.aweme.live.viewmodel.LiveLocalLifeViewModel;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS107S1300000_51;
import kotlin.jvm.internal.ALambdaS131S1200000_51;
import kotlin.jvm.internal.ALambdaS74S1300000_51;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;
import org.json.JSONObject;

/* renamed from: X.1Ggh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class C2342921Ggh implements ByteXGenericLifecycleObserver {
    public static final /* synthetic */ int l = 0;
    public final String a;
    public final Activity b;
    public final IRoomState c;
    public final InterfaceC2238801Cd9 d;
    public Disposable e;
    public long f;
    public long g;
    public boolean h;
    public final C2243901ClN i;
    public final ViewTreeObserverOnGlobalLayoutListenerC2244871Cmw j;
    public C2341331Ge8 k;

    public void LIZ(C2341331Ge8 c2341331Ge8, int i) {
        throw null;
    }

    public void LJFF() {
        throw null;
    }

    public C2343341GhN LJI() {
        throw null;
    }

    public LinearLayout LJII() {
        throw null;
    }

    public long LJIIIZ() {
        throw null;
    }

    public long LJIIJJI() {
        throw null;
    }

    public void LJIJJLI() {
    }

    public void LJIL() {
    }

    public void LJJ() {
    }

    public final C2341331Ge8 LJIIJ() {
        C2341331Ge8 c2341331Ge8 = this.k;
        if (c2341331Ge8 == null) {
            C2343341GhN c2343341GhNLJI = LJI();
            if (c2343341GhNLJI != null) {
                return c2343341GhNLJI.LIZIZ;
            }
            return null;
        }
        return c2341331Ge8;
    }

    public final boolean LJIILIIL() {
        long jLJIIJJI = LJIIJJI();
        long jLJIIIZ = LJIIIZ();
        long jLJIIIIZZ = LJIIIIZZ();
        if (jLJIIJJI > jLJIIIIZZ || jLJIIIIZZ > jLJIIIZ) {
            return false;
        }
        return true;
    }

    public void release() {
        ViewTreeObserver viewTreeObserver;
        LinearLayout linearLayoutLJII = LJII();
        if (linearLayoutLJII != null && (viewTreeObserver = linearLayoutLJII.getViewTreeObserver()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this.j);
        }
        MsgCenter msgCenter = MsgCenter.a;
        MsgCenter.LJII(this.i);
    }

    public final long LJIIIIZZ() {
        long j;
        long jCurrentTimeMillis;
        C2341011Gdc c2341011GdcFl1;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.a);
        if (liveLocalLifeViewModelLIZ != null && (c2341011GdcFl1 = liveLocalLifeViewModelLIZ.fl1()) != null) {
            j = c2341011GdcFl1.LIZIZ;
        } else {
            j = 0;
        }
        long j2 = j * 1000;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        C2343341GhN c2343341GhNLJI = LJI();
        if (c2343341GhNLJI != null) {
            jCurrentTimeMillis = c2343341GhNLJI.LJFF;
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        return j2 + (jCurrentTimeMillis2 - jCurrentTimeMillis);
    }

    public void LJIIL() {
        LinearLayout linearLayoutLJII = LJII();
        if (linearLayoutLJII != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayoutLJII, new FrameLayout.LayoutParams((int) C1FZO.LIZIZ(112.0f), (int) C1FZO.LIZIZ(210.0f)));
        }
        LinearLayout linearLayoutLJII2 = LJII();
        if (linearLayoutLJII2 != null) {
            linearLayoutLJII2.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.1Cmx
                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View p0) {
                    ViewTreeObserver viewTreeObserver;
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    LinearLayout linearLayoutLJII3 = this.a.LJII();
                    if (linearLayoutLJII3 != null && (viewTreeObserver = linearLayoutLJII3.getViewTreeObserver()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, this.a.j);
                    }
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View p0) {
                    ViewTreeObserver viewTreeObserver;
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    LinearLayout linearLayoutLJII3 = this.a.LJII();
                    if (linearLayoutLJII3 != null && (viewTreeObserver = linearLayoutLJII3.getViewTreeObserver()) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this.a.j);
                    }
                }
            });
        }
    }

    public final boolean LJIILJJIL() {
        C2343151Gh4 c2343151Gh4LIZ;
        DisplayControl displayControlLJIIL;
        Integer buttonJumpType;
        C2341331Ge8 c2341331Ge8LJIIJ = LJIIJ();
        if (c2341331Ge8LJIIJ != null && (c2343151Gh4LIZ = c2341331Ge8LJIIJ.LIZ()) != null && (displayControlLJIIL = c2343151Gh4LIZ.LJIIL()) != null && (buttonJumpType = displayControlLJIIL.getButtonJumpType()) != null && buttonJumpType.intValue() == 2) {
            return true;
        }
        return false;
    }

    public final boolean LJIILL() {
        C2343151Gh4 c2343151Gh4LIZ;
        GroupPurchaseMinusSale groupPurchaseMinusSaleLJJI;
        String saleId;
        C2341331Ge8 c2341331Ge8LJIIJ = LJIIJ();
        if (c2341331Ge8LJIIJ != null && (c2343151Gh4LIZ = c2341331Ge8LJIIJ.LIZ()) != null && (groupPurchaseMinusSaleLJJI = c2343151Gh4LIZ.LJJI()) != null && (saleId = groupPurchaseMinusSaleLJJI.getSaleId()) != null && saleId.length() > 0) {
            return true;
        }
        return false;
    }

    public final boolean LJIILLIIL() {
        long jLJJIJIIJI;
        C2343151Gh4 c2343151Gh4LIZ;
        GroupPurchaseFlashSale groupPurchaseFlashSaleLJIILL;
        C2343151Gh4 c2343151Gh4LIZ2;
        C2341331Ge8 c2341331Ge8LJIIJ = LJIIJ();
        if (c2341331Ge8LJIIJ != null && (c2343151Gh4LIZ2 = c2341331Ge8LJIIJ.LIZ()) != null) {
            jLJJIJIIJI = c2343151Gh4LIZ2.LJJIJIIJI();
        } else {
            jLJJIJIIJI = 0;
        }
        if (LJIILIIL()) {
            C2341331Ge8 c2341331Ge8LJIIJ2 = LJIIJ();
            if (c2341331Ge8LJIIJ2 == null || (c2343151Gh4LIZ = c2341331Ge8LJIIJ2.LIZ()) == null || (groupPurchaseFlashSaleLJIILL = c2343151Gh4LIZ.LJIILL()) == null || groupPurchaseFlashSaleLJIILL.getLeftQuantity() == 0 || jLJJIJIIJI == 0) {
                return true;
            }
            return false;
        }
        if (jLJJIJIIJI == 0) {
            return true;
        }
        return false;
    }

    public final boolean LJIIZILJ() {
        long jLJJIIZI;
        long jLJJIIZ;
        Long lValueOf;
        C2341011Gdc c2341011GdcFl1;
        C2343151Gh4 c2343151Gh4LIZ;
        C2343151Gh4 c2343151Gh4LIZ2;
        C2341331Ge8 c2341331Ge8LJIIJ = LJIIJ();
        if (c2341331Ge8LJIIJ != null && (c2343151Gh4LIZ2 = c2341331Ge8LJIIJ.LIZ()) != null) {
            jLJJIIZI = c2343151Gh4LIZ2.LJJIIZI();
        } else {
            jLJJIIZI = 0;
        }
        C2341331Ge8 c2341331Ge8LJIIJ2 = LJIIJ();
        if (c2341331Ge8LJIIJ2 != null && (c2343151Gh4LIZ = c2341331Ge8LJIIJ2.LIZ()) != null) {
            jLJJIIZ = c2343151Gh4LIZ.LJJIIZ();
        } else {
            jLJJIIZ = 0;
        }
        LongRange longRange = new LongRange(jLJJIIZI, jLJJIIZ);
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.a);
        if (liveLocalLifeViewModelLIZ != null && (c2341011GdcFl1 = liveLocalLifeViewModelLIZ.fl1()) != null) {
            lValueOf = Long.valueOf(c2341011GdcFl1.LIZIZ);
        } else {
            lValueOf = null;
        }
        if ((lValueOf != null && longRange.contains(lValueOf.longValue())) || jLJJIIZI == 0 || jLJJIIZ == 0) {
            return true;
        }
        return false;
    }

    public final void LJ(String str) {
        LiveLocalLifeRoomInfo liveLocalLifeRoomInfoIl1;
        long jElapsedRealtime;
        String roomId;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.a);
        String anchorId = null;
        if (liveLocalLifeViewModelLIZ != null) {
            liveLocalLifeRoomInfoIl1 = liveLocalLifeViewModelLIZ.il1();
        } else {
            liveLocalLifeRoomInfoIl1 = null;
        }
        if (C2340801GdH.LIZIZ && this.g > 0) {
            jElapsedRealtime = SystemClock.elapsedRealtime() - this.g;
        } else {
            jElapsedRealtime = 0;
        }
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("duration_time", String.valueOf(Math.max(0L, (SystemClock.elapsedRealtime() - this.f) - jElapsedRealtime)));
        if (liveLocalLifeRoomInfoIl1 != null) {
            roomId = liveLocalLifeRoomInfoIl1.getRoomId();
        } else {
            roomId = null;
        }
        pairArr[1] = TuplesKt.to("room_id", roomId);
        if (liveLocalLifeRoomInfoIl1 != null) {
            anchorId = liveLocalLifeRoomInfoIl1.getAnchorId();
        }
        pairArr[2] = TuplesKt.to("anchor_id", anchorId);
        pairArr[3] = TuplesKt.to("dismiss_reason", str);
        C2340401Gcd.LIZ("live_life_card_show_duration", MapsKt__MapsKt.mapOf(pairArr), true);
        this.f = -1L;
        this.g = -1L;
        MsgCenter msgCenter = MsgCenter.a;
        MsgCenter.LJII(this.i);
        LJIJJLI();
    }

    public final void LIZJ(String str, Map<String, String> map) {
        boolean z;
        String strLJIILLIIL;
        C2343151Gh4 c2343151Gh4LIZ;
        Map<String, String> mapEmptyMap = map;
        InterfaceC2238801Cd9 interfaceC2238801Cd9 = this.d;
        if (interfaceC2238801Cd9 != null && interfaceC2238801Cd9.isPreview()) {
            z = true;
        } else {
            z = false;
        }
        C2341311Ge6 c2341311Ge6 = null;
        if (z) {
            InterfaceC2238801Cd9 interfaceC2238801Cd92 = this.d;
            if (interfaceC2238801Cd92 != null) {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("from", "card_button");
                jSONObject2.put("action", "jump_by_card_button");
                JSONObject jSONObject3 = new JSONObject();
                Gson gson = GsonProvider.CC.get().getGson();
                Intrinsics.checkNotNullExpressionValue(gson, "getGson(...)");
                jSONObject3.put("group_purchase_card_info", C2322041Fo7.LIZJ(gson, LJIIJ()));
                Gson gson2 = GsonProvider.CC.get().getGson();
                Intrinsics.checkNotNullExpressionValue(gson2, "getGson(...)");
                C2343341GhN c2343341GhNLJI = LJI();
                if (c2343341GhNLJI != null) {
                    c2341311Ge6 = c2343341GhNLJI.LIZJ;
                }
                jSONObject3.put("group_purchase_extra", C2322041Fo7.LIZJ(gson2, c2341311Ge6));
                jSONObject3.put("event_from", str);
                if (mapEmptyMap == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                jSONObject3.put("life_extra_info_map", new JSONObject(mapEmptyMap));
                jSONObject2.put("group_purchase_card_params", jSONObject3);
                jSONObject.put("preview_params", jSONObject2);
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                interfaceC2238801Cd92.LIZJ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                return;
            }
            return;
        }
        LiveLocalLifeRoomInfo liveLocalLifeRoomInfoLJFF = LiveLocalLifeUtil.LJFF(this.a);
        String str2 = this.a;
        C2341331Ge8 c2341331Ge8LJIIJ = LJIIJ();
        C2343341GhN c2343341GhNLJI2 = LJI();
        if (c2343341GhNLJI2 != null) {
            c2341311Ge6 = c2343341GhNLJI2.LIZJ;
        }
        Activity activity = this.b;
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("life_req_id", liveLocalLifeRoomInfoLJFF.getRequestId());
        pairArr[1] = TuplesKt.to("life_room_id", liveLocalLifeRoomInfoLJFF.getRoomId());
        C2341331Ge8 c2341331Ge8LJIIJ2 = LJIIJ();
        if (c2341331Ge8LJIIJ2 == null || (c2343151Gh4LIZ = c2341331Ge8LJIIJ2.LIZ()) == null || (strLJIILLIIL = c2343151Gh4LIZ.LJIILLIIL()) == null) {
            strLJIILLIIL = "";
        }
        pairArr[2] = TuplesKt.to("life_product_id", strLJIILLIIL);
        C2342971Ggm.LIZ(str2, c2341331Ge8LJIIJ, c2341311Ge6, str, mapEmptyMap, false, C1008860cFd.LIZJ(activity, "c2627.d6587", MapsKt__MapsKt.mutableMapOf(pairArr)));
    }

    public final void LIZLLL(String str, Map<String, String> map) {
        C2343151Gh4 c2343151Gh4LIZ;
        boolean z;
        C2343151Gh4 c2343151Gh4LIZ2;
        String strLJIILLIIL;
        Map<String, String> mapEmptyMap = map;
        C2341331Ge8 c2341331Ge8LJIIJ = LJIIJ();
        if (c2341331Ge8LJIIJ != null && (c2343151Gh4LIZ = c2341331Ge8LJIIJ.LIZ()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("click card with lynxurl = ");
            String strLJIJJLI = c2343151Gh4LIZ.LJIJJLI();
            String str2 = "";
            if (strLJIJJLI == null) {
                strLJIJJLI = "";
            }
            sb.append(strLJIJJLI);
            sb.append(", with weburl = ");
            String strLJJIL = c2343151Gh4LIZ.LJJIL();
            if (strLJJIL == null) {
                strLJJIL = "";
            }
            sb.append(strLJJIL);
            ALog.i("LiveLocalLifeCard", StringBuilderCache.release(sb));
            InterfaceC2238801Cd9 interfaceC2238801Cd9 = this.d;
            if (interfaceC2238801Cd9 != null && interfaceC2238801Cd9.isPreview()) {
                z = true;
            } else {
                z = false;
            }
            C2341311Ge6 c2341311Ge6 = null;
            if (z) {
                InterfaceC2238801Cd9 interfaceC2238801Cd92 = this.d;
                if (interfaceC2238801Cd92 != null) {
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("from", "card_container");
                    jSONObject2.put("action", "jump_by_card_container");
                    JSONObject jSONObject3 = new JSONObject();
                    Gson gson = GsonProvider.CC.get().getGson();
                    Intrinsics.checkNotNullExpressionValue(gson, "getGson(...)");
                    jSONObject3.put("group_purchase_card_info", C2322041Fo7.LIZJ(gson, LJIIJ()));
                    Gson gson2 = GsonProvider.CC.get().getGson();
                    Intrinsics.checkNotNullExpressionValue(gson2, "getGson(...)");
                    C2343341GhN c2343341GhNLJI = LJI();
                    if (c2343341GhNLJI != null) {
                        c2341311Ge6 = c2343341GhNLJI.LIZJ;
                    }
                    jSONObject3.put("group_purchase_extra", C2322041Fo7.LIZJ(gson2, c2341311Ge6));
                    jSONObject3.put("event_from", str);
                    if (mapEmptyMap == null) {
                        mapEmptyMap = MapsKt__MapsKt.emptyMap();
                    }
                    jSONObject3.put("life_extra_info_map", new JSONObject(mapEmptyMap));
                    jSONObject2.put("group_purchase_card_params", jSONObject3);
                    jSONObject.put("preview_params", jSONObject2);
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    interfaceC2238801Cd92.LIZJ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    return;
                }
                return;
            }
            LiveLocalLifeRoomInfo liveLocalLifeRoomInfoLJFF = LiveLocalLifeUtil.LJFF(this.a);
            String str3 = this.a;
            C2341331Ge8 c2341331Ge8LJIIJ2 = LJIIJ();
            C2343341GhN c2343341GhNLJI2 = LJI();
            if (c2343341GhNLJI2 != null) {
                c2341311Ge6 = c2343341GhNLJI2.LIZJ;
            }
            Activity activity = this.b;
            Pair[] pairArr = new Pair[3];
            pairArr[0] = TuplesKt.to("life_req_id", liveLocalLifeRoomInfoLJFF.getRequestId());
            pairArr[1] = TuplesKt.to("life_room_id", liveLocalLifeRoomInfoLJFF.getRoomId());
            C2341331Ge8 c2341331Ge8LJIIJ3 = LJIIJ();
            if (c2341331Ge8LJIIJ3 != null && (c2343151Gh4LIZ2 = c2341331Ge8LJIIJ3.LIZ()) != null && (strLJIILLIIL = c2343151Gh4LIZ2.LJIILLIIL()) != null) {
                str2 = strLJIILLIIL;
            }
            pairArr[2] = TuplesKt.to("life_product_id", str2);
            C2342971Ggm.LIZIZ(str3, c2341331Ge8LJIIJ2, c2341311Ge6, str, mapEmptyMap, false, C1008860cFd.LIZJ(activity, "c2627.d4434", MapsKt__MapsKt.mutableMapOf(pairArr)));
        }
    }

    public final void LJIJ(String eventFrom, Map map, boolean z) {
        String strLJI;
        DrawTicketParamsInfo drawTicketParamsInfoLJIILIIL;
        String drawTicketParams;
        C2343151Gh4 c2343151Gh4LIZ;
        C2343151Gh4 c2343151Gh4LIZ2;
        Intrinsics.checkNotNullParameter(eventFrom, "eventFrom");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C2341331Ge8 c2341331Ge8LJIIJ = LJIIJ();
        if (c2341331Ge8LJIIJ == null || (c2343151Gh4LIZ2 = c2341331Ge8LJIIJ.LIZ()) == null || (strLJI = c2343151Gh4LIZ2.LJI()) == null) {
            strLJI = "";
        }
        linkedHashMap.put("card_id", strLJI);
        C2322381Fof.LIZ("card_click", linkedHashMap);
        C2341331Ge8 c2341331Ge8LJIIJ2 = LJIIJ();
        if (c2341331Ge8LJIIJ2 != null && (c2343151Gh4LIZ = c2341331Ge8LJIIJ2.LIZ()) != null) {
            drawTicketParamsInfoLJIILIIL = c2343151Gh4LIZ.LJIILIIL();
            if (drawTicketParamsInfoLJIILIIL != null) {
                drawTicketParams = drawTicketParamsInfoLJIILIIL.getDrawTicketParams();
            }
            if (!C2340461Gcj.LIZJ(drawTicketParams) && z) {
                LiveLocalLifeUtil.LIZ(this.b, new ALambdaS107S1300000_51(this, (C2342921Ggh) drawTicketParamsInfoLJIILIIL, (DrawTicketParamsInfo) eventFrom, (String) map, (Map<String, String>) 3), null);
                return;
            } else {
                LIZLLL(eventFrom, map);
            }
        }
        drawTicketParamsInfoLJIILIIL = null;
        drawTicketParams = null;
        if (!C2340461Gcj.LIZJ(drawTicketParams)) {
        }
        LIZLLL(eventFrom, map);
    }

    public final void LJIJI(String eventFrom, Map map, boolean z) {
        String strLJI;
        DrawTicketParamsInfo drawTicketParamsInfoLJIILIIL;
        String drawTicketParams;
        C2343151Gh4 c2343151Gh4LIZ;
        C2343151Gh4 c2343151Gh4LIZ2;
        Intrinsics.checkNotNullParameter(eventFrom, "eventFrom");
        if (!(this.b instanceof FragmentActivity)) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C2341331Ge8 c2341331Ge8LJIIJ = LJIIJ();
        if (c2341331Ge8LJIIJ == null || (c2343151Gh4LIZ2 = c2341331Ge8LJIIJ.LIZ()) == null || (strLJI = c2343151Gh4LIZ2.LJI()) == null) {
            strLJI = "";
        }
        linkedHashMap.put("card_id", strLJI);
        C2322381Fof.LIZ("card_button_click", linkedHashMap);
        C2341331Ge8 c2341331Ge8LJIIJ2 = LJIIJ();
        String drawTicketParams2 = null;
        if (c2341331Ge8LJIIJ2 != null && (c2343151Gh4LIZ = c2341331Ge8LJIIJ2.LIZ()) != null) {
            drawTicketParamsInfoLJIILIIL = c2343151Gh4LIZ.LJIILIIL();
            if (drawTicketParamsInfoLJIILIIL != null) {
                drawTicketParams = drawTicketParamsInfoLJIILIIL.getDrawTicketParams();
            }
            if (!C2340461Gcj.LIZJ(drawTicketParams) && z) {
                Api api = GroupPurchaseApi.LIZ;
                String str = this.a;
                if (drawTicketParamsInfoLJIILIIL != null) {
                    drawTicketParams2 = drawTicketParamsInfoLJIILIIL.getDrawTicketParams();
                }
                Intrinsics.checkNotNull(GroupPurchaseApi.LIZ(str, "", null, null, null, null, null, null, null, null, drawTicketParams2, 1020).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS131S1200000_51(this, (C2342921Ggh) eventFrom, (String) map, (Map<String, String>) 6), 45), new AConsumerS135S0100000_48((Function1) new ALambdaS74S1300000_51(this, (C2342921Ggh) eventFrom, (String) map, (Map<String, String>) drawTicketParamsInfoLJIILIIL, (DrawTicketParamsInfo) 5), 45)));
                return;
            }
            LIZJ(eventFrom, map);
        }
        drawTicketParamsInfoLJIILIIL = null;
        drawTicketParams = null;
        if (!C2340461Gcj.LIZJ(drawTicketParams)) {
        }
        LIZJ(eventFrom, map);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.1Cmw] */
    public C2342921Ggh(String uniqueKey, Activity activity, C2343341GhN c2343341GhN, IRoomState iRoomState, InterfaceC2238221CcD closeListener, InterfaceC2238801Cd9 interfaceC2238801Cd9) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(closeListener, "closeListener");
        this.a = uniqueKey;
        this.b = activity;
        this.c = iRoomState;
        this.d = interfaceC2238801Cd9;
        this.f = -1L;
        this.g = -1L;
        this.i = new C2243901ClN("event_clear_screen_mode_change", null, new C0JYB() { // from class: X.18Ed
            @Override // X.C0JYB
            public final void LIZ(String eventName, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                if (map != null && Intrinsics.areEqual(map.get("is_open"), Boolean.TRUE)) {
                    this.LIZ.g = SystemClock.elapsedRealtime();
                    return;
                }
                C2342921Ggh c2342921Ggh = this.LIZ;
                long j = c2342921Ggh.f;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                C2342921Ggh c2342921Ggh2 = this.LIZ;
                c2342921Ggh.f = j + (jElapsedRealtime - c2342921Ggh2.g);
                c2342921Ggh2.g = -1L;
            }
        });
        this.j = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.1Cmw
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                ViewTreeObserver viewTreeObserver;
                C2341331Ge8 c2341331Ge8LJIIJ;
                C2341331Ge8 c2341331Ge8LJIIJ2;
                C2341331Ge8 c2341331Ge8LJIIJ3;
                C2343151Gh4 c2343151Gh4LIZ;
                final String strLJJII;
                C2343151Gh4 c2343151Gh4LIZ2;
                DisplayControl displayControlLJIIL;
                C2343151Gh4 c2343151Gh4LIZ3;
                Integer numLJIJI;
                C2343151Gh4 c2343151Gh4LIZ4;
                Integer numLJIJI2;
                String strLJJIL;
                C2340291GcS c2340291GcS;
                this.a.LJFF();
                C2342921Ggh c2342921Ggh = this.a;
                if (!c2342921Ggh.h) {
                    c2342921Ggh.h = true;
                    C2238841CdD.LIZ(new C20300514Oq("live_life_card_show"));
                    LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C857530Xdk.LIZ(this.a.a);
                    if (liveLocalLifeViewModelLIZ != null && (c2340291GcS = liveLocalLifeViewModelLIZ.r) != null) {
                        c2340291GcS.LIZ(this.a.b);
                    }
                    MsgCenter msgCenter = MsgCenter.a;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("data_name", "CardHasShow");
                    linkedHashMap.put("data", Boolean.TRUE);
                    msgCenter.LJFF(new C2236861Ca1("live_life_set_data", linkedHashMap, null, 4));
                    InterfaceC2238801Cd9 interfaceC2238801Cd92 = this.a.d;
                    if (interfaceC2238801Cd92 == null || !interfaceC2238801Cd92.isPreview()) {
                        C2342921Ggh c2342921Ggh2 = this.a;
                        C2341331Ge8 c2341331Ge8LJIIJ4 = c2342921Ggh2.LJIIJ();
                        if (c2341331Ge8LJIIJ4 != null && (c2343151Gh4LIZ4 = c2341331Ge8LJIIJ4.LIZ()) != null && (numLJIJI2 = c2343151Gh4LIZ4.LJIJI()) != null && numLJIJI2.intValue() == 20 && (strLJJIL = c2343151Gh4LIZ4.LJJIL()) != null) {
                            c2342921Ggh2.e = Observable.just(strLJJIL).subscribeOn(Schedulers.io()).filter(new Predicate(AFLambdaS353S0000000_1.get$arr$(327)) { // from class: X.1Cmv
                                public final /* synthetic */ Function1 a;

                                {
                                    Intrinsics.checkNotNullParameter(function, "function");
                                    this.a = function;
                                }

                                @Override // io.reactivex.functions.Predicate
                                public final /* synthetic */ boolean test(Object obj) {
                                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                                }
                            }).map(new AFunctionS476S0100000_44(new ALambdaS932S0100000_48(c2342921Ggh2, 255), 5)).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(c2342921Ggh2, 256), 45));
                        }
                        C2342921Ggh c2342921Ggh3 = this.a;
                        c2342921Ggh3.getClass();
                        Lazy lazy = LiveLocalLifePreloadOrderPageExperiment.LIZ;
                        if (((Number) lazy.getValue()).intValue() > 0 && (((c2341331Ge8LJIIJ = c2342921Ggh3.LJIIJ()) == null || (c2343151Gh4LIZ3 = c2341331Ge8LJIIJ.LIZ()) == null || (numLJIJI = c2343151Gh4LIZ3.LJIJI()) == null || numLJIJI.intValue() != 20) && ((((c2341331Ge8LJIIJ2 = c2342921Ggh3.LJIIJ()) != null && (c2343151Gh4LIZ2 = c2341331Ge8LJIIJ2.LIZ()) != null && (displayControlLJIIL = c2343151Gh4LIZ2.LJIIL()) != null && (strLJJII = displayControlLJIIL.getButtonJumpUrl()) != null) || ((c2341331Ge8LJIIJ3 = c2342921Ggh3.LJIIJ()) != null && (c2343151Gh4LIZ = c2341331Ge8LJIIJ3.LIZ()) != null && (strLJJII = c2343151Gh4LIZ.LJJII()) != null)) && strLJJII.length() != 0))) {
                            if (((Number) lazy.getValue()).intValue() == 2) {
                                ThreadUtils.LIZJ(2000L, new Runnable() { // from class: X.021r
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C1528680pm3.LIZLLL(strLJJII);
                                    }
                                });
                            } else {
                                C1528680pm3.LIZLLL(strLJJII);
                            }
                        }
                    }
                }
                LinearLayout linearLayoutLJII = this.a.LJII();
                if (linearLayoutLJII != null && (viewTreeObserver = linearLayoutLJII.getViewTreeObserver()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, this);
                }
            }
        };
    }
}
