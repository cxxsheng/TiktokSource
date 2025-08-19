package X;

import Y.AConsumerS119S0100000_32;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.util.LongSparseArray;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.utils.StateMachine;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.utility.ServiceManager;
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
import com.bytedance.android.livesdk.gift.platform.format.panel.statemachine.FormatGiftListViewModel;
import com.bytedance.android.livesdkapi.util.url.UrlBuilder;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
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

/* renamed from: X.0st7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1648380st7 extends AbsGiftStateMachineViewModel implements C07VH {
    public final DataCenter e;
    public final Function1<AbstractC909630Zfa<? extends AbstractC1652650t00, ? extends GiftStateMachineConfig.Event, ? extends AbstractC1648580stR>, Unit> f;
    public final StateMachine<AbstractC1652650t00, GiftStateMachineConfig.Event, AbstractC1648580stR> g;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        LIZ();
    }

    public final Context getContext() {
        Object obj = this.a;
        if (obj instanceof Context) {
            return (Context) obj;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.gift.platform.business.dialog.v2.viewmodel.AbsGiftStateMachineViewModel
    public final void LIZJ(GiftStateMachineConfig.Event event) throws JSONException {
        Object objLJFF;
        InterfaceC1162704Zy<Boolean> interfaceC1162704ZyIl1;
        InterfaceC1616790s4A<Unit> interfaceC1616790s4ATl1;
        boolean z;
        String value;
        InterfaceC1162204Zt<String> interfaceC1162204ZtMl1;
        boolean z2;
        Map map;
        long id;
        LongSparseArray longSparseArray;
        IGiftPage iGiftPage;
        Object objLJFF2;
        Intrinsics.checkNotNullParameter(event, "event");
        Object objLJFF3 = null;
        if (event instanceof C1650120svv) {
            C1650120svv c1650120svv = (C1650120svv) event;
            AbsPanel<?> absPanel = c1650120svv.LIZIZ;
            AbsPanel.GiftPanelSelectType giftPanelSelectType = c1650120svv.LIZJ;
            if (giftPanelSelectType != AbsPanel.GiftPanelSelectType.DEFAULT_SELECTED && giftPanelSelectType != AbsPanel.GiftPanelSelectType.LOCATED) {
                z2 = false;
            } else {
                z2 = true;
            }
            FormatGiftListViewModel formatGiftListViewModelLJII = C1648520stL.LJII();
            if (formatGiftListViewModelLJII != null) {
                map = formatGiftListViewModelLJII.f;
            } else {
                map = new HashMap();
            }
            T t2 = absPanel.LJII;
            if (t2 instanceof IGift) {
                Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.bytedance.android.livesdk.gift.model.IGift");
                IGift iGift = (IGift) t2;
                if ((iGift.getReqExtraType() & 2) == 2) {
                    GiftScope giftScopeLIZ = C1650630swk.LIZ();
                    if (giftScopeLIZ != null) {
                        ScopeManager.LIZ.getClass();
                        objLJFF2 = ScopeManager.LJFF(giftScopeLIZ, GiftExtraRepo.class);
                    } else {
                        objLJFF2 = null;
                    }
                    GiftExtraRepo giftExtraRepo = (GiftExtraRepo) objLJFF2;
                    if (giftExtraRepo != null) {
                        giftExtraRepo.LJJ(CollectionsKt__CollectionsJVMKt.listOf(Long.valueOf(iGift.getId())), "handleSelectedGift", null, AFLambdaS330S0000000_32.get$arr$(139));
                    }
                }
                Iterator it = map.keySet().iterator();
                while (true) {
                    if (it.hasNext()) {
                        iGiftPage = (IGiftPage) it.next();
                        if (iGiftPage.getPageType() == C1648520stL.LIZJ()) {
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
                    Context context = getContext();
                    if (context != null) {
                        C1649570sv2 c1649570sv2Uv = ((InterfaceC1644390smg) C658270Pl8.LIZ(InterfaceC1644390smg.class)).Uv(1, context);
                        c1649570sv2Uv.LJFF(abstractC1648400st9.LJIIJJI());
                        c1649570sv2Uv.LIZ(2, R.string.__res_0x7f11a812, new DialogInterface.OnClickListener() { // from class: X.0stC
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
                    Context context2 = getContext();
                    if (context2 != null) {
                        InterfaceC824070WEg interfaceC824070WEg = (InterfaceC824070WEg) C1486800ogV.LIZ(InterfaceC824070WEg.class);
                        String strBuild = urlBuilder.build();
                        Intrinsics.checkNotNullExpressionValue(strBuild, "build(...)");
                        interfaceC824070WEg.S(context2, strBuild);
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
            Context context3 = getContext();
            if (context3 != null) {
                this.d.add(((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).i1(context3, new ALambdaS44S0001000_30(i, 4)).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 433), 241), new AConsumerS119S0100000_32((Function1) AFLambdaS378S0000000_20.get$arr$(19), 241)));
            }
        } else if (!(event instanceof C1648870stu) && !(event instanceof C1649210suS)) {
            if (event instanceof C1648410stA) {
                C1648410stA c1648410stA = (C1648410stA) event;
                C1645230so2 c1645230so2 = c1648410stA.LIZIZ;
                String str = "click";
                if (c1645230so2 == null) {
                    c1645230so2 = new C1645230so2("click", "gift_recharge");
                }
                final boolean z3 = c1648410stA.LIZJ;
                if (!TextUtils.isEmpty(c1645230so2.LIZLLL) && !TextUtils.isEmpty(c1645230so2.LJ)) {
                    if (!((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).isLogin()) {
                        GiftScope giftScopeLIZ2 = C1650630swk.LIZ();
                        if (giftScopeLIZ2 != null) {
                            ScopeManager.LIZ.getClass();
                            objLJFF3 = ScopeManager.LJFF(giftScopeLIZ2, GiftInRoomService.class);
                        }
                        GiftInRoomService giftInRoomService = (GiftInRoomService) objLJFF3;
                        if (giftInRoomService != null) {
                            giftInRoomService.LIZ(1002);
                        } else {
                            C1644670sn8.LJFF(new C1648160ssl(1002));
                        }
                    } else if (!((C17PT) C658270Pl8.LIZ(C17PT.class)).interceptOperation("recharge")) {
                        if (C1646460sq1.LIZ() == C1646460sq1.LJ) {
                            String str2 = c1645230so2.LIZLLL;
                            Intrinsics.checkNotNullExpressionValue(str2, "getChargeReason(...)");
                            String str3 = c1645230so2.LJ;
                            Intrinsics.checkNotNullExpressionValue(str3, "getChargeScene(...)");
                            long j = c1645230so2.LJII;
                            int i2 = c1645230so2.LJIIIZ;
                            long j2 = c1645230so2.LJIIIIZZ;
                            long j3 = c1645230so2.LJIIJ;
                            long j4 = c1645230so2.LJI;
                            String str4 = c1645230so2.LJIIJJI;
                            Intrinsics.checkNotNullExpressionValue(str4, "getGiftSendType(...)");
                            Context context4 = getContext();
                            if (context4 != null && (context4 instanceof FragmentActivity)) {
                                if (!TextUtils.equals("gift_recharge", str3)) {
                                    str = "call";
                                }
                                if (j4 > 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
                                if (giftContextLIZIZ == null || (interfaceC1162204ZtMl1 = giftContextLIZIZ.ml1()) == null || (value = interfaceC1162204ZtMl1.getValue()) == null) {
                                    value = "";
                                }
                                C21155217jn c21155217jn = new C21155217jn(true, str2, null, j4, z, 0, 0, str3, str, new C21150017ix(value, str4, j3, j2, j, i2, (C1647620srt) null, 192), null, null, null, 31844);
                                IService service = ServiceManager.getService(IRechargeService.class);
                                Intrinsics.checkNotNull(service);
                                ((IRechargeService) service).showRechargeDialogFragment(context4, c21155217jn, new InterfaceC21151817jF() { // from class: X.0st8
                                    @Override // X.InterfaceC21151817jF
                                    public final /* synthetic */ void LIZIZ(int i3, int i4, long j5) {
                                    }

                                    @Override // X.InterfaceC21151817jF
                                    public final void LIZ() {
                                        Object objLJFF4;
                                        InterfaceC1162704Zy<Boolean> interfaceC1162704ZyIl12;
                                        if (!z3) {
                                            return;
                                        }
                                        GiftContext giftContextLIZIZ2 = C1644670sn8.LIZIZ();
                                        if (giftContextLIZIZ2 != null && (interfaceC1162704ZyIl12 = giftContextLIZIZ2.Il1()) != null) {
                                            interfaceC1162704ZyIl12.setValue(Boolean.TRUE);
                                        }
                                        this.getClass();
                                        GiftScope giftScopeLIZ3 = C1650630swk.LIZ();
                                        if (giftScopeLIZ3 != null) {
                                            ScopeManager.LIZ.getClass();
                                            objLJFF4 = ScopeManager.LJFF(giftScopeLIZ3, InterfaceC1648460stF.class);
                                        } else {
                                            objLJFF4 = null;
                                        }
                                        InterfaceC1648460stF interfaceC1648460stF = (InterfaceC1648460stF) objLJFF4;
                                        if (interfaceC1648460stF != null) {
                                            interfaceC1648460stF.LIZ(0L);
                                        }
                                    }
                                });
                                if (z3) {
                                    C1644670sn8.LJFF(new C1644680sn9(0L, 7));
                                }
                            }
                        } else {
                            Context context5 = getContext();
                            if (context5 != null && (context5 instanceof Activity)) {
                                ((InterfaceC20992016yZ) C658270Pl8.LIZ(InterfaceC20992016yZ.class)).openWallet((Activity) context5);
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
                    objLJFF = null;
                    dataCenter.lambda$put$1("data_gift_send_extra", null);
                } else {
                    objLJFF = null;
                }
                GiftScope giftScopeLIZ3 = C1650630swk.LIZ();
                if (giftScopeLIZ3 != null) {
                    ScopeManager.LIZ.getClass();
                    objLJFF = ScopeManager.LJFF(giftScopeLIZ3, InterfaceC1648460stF.class);
                }
                InterfaceC1648460stF interfaceC1648460stF = (InterfaceC1648460stF) objLJFF;
                if (interfaceC1648460stF != null) {
                    interfaceC1648460stF.LIZIZ();
                }
            } else if (event instanceof C1648510stK) {
                if (((C1648510stK) event).LIZLLL) {
                    this.g.transition(C1648450stE.LIZIZ, null);
                }
            } else if ((event instanceof C1649160suN) || (event instanceof C1649150suM)) {
                C1644670sn8.LJFF(C1648450stE.LIZIZ);
            } else if (event instanceof C1649200suR) {
                event.getClass();
                Context context6 = getContext();
                if (context6 != null) {
                    C21145417iD.LIZ(context6);
                }
            }
        } else {
            return;
        }
        this.g.transition(event, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1648380st7(Context context, DataCenter dataCenter) {
        super((LifecycleOwner) context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = dataCenter;
        ALambdaS916S0100000_32 aLambdaS916S0100000_32 = new ALambdaS916S0100000_32(this, 432);
        this.f = aLambdaS916S0100000_32;
        this.g = GiftStateMachineConfig.LIZ(aLambdaS916S0100000_32);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(int r18, long r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 235
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1648380st7.LIZLLL(int, long):void");
    }
}
