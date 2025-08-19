package X;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.adapter.api.state.ECRoomState;
import com.bytedance.android.ec.common.api.IBottomRightCardManager;
import com.bytedance.android.ec.common.api.IExplainChangeListener;
import com.bytedance.android.ec.common.api.PromotionParams;
import com.bytedance.android.ec.common.api.jump.EcomEntranceForm;
import com.bytedance.android.ec.common.api.jump.model.LiveRoomParams;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.ec.model.response.ECPromotion;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.controller.CoreRequests;
import com.bytedance.android.livesdk.livecommerce.room.controller.related.IRelatedInfoManager$Scene;
import com.bytedance.android.livesdk.livecommerce.room.widgets.bottom_right_kmp.slice.ECLiveSliceHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.kmp.shopping.live.pop_card.card.PopCardViewManager;
import com.bytedance.kmp.shopping.live.room.LiveRoomInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import org.json.JSONObject;

/* renamed from: X.0OUN, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OUN extends C0OXR {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f1918m = 0;
    public ECUIPromotion c;
    public long d;
    public InterfaceC624410OUi e;
    public C0OUY f;
    public C0OUZ g;
    public IBottomRightCardManager h;
    public C0OUP i;
    public InterfaceC624450OUm j;
    public List<IExplainChangeListener> k;
    public InterfaceC624660OVh l;

    public final IBottomRightCardManager LJJIJLIJ() {
        return this.h;
    }

    public final InterfaceC624450OUm LJJIL() {
        return this.j;
    }

    public final C0OUP LJJIZ() {
        return this.i;
    }

    public final List<IExplainChangeListener> LJJJ() {
        return this.k;
    }

    public final InterfaceC624660OVh LJJJI() {
        return this.l;
    }

    public final C0OUZ LJJJIL() {
        return this.g;
    }

    public final C0OUY LJJJJ() {
        return this.f;
    }

    public final InterfaceC624410OUi LJJJJI() {
        return this.e;
    }

    @JvmStatic
    public static final C0OUN LJJIJL() {
        return ControllerCenter.LJFF(null, null);
    }

    @Override // X.C0OXR, X.InterfaceC2346611Gme
    public void onCreate() {
        super.onCreate();
        if (this.l != null) {
            ECLiveSliceHelper.LIZ();
        }
    }

    @Override // X.C0OXR, X.InterfaceC2346611Gme
    public void onDestroy() {
        super.onDestroy();
        this.f = null;
        this.e = null;
        this.g = null;
        this.h = null;
        LJJIJIL();
    }

    @Override // X.C0OXR, X.InterfaceC2346611Gme
    public void onExitRoom() {
        super.onExitRoom();
        InterfaceC624660OVh interfaceC624660OVh = this.l;
        if (interfaceC624660OVh != null) {
            interfaceC624660OVh.onDestroy();
        }
    }

    private final void LJJIJIL() {
        InterfaceC624450OUm interfaceC624450OUm = this.j;
        if (interfaceC624450OUm != null) {
            interfaceC624450OUm.clear();
        }
        this.j = null;
        C0OUP c0oup = this.i;
        if (c0oup != null) {
            c0oup.LJIILJJIL();
        }
        this.i = null;
    }

    public final boolean LJJJJJL() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtRl1;
        C2346411GmK c2346411GmKLJIILLIIL = C2344151Gig.LIZJ(LJJIIJ().LJJII(), LJJIIJZLJL()).LJIILLIIL();
        if (c2346411GmKLJIILLIIL != null && (interfaceC1162204ZtRl1 = c2346411GmKLJIILLIIL.rl1()) != null) {
            return interfaceC1162204ZtRl1.getValue().booleanValue();
        }
        return false;
    }

    @Override // X.C0OXR
    public void LJJIJIIJIL() {
        super.LJJIJIIJIL();
        if (LJIIZILJ() && this.c != null && this.d > 0) {
            String strLJJIIJZLJL = LJJIIJZLJL();
            String strLJJII = LJJII();
            ECUIPromotion eCUIPromotion = this.c;
            Intrinsics.checkNotNull(eCUIPromotion);
            String promotionId = eCUIPromotion.getPromotionId();
            ECUIPromotion eCUIPromotion2 = this.c;
            Intrinsics.checkNotNull(eCUIPromotion2);
            String eventItemType = eCUIPromotion2.getEventItemType();
            long j = this.d;
            TransmitHandler transmitHandler = C0OP7.LIZ;
            new C0OMN(strLJJIIJZLJL, strLJJII, promotionId, eventItemType, SystemClock.elapsedRealtime() - j).LJII();
        }
        this.c = null;
        this.d = 0L;
        LJJIJIL();
    }

    public final void LJJJJZ(IBottomRightCardManager iBottomRightCardManager) {
        this.h = iBottomRightCardManager;
    }

    public final void LJJJJZI(InterfaceC624450OUm interfaceC624450OUm) {
        this.j = interfaceC624450OUm;
    }

    public final void LJJJLIIL(C0OUP c0oup) {
        this.i = c0oup;
    }

    public final void LJJJLZIJ(InterfaceC624660OVh interfaceC624660OVh) {
        this.l = interfaceC624660OVh;
    }

    public final void LJJJZ(C0OUZ c0ouz) {
        this.g = c0ouz;
    }

    public final void LJJL(C0OUY c0ouy) {
        this.f = c0ouy;
    }

    public final void LJJLI(InterfaceC624410OUi interfaceC624410OUi) {
        this.e = interfaceC624410OUi;
    }

    public final void LJJJLL(List<IExplainChangeListener> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.k = list;
    }

    @Override // X.C0OXR, X.InterfaceC2346611Gme
    public void onContextAttached(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onContextAttached(context);
        if (this.l != null) {
            ECLiveSliceHelper.LIZIZ();
        }
    }

    public final void LJJJJLI(PromotionParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Iterator<T> it = this.k.iterator();
        while (it.hasNext()) {
            ((IExplainChangeListener) it.next()).onExplainChange(params);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0OUN(InterfaceC625260OXp roomResources) {
        InterfaceC624660OVh interfaceC624660OVh;
        super(roomResources);
        Intrinsics.checkNotNullParameter(roomResources, "roomResources");
        this.k = new ArrayList();
        if (ECLiveABUtils.INSTANCE.getENABLE_KMP_POP_CARD()) {
            interfaceC624660OVh = new InterfaceC624660OVh() { // from class: X.0OVg
                public final C624700OVl LIZ = new C624700OVl();

                @Override // X.InterfaceC624660OVh
                public final void onDestroy() {
                    C624700OVl c624700OVl = this.LIZ;
                    c624700OVl.getClass();
                    C389030F7a.LIZ("onDestroy", "");
                    c624700OVl.LIZIZ = false;
                    PopCardViewManager popCardViewManager = c624700OVl.LIZ;
                    if (popCardViewManager != null) {
                        CoroutineScopeKt.cancel$default(popCardViewManager.LIZIZ, null, 1, null);
                        Job job = popCardViewManager.LIZLLL;
                        if (job != null) {
                            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
                        }
                        popCardViewManager.LIZLLL = null;
                        Job job2 = popCardViewManager.LJ;
                        if (job2 != null) {
                            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
                        }
                        popCardViewManager.LJ = null;
                    }
                }

                @Override // X.InterfaceC624660OVh
                public final void LIZ(C0OV6 controller) {
                    String roomAnchorId;
                    String roomAnchorSecId;
                    EcomEntranceForm ecomEntranceForm;
                    Intrinsics.checkNotNullParameter(controller, "controller");
                    C2346411GmK c2346411GmKLJIILLIIL = controller.LJIILLIIL();
                    if (c2346411GmKLJIILLIIL != null) {
                        C624550OUw c624550OUw = new C624550OUw(c2346411GmKLJIILLIIL, controller);
                        LiveRoomInfo liveRoomInfo = new LiveRoomInfo();
                        String strLJI = controller.LJJIIJ().LJJIIJZLJL().LJJLIIIJLLLLLLLZ().LJI(IRelatedInfoManager$Scene.CARRY_ON_CARD);
                        liveRoomInfo.LIZ = controller.LJJJJJL();
                        liveRoomInfo.LIZIZ = controller.LJJIIZI();
                        ECRoomState eCRoomStateLJJJJZ = controller.LJJJJZ();
                        String groupId = null;
                        if (eCRoomStateLJJJJZ != null) {
                            roomAnchorId = eCRoomStateLJJJJZ.getRoomAnchorId();
                        } else {
                            roomAnchorId = null;
                        }
                        liveRoomInfo.LIZJ = roomAnchorId;
                        ECRoomState eCRoomStateLJJJJZ2 = controller.LJJJJZ();
                        if (eCRoomStateLJJJJZ2 != null) {
                            roomAnchorSecId = eCRoomStateLJJJJZ2.getRoomAnchorSecId();
                        } else {
                            roomAnchorSecId = null;
                        }
                        liveRoomInfo.LIZLLL = roomAnchorSecId;
                        if (strLJI == null) {
                            ecomEntranceForm = EcomEntranceForm.LivePopupCard.INSTANCE;
                        } else {
                            ecomEntranceForm = EcomEntranceForm.LivePopupRelated.INSTANCE;
                        }
                        liveRoomInfo.LJ = c624550OUw.LIZJ(ecomEntranceForm.getValue());
                        liveRoomInfo.LJFF = controller.LJJIZ();
                        LiveRoomParams liveRoomParamsLJJJIL = controller.LJJJIL();
                        if (liveRoomParamsLJJJIL != null) {
                            groupId = liveRoomParamsLJJJIL.getGroupId();
                        }
                        liveRoomInfo.LJI = groupId;
                        liveRoomInfo.LJII = strLJI;
                        C624700OVl c624700OVl = this.LIZ;
                        c624700OVl.getClass();
                        C389030F7a.LIZ("onInit", liveRoomInfo);
                        if (!c624700OVl.LIZIZ) {
                            c624700OVl.LIZ = new PopCardViewManager(liveRoomInfo);
                            c624700OVl.LIZIZ = true;
                        }
                    }
                }

                @Override // X.InterfaceC624660OVh
                public final void LIZIZ(String intentType, String str) {
                    Intrinsics.checkNotNullParameter(intentType, "intentType");
                    C624700OVl c624700OVl = this.LIZ;
                    c624700OVl.getClass();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(intentType);
                    sb.append(':');
                    sb.append(str);
                    C389030F7a.LIZ("handleIntent", StringBuilderCache.release(sb));
                    PopCardViewManager popCardViewManager = c624700OVl.LIZ;
                    if (popCardViewManager != null) {
                        popCardViewManager.LIZJ.LIZJ(intentType, str);
                    }
                }

                @Override // X.InterfaceC624660OVh
                public final C624670OVi LIZJ(Context context, InterfaceC2344371Gj2 iLiveRoomViewHandler, C2346411GmK ecContext, C0OV6 roomContextController) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(ecContext, "ecContext");
                    Intrinsics.checkNotNullParameter(iLiveRoomViewHandler, "iLiveRoomViewHandler");
                    Intrinsics.checkNotNullParameter(roomContextController, "roomContextController");
                    return new C624670OVi(context, iLiveRoomViewHandler, ecContext, roomContextController);
                }
            };
        } else {
            interfaceC624660OVh = null;
        }
        this.l = interfaceC624660OVh;
    }

    public final void LJJJJLL(boolean z) {
        if (LJIIZILJ()) {
            if (this.c != null && this.d > 0) {
                String strLJJIIJZLJL = LJJIIJZLJL();
                String strLJJII = LJJII();
                ECUIPromotion eCUIPromotion = this.c;
                Intrinsics.checkNotNull(eCUIPromotion);
                String promotionId = eCUIPromotion.getPromotionId();
                ECUIPromotion eCUIPromotion2 = this.c;
                Intrinsics.checkNotNull(eCUIPromotion2);
                String eventItemType = eCUIPromotion2.getEventItemType();
                long j = this.d;
                TransmitHandler transmitHandler = C0OP7.LIZ;
                new C0OMN(strLJJIIJZLJL, strLJJII, promotionId, eventItemType, SystemClock.elapsedRealtime() - j).LJII();
            }
            this.c = null;
            this.d = 0L;
            if (z) {
                String strLJJII2 = LJJII();
                String strLJJIII = LJJIII();
                final String strLJJIIJZLJL2 = LJJIIJZLJL();
                CoreRequests.LJFF(strLJJII2, strLJJIII, strLJJIIJZLJL2, null, "0", null, new InterfaceC1902420zUr<ECPromotion>() { // from class: X.0OUQ
                    @Override // X.InterfaceC1902420zUr
                    public final void onError(Throwable th) {
                    }

                    @Override // X.InterfaceC1902420zUr
                    public final void onSuccess(ECPromotion eCPromotion) {
                        ECPromotion eCPromotion2 = eCPromotion;
                        if (TextUtils.equals(strLJJIIJZLJL2, this.LJJIIJZLJL())) {
                            this.c = C0OP7.LIZLLL(eCPromotion2);
                            this.d = SystemClock.elapsedRealtime();
                        }
                    }
                });
            }
        }
    }

    @Override // X.C0OXR, X.InterfaceC2346611Gme
    public void onLiveFinished(Context context, ECRoomState eCRoomState) {
        super.onLiveFinished(context, eCRoomState);
    }

    @JvmStatic
    public static final C0OUN LJJJJL(String str, String str2) {
        return ControllerCenter.LJFF(str, str2);
    }

    public final void LJJJJJ(String text, boolean z) {
        Intrinsics.checkNotNullParameter(text, "text");
        try {
            Long lValueOf = Long.valueOf(Long.parseLong(LJJIIJZLJL()));
            if (lValueOf != null) {
                lValueOf.longValue();
                if (LJIJJLI()) {
                    LJIILJJIL().insertLegalMessage(lValueOf.longValue(), text, z);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.con2.bu.ExplainCardController", "insertLegalMessage", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void LJJJJIZL(C0OP6 c0op6, String str, String str2, boolean z) {
        float f;
        InterfaceC2351731Guu interfaceC2351731GuuLJJLIIIJL = LJJIIJ().LJJIIJZLJL().LJJLIIIJL();
        if (interfaceC2351731GuuLJJLIIIJL != null && c0op6 != null) {
            String eventItemType = c0op6.getEventItemType();
            if (eventItemType == null) {
                eventItemType = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("anchor_id", LJJII());
                if (C624970OWm.LJ()) {
                    jSONObject.put("anchor_open_id", LJJII());
                }
                jSONObject.put("room_id", LJJIIJZLJL());
                jSONObject.put("commodity_id", c0op6.getPromotionId());
                jSONObject.put("commodity_type", eventItemType);
                String strMo263getPrice = c0op6.mo263getPrice();
                if (strMo263getPrice != null) {
                    f = Float.parseFloat(strMo263getPrice);
                } else {
                    f = 0.0f;
                }
                jSONObject.put("commodity_price", (int) (f * 100));
                jSONObject.put("go_to_tag", str2);
                jSONObject.put("screen_type", C622130OLo.LJIILJJIL(null, null));
                jSONObject.put("action_type", C622130OLo.LJIIJJI("action_type"));
                jSONObject.put("enter_from_merge", C622130OLo.LJIIJJI("enter_from_merge"));
                jSONObject.put("enter_method", C622130OLo.LJIIJJI("enter_method"));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.r.con2.bu.ExplainCardController", "informLiveRoomClickPromotion", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            interfaceC2351731GuuLJJLIIIJL.onClickPromotion("live_ad", "click_product", str, jSONObject);
            if (LJJIIZ().getEnterFromSpecialAd()) {
                interfaceC2351731GuuLJJLIIIJL.onClickPromotion("detail_ad", "click", "", jSONObject);
            }
            if (z && !Intrinsics.areEqual("short_half_screen_card", str2)) {
                interfaceC2351731GuuLJJLIIIJL.onClickPromotion("live_ad", "live_click_buy_right_now", str, jSONObject);
            }
        }
    }
}
