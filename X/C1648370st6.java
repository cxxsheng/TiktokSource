package X;

import Y.AConsumerS119S0100000_32;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.LongSparseArray;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.StateMachine;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.LocateGiftInfo;
import com.bytedance.android.livesdk.chatroom.event.WannaSendGiftEvent;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftPage;
import com.bytedance.android.livesdk.gift.model.IProp;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.panel.AbsPanel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.AbsGiftStateMachineViewModel;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.GiftStateMachineConfig;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftInRoomService;
import com.bytedance.android.livesdk.gift.vs.panel.statemachine.GiftListViewModelNew;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.util.url.UrlBuilder;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS44S0001000_30;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0st6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1648370st6 extends AbsGiftStateMachineViewModel {
    public final DataCenter e;
    public final Function1<AbstractC909630Zfa<? extends AbstractC1652650t00, ? extends GiftStateMachineConfig.Event, ? extends AbstractC1648580stR>, Unit> f;
    public final StateMachine<AbstractC1652650t00, GiftStateMachineConfig.Event, AbstractC1648580stR> g;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.AbsGiftStateMachineViewModel
    public final void LIZJ(GiftStateMachineConfig.Event event) throws JSONException {
        Context context;
        InterfaceC1162704Zy<Boolean> interfaceC1162704ZyIl1;
        InterfaceC1616790s4A<Unit> interfaceC1616790s4ATl1;
        Context context2;
        Context context3;
        boolean z;
        InterfaceC1162204Zt<String> interfaceC1162204ZtMl1;
        String value;
        Context context4;
        boolean z2;
        Map map;
        long id;
        Context context5;
        Context context6;
        LongSparseArray longSparseArray;
        IGiftPage iGiftPage;
        Object objLJFF;
        Intrinsics.checkNotNullParameter(event, "event");
        String str = "";
        Object objLJFF2 = null;
        if (event instanceof C1650120svv) {
            C1650120svv c1650120svv = (C1650120svv) event;
            AbsPanel<?> absPanel = c1650120svv.LIZIZ;
            AbsPanel.GiftPanelSelectType giftPanelSelectType = c1650120svv.LIZJ;
            if (giftPanelSelectType != AbsPanel.GiftPanelSelectType.DEFAULT_SELECTED && giftPanelSelectType != AbsPanel.GiftPanelSelectType.LOCATED) {
                z2 = false;
            } else {
                z2 = true;
            }
            GiftListViewModelNew giftListViewModelNewLJIIJJI = C1648290ssy.LJIIJJI();
            if (giftListViewModelNewLJIIJJI != null) {
                map = giftListViewModelNewLJIIJJI.g;
            } else {
                map = new HashMap();
            }
            T t2 = absPanel.LJII;
            if (t2 instanceof IGift) {
                Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.IGift");
                IGift iGift = (IGift) t2;
                if ((iGift.getReqExtraType() & 2) == 2) {
                    GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
                    if (giftScopeLIZIZ != null) {
                        ScopeManager.LIZ.getClass();
                        objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, GiftExtraRepo.class);
                    } else {
                        objLJFF = null;
                    }
                    GiftExtraRepo giftExtraRepo = (GiftExtraRepo) objLJFF;
                    if (giftExtraRepo != null) {
                        giftExtraRepo.LJJ(CollectionsKt__CollectionsJVMKt.listOf(Long.valueOf(iGift.getId())), "handleSelectedGift", null, AFLambdaS330S0000000_32.get$arr$(139));
                    }
                }
                Iterator it = map.keySet().iterator();
                while (true) {
                    if (it.hasNext()) {
                        iGiftPage = (IGiftPage) it.next();
                        if (iGiftPage.getPageType() == C1648290ssy.LJFF()) {
                            longSparseArray = (LongSparseArray) map.get(iGiftPage);
                            break;
                        }
                    } else {
                        longSparseArray = null;
                        iGiftPage = null;
                        break;
                    }
                }
                if (z2 && c1650120svv.LJ && iGiftPage != null) {
                    LIZLLL(iGiftPage.getPageType(), iGift.getId());
                }
                if (longSparseArray != null && longSparseArray.get(iGift.getId()) != null) {
                    Object obj = longSparseArray.get(iGift.getId());
                    Intrinsics.checkNotNull(obj);
                    ((Number) obj).intValue();
                }
            } else if ((t2 instanceof IProp) && c1650120svv.LJ) {
                Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.IProp");
                IGift gift = ((IProp) t2).getGift();
                if (gift != null) {
                    id = gift.getId();
                } else {
                    id = 0;
                }
                LIZLLL(5, id);
            }
            if (absPanel instanceof AbstractC1648400st9) {
                AbstractC1648400st9 abstractC1648400st9 = (AbstractC1648400st9) absPanel;
                if (abstractC1648400st9.LJIILL()) {
                    InterfaceC1641350shm interfaceC1641350shmLIZJ = C1644670sn8.LIZJ(false);
                    if (interfaceC1641350shmLIZJ != null && (context6 = interfaceC1641350shmLIZJ.getContext()) != null) {
                        C1649570sv2 c1649570sv2Uv = ((InterfaceC1644390smg) C658270Pl8.LIZ(InterfaceC1644390smg.class)).Uv(1, context6);
                        c1649570sv2Uv.LJFF(abstractC1648400st9.LJIIJJI());
                        c1649570sv2Uv.LIZ(2, R.string.__res_0x7f11a812, new DialogInterface.OnClickListener() { // from class: X.0stD
                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i) {
                                dialogInterface.dismiss();
                            }
                        });
                        c1649570sv2Uv.LJIIIZ();
                    }
                    Preference preference = C1649330sue.LJIIL;
                    KProperty<?>[] kPropertyArr = C1649330sue.LIZ;
                    HashSet hashSet = (HashSet) preference.getValue(null, kPropertyArr[11]);
                    hashSet.add(Long.valueOf(abstractC1648400st9.LIZJ()));
                    preference.setValue(null, kPropertyArr[11], hashSet);
                } else if (abstractC1648400st9.LJIILJJIL()) {
                    abstractC1648400st9.LJIIJ();
                    UrlBuilder urlBuilder = new UrlBuilder("");
                    InterfaceC1641350shm interfaceC1641350shmLIZJ2 = C1644670sn8.LIZJ(false);
                    if (interfaceC1641350shmLIZJ2 != null && (context5 = interfaceC1641350shmLIZJ2.getContext()) != null) {
                        InterfaceC824070WEg interfaceC824070WEg = (InterfaceC824070WEg) C1486800ogV.LIZ(InterfaceC824070WEg.class);
                        String strBuild = urlBuilder.build();
                        Intrinsics.checkNotNullExpressionValue(strBuild, "build(...)");
                        interfaceC824070WEg.S(context5, strBuild);
                    }
                    Preference preference2 = C1649330sue.LJIILIIL;
                    KProperty<?>[] kPropertyArr2 = C1649330sue.LIZ;
                    HashSet hashSet2 = (HashSet) preference2.getValue(null, kPropertyArr2[12]);
                    hashSet2.add(String.valueOf(abstractC1648400st9.LIZJ()));
                    preference2.setValue(null, kPropertyArr2[12], hashSet2);
                }
            }
        } else if (event instanceof C1648160ssl) {
            int i = ((C1648160ssl) event).LIZIZ;
            C1644670sn8.LJFF(C1648450stE.LIZIZ);
            InterfaceC1641350shm interfaceC1641350shmLIZJ3 = C1644670sn8.LIZJ(false);
            if (interfaceC1641350shmLIZJ3 != null && (context4 = interfaceC1641350shmLIZJ3.getContext()) != null) {
                this.d.add(((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).i1(context4, new ALambdaS44S0001000_30(i, 5)).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 443), 247), new AConsumerS119S0100000_32((Function1) AFLambdaS378S0000000_20.get$arr$(20), 247)));
            }
        } else if (!(event instanceof C1648870stu) && !(event instanceof C1649210suS)) {
            if (event instanceof C1648410stA) {
                C1648410stA c1648410stA = (C1648410stA) event;
                C1645230so2 c1645230so2 = c1648410stA.LIZIZ;
                String str2 = "click";
                if (c1645230so2 == null) {
                    c1645230so2 = new C1645230so2("click", "gift_recharge");
                }
                final boolean z3 = c1648410stA.LIZJ;
                if (!TextUtils.isEmpty(c1645230so2.LIZLLL) && !TextUtils.isEmpty(c1645230so2.LJ)) {
                    if (!((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).isLogin()) {
                        GiftScope giftScopeLIZIZ2 = C1650630swk.LIZIZ();
                        if (giftScopeLIZIZ2 != null) {
                            ScopeManager.LIZ.getClass();
                            objLJFF2 = ScopeManager.LJFF(giftScopeLIZIZ2, GiftInRoomService.class);
                        }
                        GiftInRoomService giftInRoomService = (GiftInRoomService) objLJFF2;
                        if (giftInRoomService != null) {
                            giftInRoomService.LIZ(1002);
                        } else {
                            C1644670sn8.LJFF(new C1648160ssl(1002));
                        }
                    } else if (!((C17PT) C658270Pl8.LIZ(C17PT.class)).interceptOperation("recharge")) {
                        if (C1646460sq1.LIZ() == C1646460sq1.LJ) {
                            String str3 = c1645230so2.LIZLLL;
                            Intrinsics.checkNotNullExpressionValue(str3, "getChargeReason(...)");
                            String str4 = c1645230so2.LJ;
                            Intrinsics.checkNotNullExpressionValue(str4, "getChargeScene(...)");
                            long j = c1645230so2.LJII;
                            int i2 = c1645230so2.LJIIIZ;
                            long j2 = c1645230so2.LJIIIIZZ;
                            long j3 = c1645230so2.LJIIJ;
                            long j4 = c1645230so2.LJI;
                            String str5 = c1645230so2.LJIIJJI;
                            Intrinsics.checkNotNullExpressionValue(str5, "getGiftSendType(...)");
                            InterfaceC1641350shm interfaceC1641350shmLIZJ4 = C1644670sn8.LIZJ(false);
                            if (interfaceC1641350shmLIZJ4 != null && (context3 = interfaceC1641350shmLIZJ4.getContext()) != null && (context3 instanceof FragmentActivity)) {
                                if (!TextUtils.equals("gift_recharge", str4)) {
                                    str2 = "call";
                                }
                                if (j4 > 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
                                if (giftContextLIZIZ != null && (interfaceC1162204ZtMl1 = giftContextLIZIZ.ml1()) != null && (value = interfaceC1162204ZtMl1.getValue()) != null) {
                                    str = value;
                                }
                                C21155217jn c21155217jn = new C21155217jn(true, str3, null, j4, z, 0, 0, str4, str2, new C21150017ix(str, str5, j3, j2, j, i2, (C1647620srt) null, 192), null, null, null, 31844);
                                IService service = ServiceManager.getService(IRechargeService.class);
                                Intrinsics.checkNotNull(service);
                                ((IRechargeService) service).showRechargeDialogFragment(context3, c21155217jn, new InterfaceC21151817jF() { // from class: X.0srs
                                    @Override // X.InterfaceC21151817jF
                                    public final /* synthetic */ void LIZIZ(int i3, int i4, long j5) {
                                    }

                                    @Override // X.InterfaceC21151817jF
                                    public final void LIZ() {
                                        IRoom iRoomK6;
                                        InterfaceC1162704Zy<Boolean> interfaceC1162704ZyIl12;
                                        if (!z3) {
                                            return;
                                        }
                                        GiftContext giftContextLIZIZ2 = C1644670sn8.LIZIZ();
                                        if (giftContextLIZIZ2 != null && (interfaceC1162704ZyIl12 = giftContextLIZIZ2.Il1()) != null) {
                                            interfaceC1162704ZyIl12.setValue(Boolean.TRUE);
                                        }
                                        this.getClass();
                                        InterfaceC15980067j.LJJLIL.getClass();
                                        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
                                        if (interfaceC1642330sjM != null && (iRoomK6 = interfaceC1642330sjM.k6()) != null) {
                                            if (C1648290ssy.LJIJ()) {
                                                GiftScope giftScopeLIZIZ3 = C1650630swk.LIZIZ();
                                                if (giftScopeLIZIZ3 != null) {
                                                    ScopeManager.LIZ.getClass();
                                                    if (ScopeManager.LJFF(giftScopeLIZIZ3, C1647600srr.class) != null) {
                                                        Bundle bundle = new Bundle();
                                                        bundle.putString("gift_show_from", "recharge_panel");
                                                        RxBus rxBusLIZJ = RxBus.LIZJ();
                                                        LocateGiftInfo.Companion.getClass();
                                                        rxBusLIZJ.LIZ(new WannaSendGiftEvent((IBaseUser) null, C1647710ss2.LIZIZ(0), bundle, "", 0, (JSONObject) null));
                                                        return;
                                                    }
                                                    return;
                                                }
                                                return;
                                            }
                                            GiftScope giftScopeLIZIZ4 = C1650630swk.LIZIZ();
                                            if (giftScopeLIZIZ4 == null) {
                                                return;
                                            }
                                            ScopeManager.LIZ.getClass();
                                            if (ScopeManager.LJFF(giftScopeLIZIZ4, C1647600srr.class) == null) {
                                                return;
                                            }
                                            IBaseUser owner = iRoomK6.getOwner();
                                            Bundle bundle2 = new Bundle();
                                            bundle2.putString("gift_show_from", "recharge_panel");
                                            RxBus rxBusLIZJ2 = RxBus.LIZJ();
                                            LocateGiftInfo.Companion.getClass();
                                            rxBusLIZJ2.LIZ(new WannaSendGiftEvent(owner, C1647710ss2.LIZIZ(0), bundle2, "", 0, (JSONObject) null));
                                        }
                                    }
                                });
                                if (z3) {
                                    C1644670sn8.LJFF(new C1644680sn9(0L, 7));
                                }
                            }
                        } else {
                            InterfaceC1641350shm interfaceC1641350shmLIZJ5 = C1644670sn8.LIZJ(false);
                            if (interfaceC1641350shmLIZJ5 != null && (context2 = interfaceC1641350shmLIZJ5.getContext()) != null && (context2 instanceof Activity)) {
                                ((InterfaceC20992016yZ) C658270Pl8.LIZ(InterfaceC20992016yZ.class)).openWallet((Activity) context2);
                            }
                        }
                    }
                }
            } else if (event instanceof C1644680sn9) {
                GiftContext giftContextLIZIZ2 = C1644670sn8.LIZIZ();
                if (giftContextLIZIZ2 != null && (interfaceC1616790s4ATl1 = giftContextLIZIZ2.tl1()) != null) {
                    interfaceC1616790s4ATl1.LIZ(Unit.INSTANCE);
                }
                GiftContext giftContextLIZIZ3 = C1644670sn8.LIZIZ();
                if (giftContextLIZIZ3 != null && (interfaceC1162704ZyIl1 = giftContextLIZIZ3.Il1()) != null) {
                    interfaceC1162704ZyIl1.setValue(Boolean.FALSE);
                }
                DataCenter dataCenter = this.e;
                if (dataCenter != null) {
                    dataCenter.lambda$put$1("data_gift_send_extra", null);
                }
            } else if (event instanceof C1648510stK) {
                if (((C1648510stK) event).LIZLLL) {
                    this.g.transition(C1648450stE.LIZIZ, null);
                }
            } else if ((event instanceof C1649160suN) || (event instanceof C1649150suM)) {
                C1644670sn8.LJFF(C1648450stE.LIZIZ);
            } else if (event instanceof C1649200suR) {
                event.getClass();
                InterfaceC1641350shm interfaceC1641350shmLIZJ6 = C1644670sn8.LIZJ(false);
                if (interfaceC1641350shmLIZJ6 != null && (context = interfaceC1641350shmLIZJ6.getContext()) != null) {
                    C21145417iD.LIZ(context);
                }
            }
        } else {
            return;
        }
        this.g.transition(event, null);
    }

    public final void LIZLLL(int i, long j) throws JSONException {
        Context context;
        IRoom iRoom;
        boolean z;
        String value;
        InterfaceC1162204Zt<String> interfaceC1162204ZtMl1;
        Long lValueOf;
        String str;
        String requestId;
        String log_pb;
        InterfaceC1641350shm interfaceC1641350shmLIZJ = C1644670sn8.LIZJ(false);
        String str2 = null;
        if (interfaceC1641350shmLIZJ != null) {
            context = interfaceC1641350shmLIZJ.getContext();
        } else {
            context = null;
        }
        DataCenter dataCenter = this.e;
        if (dataCenter != null) {
            iRoom = (IRoom) dataCenter.get("data_room", (String) null);
        } else {
            iRoom = null;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            InterfaceC15980067j.LJJLIL.getClass();
            InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
            if (interfaceC1642330sjM != null) {
                lValueOf = Long.valueOf(interfaceC1642330sjM.Si());
            } else {
                lValueOf = null;
            }
            jSONObject.put("source", lValueOf);
            DataCenter dataCenter2 = this.e;
            if (dataCenter2 != null) {
                str = (String) dataCenter2.get("log_live_feed_layout", (String) null);
            } else {
                str = null;
            }
            jSONObject.put("live_source", str);
            if (iRoom != null) {
                requestId = iRoom.getRequestId();
            } else {
                requestId = null;
            }
            jSONObject.put("request_id", requestId);
            if (iRoom != null) {
                log_pb = iRoom.getLog_pb();
            } else {
                log_pb = null;
            }
            jSONObject.put("log_pb", log_pb);
            DataCenter dataCenter3 = this.e;
            if (dataCenter3 != null) {
                str2 = (String) dataCenter3.get("log_enter_live_source", (String) null);
            }
            jSONObject.put("enter_from", str2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.vs.pa.sta100.gif58", "lgis", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        String idString = C1648290ssy.LJIIZILJ().getIdString();
        if (context != null) {
            if (C1648290ssy.LJFF() == 5 && (!C1648290ssy.LIZJ().isEmpty())) {
                z = true;
            } else {
                z = false;
            }
            DataCenter dataCenter4 = this.e;
            Integer numValueOf = Integer.valueOf(i);
            GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
            if (giftContextLIZIZ == null || (interfaceC1162204ZtMl1 = giftContextLIZIZ.ml1()) == null || (value = interfaceC1162204ZtMl1.getValue()) == null) {
                value = "";
            }
            C1645650soi.LJIJJ(context, dataCenter4, iRoom, jSONObject, idString, numValueOf, value, z, j, C1648290ssy.LJIIZILJ());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1648370st6(C1647940ssP giftViewModelManager, LifecycleOwner owner, DataCenter dataCenter) {
        super(owner);
        Intrinsics.checkNotNullParameter(giftViewModelManager, "giftViewModelManager");
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.e = dataCenter;
        ALambdaS916S0100000_32 aLambdaS916S0100000_32 = new ALambdaS916S0100000_32(this, 442);
        this.f = aLambdaS916S0100000_32;
        this.g = GiftStateMachineConfig.LIZ(aLambdaS916S0100000_32);
    }
}
