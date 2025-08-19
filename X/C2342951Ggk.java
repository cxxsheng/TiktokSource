package X;

import Y.AConsumerS135S0100000_48;
import Y.AConsumerS29S1300000_51;
import Y.AConsumerS78S1200000_51;
import Y.AFunctionS479S0100000_48;
import android.app.Activity;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.room.state.IRoomState;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.live.api.Api;
import com.bytedance.locallife.live.experiment.LiveLocalLifePreloadOrderPageExperiment;
import com.bytedance.locallife.live.goodsshelves.bean.DisplayControl;
import com.bytedance.locallife.live.goodsshelves.bean.DrawTicketParamsInfo;
import com.bytedance.locallife.live.model.GroupPurchaseFlashSale;
import com.bytedance.locallife.live.model.GroupPurchaseMinusSale;
import com.bytedance.locallife.live.model.LiveLocalLifeRoomInfo;
import com.bytedance.locallife.live.msgcenter.MsgCenter;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.locallife.live.viewmodel.LiveLocalLifeViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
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
import kotlin.jvm.internal.ALambdaS107S1300000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;
import org.json.JSONObject;

/* renamed from: X.1Ggk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class C2342951Ggk implements ByteXGenericLifecycleObserver {
    public static final /* synthetic */ int l = 0;
    public final String a;
    public final Activity b;
    public final IRoomState c;
    public final InterfaceC2238831CdC d;
    public Disposable e;
    public long f;
    public long g;
    public boolean h;
    public final C2243891ClM i;
    public final ViewTreeObserverOnGlobalLayoutListenerC2244821Cmr j;
    public C2341321Ge7 k;

    public void LIZ(C2341321Ge7 c2341321Ge7, int i) {
        throw null;
    }

    public void LJFF() {
        throw null;
    }

    public C2343331GhM LJI() {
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

    public final C2341321Ge7 LJIIJ() {
        C2341321Ge7 c2341321Ge7 = this.k;
        if (c2341321Ge7 == null) {
            C2343331GhM c2343331GhMLJI = LJI();
            if (c2343331GhMLJI != null) {
                return c2343331GhMLJI.LIZIZ;
            }
            return null;
        }
        return c2341321Ge7;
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
        C2341021Gdd c2341021GddFl1;
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.a);
        if (liveLocalLifeViewModelLIZ != null && (c2341021GddFl1 = liveLocalLifeViewModelLIZ.fl1()) != null) {
            j = c2341021GddFl1.LIZIZ;
        } else {
            j = 0;
        }
        long j2 = j * 1000;
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        C2343331GhM c2343331GhMLJI = LJI();
        if (c2343331GhMLJI != null) {
            jCurrentTimeMillis = c2343331GhMLJI.LJFF;
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        return j2 + (jCurrentTimeMillis2 - jCurrentTimeMillis);
    }

    public void LJIIL() {
        LinearLayout linearLayoutLJII = LJII();
        if (linearLayoutLJII != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayoutLJII, new FrameLayout.LayoutParams((int) C2321321Fmx.LIZIZ(112.0f), (int) C2321321Fmx.LIZIZ(210.0f)));
        }
        LinearLayout linearLayoutLJII2 = LJII();
        if (linearLayoutLJII2 != null) {
            linearLayoutLJII2.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.1Cms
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
        C2343141Gh3 c2343141Gh3LIZ;
        DisplayControl displayControlLJIIL;
        Integer buttonJumpType;
        C2341321Ge7 c2341321Ge7LJIIJ = LJIIJ();
        if (c2341321Ge7LJIIJ != null && (c2343141Gh3LIZ = c2341321Ge7LJIIJ.LIZ()) != null && (displayControlLJIIL = c2343141Gh3LIZ.LJIIL()) != null && (buttonJumpType = displayControlLJIIL.getButtonJumpType()) != null && buttonJumpType.intValue() == 2) {
            return true;
        }
        return false;
    }

    public final boolean LJIILL() {
        C2343141Gh3 c2343141Gh3LIZ;
        GroupPurchaseMinusSale groupPurchaseMinusSaleLJJI;
        String saleId;
        C2341321Ge7 c2341321Ge7LJIIJ = LJIIJ();
        if (c2341321Ge7LJIIJ != null && (c2343141Gh3LIZ = c2341321Ge7LJIIJ.LIZ()) != null && (groupPurchaseMinusSaleLJJI = c2343141Gh3LIZ.LJJI()) != null && (saleId = groupPurchaseMinusSaleLJJI.getSaleId()) != null && saleId.length() > 0) {
            return true;
        }
        return false;
    }

    public final boolean LJIILLIIL() {
        long jLJJIJIIJI;
        C2343141Gh3 c2343141Gh3LIZ;
        GroupPurchaseFlashSale groupPurchaseFlashSaleLJIILL;
        C2343141Gh3 c2343141Gh3LIZ2;
        C2341321Ge7 c2341321Ge7LJIIJ = LJIIJ();
        if (c2341321Ge7LJIIJ != null && (c2343141Gh3LIZ2 = c2341321Ge7LJIIJ.LIZ()) != null) {
            jLJJIJIIJI = c2343141Gh3LIZ2.LJJIJIIJI();
        } else {
            jLJJIJIIJI = 0;
        }
        if (LJIILIIL()) {
            C2341321Ge7 c2341321Ge7LJIIJ2 = LJIIJ();
            if (c2341321Ge7LJIIJ2 == null || (c2343141Gh3LIZ = c2341321Ge7LJIIJ2.LIZ()) == null || (groupPurchaseFlashSaleLJIILL = c2343141Gh3LIZ.LJIILL()) == null || groupPurchaseFlashSaleLJIILL.getLeftQuantity() == 0 || jLJJIJIIJI == 0) {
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
        C2341021Gdd c2341021GddFl1;
        C2343141Gh3 c2343141Gh3LIZ;
        C2343141Gh3 c2343141Gh3LIZ2;
        C2341321Ge7 c2341321Ge7LJIIJ = LJIIJ();
        if (c2341321Ge7LJIIJ != null && (c2343141Gh3LIZ2 = c2341321Ge7LJIIJ.LIZ()) != null) {
            jLJJIIZI = c2343141Gh3LIZ2.LJJIIZI();
        } else {
            jLJJIIZI = 0;
        }
        C2341321Ge7 c2341321Ge7LJIIJ2 = LJIIJ();
        if (c2341321Ge7LJIIJ2 != null && (c2343141Gh3LIZ = c2341321Ge7LJIIJ2.LIZ()) != null) {
            jLJJIIZ = c2343141Gh3LIZ.LJJIIZ();
        } else {
            jLJJIIZ = 0;
        }
        LongRange longRange = new LongRange(jLJJIIZI, jLJJIIZ);
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.a);
        if (liveLocalLifeViewModelLIZ != null && (c2341021GddFl1 = liveLocalLifeViewModelLIZ.fl1()) != null) {
            lValueOf = Long.valueOf(c2341021GddFl1.LIZIZ);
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
        LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.a);
        String anchorId = null;
        if (liveLocalLifeViewModelLIZ != null) {
            liveLocalLifeRoomInfoIl1 = liveLocalLifeViewModelLIZ.il1();
        } else {
            liveLocalLifeRoomInfoIl1 = null;
        }
        if (C2340791GdG.LIZIZ && this.g > 0) {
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
        C2340411Gce.LIZ("live_life_card_show_duration", MapsKt__MapsKt.mapOf(pairArr), true);
        this.f = -1L;
        this.g = -1L;
        MsgCenter msgCenter = MsgCenter.a;
        MsgCenter.LJII(this.i);
        LJIJJLI();
    }

    public final void LIZJ(String str, Map<String, String> map) {
        boolean z;
        String strLJIILLIIL;
        C2343141Gh3 c2343141Gh3LIZ;
        Map<String, String> mapEmptyMap = map;
        InterfaceC2238831CdC interfaceC2238831CdC = this.d;
        if (interfaceC2238831CdC != null && interfaceC2238831CdC.isPreview()) {
            z = true;
        } else {
            z = false;
        }
        C2341301Ge5 c2341301Ge5 = null;
        if (z) {
            InterfaceC2238831CdC interfaceC2238831CdC2 = this.d;
            if (interfaceC2238831CdC2 != null) {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("from", "card_button");
                jSONObject2.put("action", "jump_by_card_button");
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("group_purchase_card_info", C2322031Fo6.LIZJ(LiveLifeSaaSUtil.LIZJ(), LJIIJ()));
                Gson gsonLIZJ = LiveLifeSaaSUtil.LIZJ();
                C2343331GhM c2343331GhMLJI = LJI();
                if (c2343331GhMLJI != null) {
                    c2341301Ge5 = c2343331GhMLJI.LIZJ;
                }
                jSONObject3.put("group_purchase_extra", C2322031Fo6.LIZJ(gsonLIZJ, c2341301Ge5));
                jSONObject3.put("event_from", str);
                if (mapEmptyMap == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                jSONObject3.put("life_extra_info_map", new JSONObject(mapEmptyMap));
                jSONObject2.put("group_purchase_card_params", jSONObject3);
                jSONObject.put("preview_params", jSONObject2);
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject().apply {\n   …             }.toString()");
                interfaceC2238831CdC2.LIZJ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                return;
            }
            return;
        }
        LiveLocalLifeRoomInfo liveLocalLifeRoomInfoLIZLLL = C2340481Gcl.LIZLLL(this.a);
        String str2 = this.a;
        C2341321Ge7 c2341321Ge7LJIIJ = LJIIJ();
        C2343331GhM c2343331GhMLJI2 = LJI();
        if (c2343331GhMLJI2 != null) {
            c2341301Ge5 = c2343331GhMLJI2.LIZJ;
        }
        Activity activity = this.b;
        Pair[] pairArr = new Pair[3];
        pairArr[0] = TuplesKt.to("life_req_id", liveLocalLifeRoomInfoLIZLLL.getRequestId());
        pairArr[1] = TuplesKt.to("life_room_id", liveLocalLifeRoomInfoLIZLLL.getRoomId());
        C2341321Ge7 c2341321Ge7LJIIJ2 = LJIIJ();
        if (c2341321Ge7LJIIJ2 == null || (c2343141Gh3LIZ = c2341321Ge7LJIIJ2.LIZ()) == null || (strLJIILLIIL = c2343141Gh3LIZ.LJIILLIIL()) == null) {
            strLJIILLIIL = "";
        }
        pairArr[2] = TuplesKt.to("life_product_id", strLJIILLIIL);
        C2342961Ggl.LIZ(str2, c2341321Ge7LJIIJ, c2341301Ge5, str, mapEmptyMap, false, C1015650cQa.LIZIZ(activity, "c2627.d6587", MapsKt__MapsKt.mutableMapOf(pairArr)));
    }

    public final void LIZLLL(String str, Map<String, String> map) {
        C2343141Gh3 c2343141Gh3LIZ;
        boolean z;
        C2343141Gh3 c2343141Gh3LIZ2;
        String strLJIILLIIL;
        Map<String, String> mapEmptyMap = map;
        C2341321Ge7 c2341321Ge7LJIIJ = LJIIJ();
        if (c2341321Ge7LJIIJ != null && (c2343141Gh3LIZ = c2341321Ge7LJIIJ.LIZ()) != null) {
            InterfaceC1912620zlJ interfaceC1912620zlJLJ = LiveLifeSaaSUtil.LJ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("click card with lynxurl = ");
            String strLJIJJLI = c2343141Gh3LIZ.LJIJJLI();
            String str2 = "";
            if (strLJIJJLI == null) {
                strLJIJJLI = "";
            }
            sb.append(strLJIJJLI);
            sb.append(", with weburl = ");
            String strLJJIL = c2343141Gh3LIZ.LJJIL();
            if (strLJJIL == null) {
                strLJJIL = "";
            }
            sb.append(strLJJIL);
            interfaceC1912620zlJLJ.i("LiveLocalLifeCard", StringBuilderCache.release(sb));
            InterfaceC2238831CdC interfaceC2238831CdC = this.d;
            if (interfaceC2238831CdC != null && interfaceC2238831CdC.isPreview()) {
                z = true;
            } else {
                z = false;
            }
            C2341301Ge5 c2341301Ge5 = null;
            if (z) {
                InterfaceC2238831CdC interfaceC2238831CdC2 = this.d;
                if (interfaceC2238831CdC2 != null) {
                    JSONObject jSONObject = new JSONObject();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("from", "card_container");
                    jSONObject2.put("action", "jump_by_card_container");
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("group_purchase_card_info", C2322031Fo6.LIZJ(LiveLifeSaaSUtil.LIZJ(), LJIIJ()));
                    Gson gsonLIZJ = LiveLifeSaaSUtil.LIZJ();
                    C2343331GhM c2343331GhMLJI = LJI();
                    if (c2343331GhMLJI != null) {
                        c2341301Ge5 = c2343331GhMLJI.LIZJ;
                    }
                    jSONObject3.put("group_purchase_extra", C2322031Fo6.LIZJ(gsonLIZJ, c2341301Ge5));
                    jSONObject3.put("event_from", str);
                    if (mapEmptyMap == null) {
                        mapEmptyMap = MapsKt__MapsKt.emptyMap();
                    }
                    jSONObject3.put("life_extra_info_map", new JSONObject(mapEmptyMap));
                    jSONObject2.put("group_purchase_card_params", jSONObject3);
                    jSONObject.put("preview_params", jSONObject2);
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject().apply {\n   …\n            }.toString()");
                    interfaceC2238831CdC2.LIZJ(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    return;
                }
                return;
            }
            LiveLocalLifeRoomInfo liveLocalLifeRoomInfoLIZLLL = C2340481Gcl.LIZLLL(this.a);
            String str3 = this.a;
            C2341321Ge7 c2341321Ge7LJIIJ2 = LJIIJ();
            C2343331GhM c2343331GhMLJI2 = LJI();
            if (c2343331GhMLJI2 != null) {
                c2341301Ge5 = c2343331GhMLJI2.LIZJ;
            }
            Activity activity = this.b;
            Pair[] pairArr = new Pair[3];
            pairArr[0] = TuplesKt.to("life_req_id", liveLocalLifeRoomInfoLIZLLL.getRequestId());
            pairArr[1] = TuplesKt.to("life_room_id", liveLocalLifeRoomInfoLIZLLL.getRoomId());
            C2341321Ge7 c2341321Ge7LJIIJ3 = LJIIJ();
            if (c2341321Ge7LJIIJ3 != null && (c2343141Gh3LIZ2 = c2341321Ge7LJIIJ3.LIZ()) != null && (strLJIILLIIL = c2343141Gh3LIZ2.LJIILLIIL()) != null) {
                str2 = strLJIILLIIL;
            }
            pairArr[2] = TuplesKt.to("life_product_id", str2);
            C2342961Ggl.LIZIZ(str3, c2341321Ge7LJIIJ2, c2341301Ge5, str, mapEmptyMap, false, C1015650cQa.LIZIZ(activity, "c2627.d4434", MapsKt__MapsKt.mutableMapOf(pairArr)));
        }
    }

    public final void LJIJ(String eventFrom, Map map, boolean z) {
        String strLJI;
        DrawTicketParamsInfo drawTicketParamsInfoLJIILIIL;
        String drawTicketParams;
        C2343141Gh3 c2343141Gh3LIZ;
        C2343141Gh3 c2343141Gh3LIZ2;
        Intrinsics.checkNotNullParameter(eventFrom, "eventFrom");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C2341321Ge7 c2341321Ge7LJIIJ = LJIIJ();
        if (c2341321Ge7LJIIJ == null || (c2343141Gh3LIZ2 = c2341321Ge7LJIIJ.LIZ()) == null || (strLJI = c2343141Gh3LIZ2.LJI()) == null) {
            strLJI = "";
        }
        linkedHashMap.put("card_id", strLJI);
        C2322351Foc.LIZ("card_click", linkedHashMap);
        C2341321Ge7 c2341321Ge7LJIIJ2 = LJIIJ();
        if (c2341321Ge7LJIIJ2 != null && (c2343141Gh3LIZ = c2341321Ge7LJIIJ2.LIZ()) != null) {
            drawTicketParamsInfoLJIILIIL = c2343141Gh3LIZ.LJIILIIL();
            if (drawTicketParamsInfoLJIILIIL != null) {
                drawTicketParams = drawTicketParamsInfoLJIILIIL.getDrawTicketParams();
            }
            if (!C2340471Gck.LIZJ(drawTicketParams) && z) {
                C2340481Gcl.LIZ(this.b, new ALambdaS107S1300000_51(this, (C2342951Ggk) drawTicketParamsInfoLJIILIIL, (DrawTicketParamsInfo) eventFrom, (String) map, (Map<String, String>) 2), null);
                return;
            } else {
                LIZLLL(eventFrom, map);
            }
        }
        drawTicketParamsInfoLJIILIIL = null;
        drawTicketParams = null;
        if (!C2340471Gck.LIZJ(drawTicketParams)) {
        }
        LIZLLL(eventFrom, map);
    }

    public final void LJIJI(String eventFrom, Map map, boolean z) {
        String strLJI;
        DrawTicketParamsInfo drawTicketParamsInfoLJIILIIL;
        String drawTicketParams;
        C2343141Gh3 c2343141Gh3LIZ;
        C2343141Gh3 c2343141Gh3LIZ2;
        Intrinsics.checkNotNullParameter(eventFrom, "eventFrom");
        if (!(this.b instanceof FragmentActivity)) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C2341321Ge7 c2341321Ge7LJIIJ = LJIIJ();
        if (c2341321Ge7LJIIJ == null || (c2343141Gh3LIZ2 = c2341321Ge7LJIIJ.LIZ()) == null || (strLJI = c2343141Gh3LIZ2.LJI()) == null) {
            strLJI = "";
        }
        linkedHashMap.put("card_id", strLJI);
        C2322351Foc.LIZ("card_button_click", linkedHashMap);
        C2341321Ge7 c2341321Ge7LJIIJ2 = LJIIJ();
        String drawTicketParams2 = null;
        if (c2341321Ge7LJIIJ2 != null && (c2343141Gh3LIZ = c2341321Ge7LJIIJ2.LIZ()) != null) {
            drawTicketParamsInfoLJIILIIL = c2343141Gh3LIZ.LJIILIIL();
            if (drawTicketParamsInfoLJIILIIL != null) {
                drawTicketParams = drawTicketParamsInfoLJIILIIL.getDrawTicketParams();
            }
            if (!C2340471Gck.LIZJ(drawTicketParams) && z) {
                Api api = C2340201GcJ.LIZ;
                String str = this.a;
                if (drawTicketParamsInfoLJIILIIL != null) {
                    drawTicketParams2 = drawTicketParamsInfoLJIILIIL.getDrawTicketParams();
                }
                C2340201GcJ.LIZ(str, "", null, null, null, null, null, null, null, null, drawTicketParams2, 1020).subscribe(new AConsumerS78S1200000_51(this, eventFrom, map, 1), new AConsumerS29S1300000_51(this, drawTicketParamsInfoLJIILIIL, eventFrom, map, 1));
                return;
            }
            LIZJ(eventFrom, map);
        }
        drawTicketParamsInfoLJIILIIL = null;
        drawTicketParams = null;
        if (!C2340471Gck.LIZJ(drawTicketParams)) {
        }
        LIZJ(eventFrom, map);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.1Cmr] */
    public C2342951Ggk(String uniqueKey, Activity activity, C2343331GhM c2343331GhM, IRoomState iRoomState, InterfaceC2238211CcC closeListener, InterfaceC2238831CdC interfaceC2238831CdC) {
        Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(closeListener, "closeListener");
        this.a = uniqueKey;
        this.b = activity;
        this.c = iRoomState;
        this.d = interfaceC2238831CdC;
        this.f = -1L;
        this.g = -1L;
        this.i = new C2243891ClM("event_clear_screen_mode_change", null, new C0JY8() { // from class: X.18Ec
            @Override // X.C0JY8
            public final void LIZ(String eventName, Map<String, ? extends Object> map, Map<String, ? extends Object> map2) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                if (map != null && Intrinsics.areEqual(map.get("is_open"), Boolean.TRUE)) {
                    this.LIZ.g = SystemClock.elapsedRealtime();
                    return;
                }
                C2342951Ggk c2342951Ggk = this.LIZ;
                long j = c2342951Ggk.f;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                C2342951Ggk c2342951Ggk2 = this.LIZ;
                c2342951Ggk.f = j + (jElapsedRealtime - c2342951Ggk2.g);
                c2342951Ggk2.g = -1L;
            }
        });
        this.j = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.1Cmr
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                ViewTreeObserver viewTreeObserver;
                C2341321Ge7 c2341321Ge7LJIIJ;
                C2341321Ge7 c2341321Ge7LJIIJ2;
                C2341321Ge7 c2341321Ge7LJIIJ3;
                C2343141Gh3 c2343141Gh3LIZ;
                final String strLJJII;
                C2343141Gh3 c2343141Gh3LIZ2;
                DisplayControl displayControlLJIIL;
                C2343141Gh3 c2343141Gh3LIZ3;
                Integer numLJIJI;
                C2343141Gh3 c2343141Gh3LIZ4;
                Integer numLJIJI2;
                String strLJJIL;
                C2340301GcT c2340301GcT;
                this.a.LJFF();
                C2342951Ggk c2342951Ggk = this.a;
                if (!c2342951Ggk.h) {
                    c2342951Ggk.h = true;
                    HostServiceUtilsKt.LJJLIIIJ().LIZ("live_life_card_show");
                    LiveLocalLifeViewModel liveLocalLifeViewModelLIZ = C1511300pK1.LIZ(this.a.a);
                    if (liveLocalLifeViewModelLIZ != null && (c2340301GcT = liveLocalLifeViewModelLIZ.r) != null) {
                        c2340301GcT.LIZ(this.a.b);
                    }
                    MsgCenter msgCenter = MsgCenter.a;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("data_name", "CardHasShow");
                    linkedHashMap.put("data", Boolean.TRUE);
                    msgCenter.LJFF(new C2236851Ca0("live_life_set_data", linkedHashMap, null, 4));
                    InterfaceC2238831CdC interfaceC2238831CdC2 = this.a.d;
                    if (interfaceC2238831CdC2 == null || !interfaceC2238831CdC2.isPreview()) {
                        C2342951Ggk c2342951Ggk2 = this.a;
                        C2341321Ge7 c2341321Ge7LJIIJ4 = c2342951Ggk2.LJIIJ();
                        if (c2341321Ge7LJIIJ4 != null && (c2343141Gh3LIZ4 = c2341321Ge7LJIIJ4.LIZ()) != null && (numLJIJI2 = c2343141Gh3LIZ4.LJIJI()) != null && numLJIJI2.intValue() == 20 && (strLJJIL = c2343141Gh3LIZ4.LJJIL()) != null) {
                            c2342951Ggk2.e = Observable.just(strLJJIL).subscribeOn(Schedulers.io()).filter(new Predicate() { // from class: X.02Y0
                                @Override // io.reactivex.functions.Predicate
                                public final boolean test(Object obj) {
                                    String it = (String) obj;
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    if (it.length() > 0) {
                                        return true;
                                    }
                                    return false;
                                }
                            }).map(new AFunctionS479S0100000_48(c2342951Ggk2, 2)).subscribe(new AConsumerS135S0100000_48(c2342951Ggk2, 10));
                        }
                        C2342951Ggk c2342951Ggk3 = this.a;
                        c2342951Ggk3.getClass();
                        Lazy lazy = LiveLocalLifePreloadOrderPageExperiment.LIZ;
                        if (((Number) lazy.getValue()).intValue() > 0 && (((c2341321Ge7LJIIJ = c2342951Ggk3.LJIIJ()) == null || (c2343141Gh3LIZ3 = c2341321Ge7LJIIJ.LIZ()) == null || (numLJIJI = c2343141Gh3LIZ3.LJIJI()) == null || numLJIJI.intValue() != 20) && ((((c2341321Ge7LJIIJ2 = c2342951Ggk3.LJIIJ()) != null && (c2343141Gh3LIZ2 = c2341321Ge7LJIIJ2.LIZ()) != null && (displayControlLJIIL = c2343141Gh3LIZ2.LJIIL()) != null && (strLJJII = displayControlLJIIL.getButtonJumpUrl()) != null) || ((c2341321Ge7LJIIJ3 = c2342951Ggk3.LJIIJ()) != null && (c2343141Gh3LIZ = c2341321Ge7LJIIJ3.LIZ()) != null && (strLJJII = c2343141Gh3LIZ.LJJII()) != null)) && strLJJII.length() != 0))) {
                            if (((Number) lazy.getValue()).intValue() == 2) {
                                C952350amU.LIZJ(new Runnable() { // from class: X.021q
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C1528670pm2.LIZLLL(strLJJII);
                                    }
                                }, 2000L);
                            } else {
                                C1528670pm2.LIZLLL(strLJJII);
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
