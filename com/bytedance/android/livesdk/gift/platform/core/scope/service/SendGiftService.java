package com.bytedance.android.livesdk.gift.platform.core.scope.service;

import X.AbstractC1644280smV;
import X.AbstractC1645050snk;
import X.C07VH;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1611370rvQ;
import X.C1645120snr;
import X.C1645340soD;
import X.C1646440spz;
import X.C1647440srb;
import X.C20924216nd;
import X.C20936016pX;
import X.C658270Pl8;
import X.InterfaceC1640990shC;
import X.InterfaceC1641630siE;
import X.InterfaceC1642330sjM;
import X.InterfaceC1645360soF;
import X.InterfaceC1645700son;
import X.InterfaceC20867216eR;
import X.InterfaceC21223517uo;
import Y.AConsumerS119S0100000_32;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.android.live.core.resources.IMainAssetModel;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.gift.IGiftService;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.profit.fansclub.FansClubEntranceParams;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.recharge.exchange.IAutoExchangeService;
import com.bytedance.android.live.recharge.model.ExchangeType;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.gift.model.GiftExtraInfo;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftBuffInfo;
import com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol;
import com.bytedance.android.livesdk.gift.model.IProp;
import com.bytedance.android.livesdk.gift.model.ISendGiftResult;
import com.bytedance.android.livesdk.gift.model.PluginInfo;
import com.bytedance.android.livesdk.gift.model.SeriesGift;
import com.bytedance.android.livesdk.gift.model.SeriesGiftsInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.topbar.diy.DIYGiftCardLocalInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.ChangeReceiverSource;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.receiver.GiftReceiverRepoService;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.DIYCardSelectType;
import com.bytedance.android.livesdk.gift.platform.business.sendGift.GiftTransaction;
import com.bytedance.android.livesdk.gift.platform.business.sendGift.sendStrategy.ExchangeDiamondPluginCustomResultCode;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt;
import com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType;
import com.bytedance.android.livesdk.gift.platform.core.model.SendGiftSource;
import com.bytedance.android.livesdk.gift.platform.core.model.SendGiftStrategy;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftPanelScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftDataStorageService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftInRoomService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.GiftLogService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.PropListService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.SendGiftRelationService;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS83S1000000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes27.dex */
public final class SendGiftService implements C07VH, InterfaceC21223517uo {
    public final GiftScope a;
    public final DataCenter b;
    public final C1647440srb c;
    public final InterfaceC1642330sjM d;
    public final GiftReceiverRepoService e;
    public final Map<String, InterfaceC1645360soF> f;
    public final List<InterfaceC1645360soF> g;
    public final boolean h;
    public InterfaceC1640990shC i;
    public InterfaceC1641630siE j;
    public int k;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.InterfaceC21223517uo
    public final String FH0() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(hashCode());
        int i = this.k;
        this.k = i + 1;
        sb.append(i);
        return StringBuilderCache.release(sb);
    }

    @Override // X.C07VH
    public final void onStop() {
        IRoom iRoomLJIIIIZZ;
        long roomId;
        this.i = null;
        this.j = null;
        if (this.h && (iRoomLJIIIIZZ = GiftUtilsKt.LJIIIIZZ()) != null) {
            IRoom room = this.d.k6();
            if (room != null && iRoomLJIIIIZZ.getRoomId() == room.getRoomId()) {
                return;
            }
            Pair[] pairArr = new Pair[2];
            pairArr[0] = TuplesKt.to("last_room", String.valueOf(iRoomLJIIIIZZ.getRoomId()));
            IRoom room2 = this.d.k6();
            if (room2 != null) {
                roomId = room2.getRoomId();
            } else {
                roomId = -1;
            }
            pairArr[1] = TuplesKt.to("cur_room", String.valueOf(roomId));
            Map<String, String> paramMap = MapsKt__MapsKt.mutableMapOf(pairArr);
            Intrinsics.checkNotNullParameter(paramMap, "paramMap");
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(paramMap);
            C20936016pX c20936016pX = new C20936016pX();
            c20936016pX.LIZIZ(LogCommon.ROOM);
            C1611370rvQ c1611370rvQYP0 = ((InterfaceC1645700son) C658270Pl8.LIZ(InterfaceC1645700son.class)).yP0();
            new C20924216nd(c1611370rvQYP0);
            ((ArrayList) c20936016pX.LIZ).add(c1611370rvQYP0.LIZ);
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_live_room_status_error", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
        }
    }

    @Override // X.InterfaceC21223517uo
    public final void m81(String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        InterfaceC1645360soF interfaceC1645360soF = (InterfaceC1645360soF) ((HashMap) this.f).get(token);
        if (interfaceC1645360soF != null) {
            interfaceC1645360soF.finish();
        }
    }

    public final void LIZIZ(final GiftTransaction giftTransaction) {
        InterfaceC1640990shC interfaceC1640990shC;
        if (this.j == null && ((ArrayList) this.g).isEmpty() && (interfaceC1640990shC = this.i) != null) {
            interfaceC1640990shC.LIZ();
        }
        ((ArrayList) this.g).add(giftTransaction);
        giftTransaction.LIZJ(new AbstractC1644280smV() { // from class: X.0smU
            @Override // X.InterfaceC1644880snT
            public final void LIZIZ(InterfaceC1645360soF info, AbstractC1644790snK response) {
                InterfaceC1641630siE interfaceC1641630siE;
                Intrinsics.checkNotNullParameter(info, "info");
                Intrinsics.checkNotNullParameter(response, "response");
                ((ArrayList) this.LIZ.g).remove(giftTransaction);
                if (((ArrayList) this.LIZ.g).isEmpty() && (interfaceC1641630siE = this.LIZ.j) != null) {
                    interfaceC1641630siE.LIZ();
                }
            }
        });
    }

    public final GiftTransaction LIZJ(C1645340soD c1645340soD) throws JSONException {
        boolean z = true;
        if (this.h) {
            C1645340soD c1645340soDLIZ = LIZ(c1645340soD, this.d.k6());
            IRoom room = this.d.k6();
            DataCenter dataCenter = this.b;
            ScopeManager scopeManager = ScopeManager.LIZ;
            GiftScope giftScope = this.a;
            scopeManager.getClass();
            if (ScopeManager.LIZJ(giftScope, GiftPanelScope.class) == null) {
                z = false;
            }
            GiftTransaction giftTransaction = new GiftTransaction(c1645340soDLIZ, room, dataCenter, z);
            LJFF(giftTransaction);
            LIZIZ(giftTransaction);
            return giftTransaction;
        }
        IRoom iRoomLJIIIIZZ = GiftUtilsKt.LJIIIIZZ();
        if (iRoomLJIIIIZZ != null) {
            C1645340soD c1645340soDLIZ2 = LIZ(c1645340soD, iRoomLJIIIIZZ);
            DataCenter dataCenter2 = this.b;
            ScopeManager scopeManager2 = ScopeManager.LIZ;
            GiftScope giftScope2 = this.a;
            scopeManager2.getClass();
            if (ScopeManager.LIZJ(giftScope2, GiftPanelScope.class) == null) {
                z = false;
            }
            GiftTransaction giftTransaction2 = new GiftTransaction(c1645340soDLIZ2, iRoomLJIIIIZZ, dataCenter2, z);
            LJFF(giftTransaction2);
            LIZIZ(giftTransaction2);
            return giftTransaction2;
        }
        IRoom room2 = this.d.k6();
        DataCenter dataCenter3 = this.b;
        ScopeManager scopeManager3 = ScopeManager.LIZ;
        GiftScope giftScope3 = this.a;
        scopeManager3.getClass();
        if (ScopeManager.LIZJ(giftScope3, GiftPanelScope.class) == null) {
            z = false;
        }
        GiftTransaction giftTransaction3 = new GiftTransaction(c1645340soD, room2, dataCenter3, z);
        giftTransaction3.finish();
        return giftTransaction3;
    }

    public final int LIZLLL(ReceiverType receiverType) {
        Intrinsics.checkNotNullParameter(receiverType, "receiverType");
        if (GiftUtilsKt.LJIJI()) {
            return 16;
        }
        if (GiftUtilsKt.LJIJ()) {
            return 32;
        }
        if (GiftUtilsKt.LJIIZILJ()) {
            return 64;
        }
        if (this.e.LIZLLL(8)) {
            return 128;
        }
        switch (C1645120snr.LIZ[receiverType.ordinal()]) {
            case 1:
                return 128;
            case 2:
            case 3:
                return 2;
            case 4:
                if (this.e.LIZLLL(2)) {
                    return 2;
                }
                return 1;
            case 5:
                return 1024;
            case 6:
                return 4;
            case 7:
                return 1;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static void LJFF(GiftTransaction giftTransaction) {
        Intrinsics.checkNotNullParameter(giftTransaction, "<this>");
        ArrayList arrayList = (ArrayList) giftTransaction.LJIIJ;
        arrayList.add(new AbstractC1645050snk() { // from class: X.0suc
            /* JADX WARN: Removed duplicated region for block: B:21:0x0067  */
            @Override // X.AbstractC1645050snk, X.InterfaceC1644740snF
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.AbstractC1644790snK LIZIZ(X.InterfaceC1645360soF r16, java.util.List<? extends X.InterfaceC1644880snT> r17, kotlin.jvm.functions.Function1<? super X.AbstractC1644790snK, kotlin.Unit> r18) {
                /*
                    Method dump skipped, instructions count: 593
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1649310suc.LIZIZ(X.0soF, java.util.List, kotlin.jvm.functions.Function1):X.0snK");
            }
        });
        arrayList.add(new AbstractC1645050snk() { // from class: X.0snn
            @Override // X.AbstractC1645050snk, X.InterfaceC1644740snF
            public final AbstractC1644790snK LIZIZ(InterfaceC1645360soF info, List<? extends InterfaceC1644880snT> listener, Function1<? super AbstractC1644790snK, Unit> nextPlugin) {
                Object objLJFF;
                IProp iPropLIZJ;
                Object objLJFF2;
                int iIntValue;
                Intrinsics.checkNotNullParameter(info, "info");
                Intrinsics.checkNotNullParameter(listener, "listener");
                Intrinsics.checkNotNullParameter(nextPlugin, "nextPlugin");
                Integer numValueOf = null;
                IGift iGiftLJIIIIZZ = GiftManagerKt.LJIIIIZZ(info.LJFF().LIZ, null);
                GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
                if (giftScopeLIZIZ != null) {
                    ScopeManager.LIZ.getClass();
                    objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, PropListService.class);
                } else {
                    objLJFF = null;
                }
                PropListService propListService = (PropListService) objLJFF;
                if (propListService != null) {
                    iPropLIZJ = propListService.LIZJ(Long.valueOf(info.LJFF().LIZ));
                } else {
                    iPropLIZJ = null;
                }
                GiftScope giftScopeLIZIZ2 = C1650630swk.LIZIZ();
                if (giftScopeLIZIZ2 != null) {
                    ScopeManager.LIZ.getClass();
                    objLJFF2 = ScopeManager.LJFF(giftScopeLIZIZ2, C1646400spv.class);
                } else {
                    objLJFF2 = null;
                }
                C1646400spv c1646400spv = (C1646400spv) objLJFF2;
                if (c1646400spv != null) {
                    IBaseUser iBaseUserLJFF = info.LJFF().LJFF();
                    ReceiverType receiverTypeLIZLLL = info.LJFF().LJIJI;
                    if (receiverTypeLIZLLL == null) {
                        receiverTypeLIZLLL = C1641980sin.LIZLLL();
                    }
                    numValueOf = Integer.valueOf(C1646400spv.LIZLLL(c1646400spv, iBaseUserLJFF, iGiftLJIIIIZZ, iPropLIZJ, receiverTypeLIZLLL, info.LJFF().LJIJJLI, info.LJFF().LIZIZ, null, null, 192));
                    if (numValueOf != null && numValueOf.intValue() == 0) {
                        return C1644920snX.LIZIZ;
                    }
                }
                if (numValueOf != null) {
                    iIntValue = numValueOf.intValue();
                } else {
                    iIntValue = 201;
                }
                return new C1644840snP(iIntValue, "precheckSendGiftFailed, example: lock or disconnect");
            }
        });
        arrayList.add(new AbstractC1645050snk() { // from class: X.0snj
            @Override // X.AbstractC1645050snk, X.InterfaceC1644740snF
            public final AbstractC1644790snK LIZIZ(InterfaceC1645360soF info, List<? extends InterfaceC1644880snT> listener, Function1<? super AbstractC1644790snK, Unit> nextPlugin) {
                int i;
                Object objLJFF;
                IAssetsModel assets;
                IAssetsModel iAssetsModel;
                String lokiExtra;
                C0AKR c0akrLIZIZ;
                Intrinsics.checkNotNullParameter(info, "info");
                Intrinsics.checkNotNullParameter(listener, "listener");
                Intrinsics.checkNotNullParameter(nextPlugin, "nextPlugin");
                C1645340soD c1645340soDLJFF = info.LJFF();
                IRoom iRoom = info.LJFF().LJJIIZI;
                if (iRoom == null) {
                    i = 411;
                } else if (!c1645340soDLJFF.LJIILLIIL) {
                    long j = c1645340soDLJFF.LIZ;
                    GiftManagerKt.LIZ.getClass();
                    if (GiftManagerKt.LJJIFFI(j)) {
                        int iLIZ = C20866216eH.LIZ();
                        ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).dO0().LJIIJ();
                        if (!(!r3.LIZIZ(iLIZ, 8))) {
                            ILiteGiftProtocol iLiteGiftProtocolFindLiteGiftById = ((IGiftService) ServiceManager.LJIIJ(IGiftService.class)).findLiteGiftById(c1645340soDLJFF.LIZ);
                            if (iLiteGiftProtocolFindLiteGiftById == null || (assets = ((IGiftService) ServiceManager.LJIIJ(IGiftService.class)).getAssets("effects", iLiteGiftProtocolFindLiteGiftById.getPrimaryEffectId())) == null || (iAssetsModel = (IAssetsModel) assets.castToOrNull(IMainAssetModel.class)) == null || (lokiExtra = iAssetsModel.getLokiExtra()) == null || (c0akrLIZIZ = C1641370sho.LIZIZ(lokiExtra)) == null || !Intrinsics.areEqual(c0akrLIZIZ.getGiftType(), "sticker")) {
                                C21198317qk.LIZ(R.string.__res_0x7f119fb8, 0);
                                i = 402;
                            }
                        }
                    }
                    if (!NetworkUtils.isNetworkAvailable(C1621630sBy.LJI())) {
                        C21198317qk.LIZ(R.string.__res_0x7f11947c, 0);
                        i = 403;
                    } else if (((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).getCurrentScene() == 10) {
                        C21198317qk.LIZIZ(C1621630sBy.LJJIII(R.string.__res_0x7f11638c), 0);
                        i = 404;
                    } else if (!((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).isLogin()) {
                        GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
                        if (giftScopeLIZIZ != null) {
                            ScopeManager.LIZ.getClass();
                            objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, GiftInRoomService.class);
                        } else {
                            objLJFF = null;
                        }
                        GiftInRoomService giftInRoomService = (GiftInRoomService) objLJFF;
                        if (giftInRoomService != null) {
                            giftInRoomService.LIZ(1001);
                        } else {
                            C1644670sn8.LJFF(new C1648160ssl(1001));
                        }
                        i = 405;
                    } else if (((C17PT) C658270Pl8.LIZ(C17PT.class)).interceptOperation("gift")) {
                        i = 406;
                    } else if (((InterfaceC20992016yZ) C658270Pl8.LIZ(InterfaceC20992016yZ.class)).isNeedProtectUnderage()) {
                        C21198317qk.LIZ(R.string.__res_0x7f11a3fc, 0);
                        i = 407;
                    } else if (iRoom.getRoomAuthStatus() != null && !iRoom.getRoomAuthStatus().isEnableGift()) {
                        if (iRoom.getRoomAuthStatus().getOffReason() != null && !TextUtils.isEmpty(iRoom.getRoomAuthStatus().getOffReason().getGift())) {
                            C21198317qk.LIZIZ(iRoom.getRoomAuthStatus().getOffReason().getGift(), 0);
                        } else {
                            C21198317qk.LIZ(R.string.__res_0x7f119549, 0);
                        }
                        i = 408;
                    } else {
                        if (C1641980sin.LIZ(c1645340soDLJFF.LJI(), c1645340soDLJFF.LJIJJLI)) {
                            C21198317qk.LIZ(R.string.__res_0x7f1190ed, 0);
                            C1148650ft6.LIZ();
                            i = 410;
                        }
                        return C1644920snX.LIZIZ;
                    }
                } else {
                    if (c1645340soDLJFF.LJIJJ) {
                        i = 401;
                    }
                    return C1644920snX.LIZIZ;
                }
                return new C1644840snP(i, "");
            }
        });
        arrayList.add(new AbstractC1645050snk() { // from class: X.0snl
            @Override // X.AbstractC1645050snk, X.InterfaceC1644740snF
            public final AbstractC1644790snK LIZIZ(InterfaceC1645360soF info, List<? extends InterfaceC1644880snT> listener, Function1<? super AbstractC1644790snK, Unit> nextPlugin) {
                String string;
                InterfaceC1647770ss8 interfaceC1647770ss8;
                String idStr;
                InterfaceC1162704Zy<Bundle> interfaceC1162704ZyNl1;
                Bundle value;
                Intrinsics.checkNotNullParameter(info, "info");
                Intrinsics.checkNotNullParameter(listener, "listener");
                Intrinsics.checkNotNullParameter(nextPlugin, "nextPlugin");
                GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
                if (giftContextLIZIZ != null && (interfaceC1162704ZyNl1 = giftContextLIZIZ.nl1()) != null && (value = interfaceC1162704ZyNl1.getValue()) != null) {
                    string = value.getString("gift_show_from");
                } else {
                    string = null;
                }
                if (TextUtils.equals("icon_feed", string) && (interfaceC1647770ss8 = (InterfaceC1647770ss8) C658270Pl8.LIZ(InterfaceC1647770ss8.class)) != null) {
                    IRoom iRoom = info.LJFF().LJJIIZI;
                    if (iRoom == null || (idStr = iRoom.getIdStr()) == null) {
                        idStr = "";
                    }
                    interfaceC1647770ss8.showInteractionAndEnterRoom(idStr);
                }
                return super.LIZIZ(info, listener, nextPlugin);
            }
        });
        ArrayList arrayList2 = (ArrayList) giftTransaction.LJIIJJI;
        arrayList2.add(new AbstractC1645050snk() { // from class: X.0soH
            @Override // X.AbstractC1645050snk, X.InterfaceC1644740snF
            public final AbstractC1644790snK LIZ(final InterfaceC1645360soF info, final AbstractC1644790snK response, List<? extends InterfaceC1644880snT> listener, final Function1<? super AbstractC1644790snK, Unit> nextPlugin) throws JSONException {
                Object objLJFF;
                long buffDiamondCount;
                IGiftBuffInfo iGiftBuffInfoLJIIIIZZ;
                Intrinsics.checkNotNullParameter(info, "info");
                Intrinsics.checkNotNullParameter(response, "response");
                Intrinsics.checkNotNullParameter(listener, "listener");
                Intrinsics.checkNotNullParameter(nextPlugin, "nextPlugin");
                if (response instanceof C1644870snS) {
                    ILiteGiftProtocol iLiteGiftProtocol = info.LIZIZ().LIZ;
                    if (iLiteGiftProtocol == null) {
                        return C1644920snX.LIZIZ;
                    }
                    GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
                    if (giftScopeLIZIZ != null) {
                        ScopeManager.LIZ.getClass();
                        objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, GiftExtraRepo.class);
                    } else {
                        objLJFF = null;
                    }
                    GiftExtraRepo giftExtraRepo = (GiftExtraRepo) objLJFF;
                    if (giftExtraRepo != null && (iGiftBuffInfoLJIIIIZZ = giftExtraRepo.LJIIIIZZ(info.LJFF().LJIIJ, iLiteGiftProtocol.getId())) != null) {
                        buffDiamondCount = iGiftBuffInfoLJIIIIZZ.getBuffDiamondCount();
                    } else {
                        buffDiamondCount = 0;
                    }
                    int i = ((C1644870snS) response).LJFF;
                    long availableDiamonds = ((IRechargeService) ServiceManager.LJIIJ(IRechargeService.class)).rechargeCenter().getAvailableDiamonds();
                    long diamondCount = (iLiteGiftProtocol.getDiamondCount() + buffDiamondCount) - availableDiamonds;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("lackDiamond = ");
                    sb.append(iLiteGiftProtocol.getDiamondCount());
                    sb.append(" + ");
                    sb.append(buffDiamondCount);
                    sb.append(" - ");
                    sb.append(availableDiamonds);
                    sb.append(" = ");
                    sb.append(diamondCount);
                    ALogger.i("ExchangeDiamondPlugin", StringBuilderCache.release(sb));
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    JSONObject jSONObjectLIZ = C1646240spf.LIZ(info.LJFF().LJJIIZI, info.LIZIZ().LIZJ, info, i);
                    linkedHashMap.put("gift_show_from", jSONObjectLIZ.optString("gift_show_from"));
                    linkedHashMap.put("gift_source", jSONObjectLIZ.optString("gift_source"));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("exchange diamond for send gift, params: ");
                    sb2.append(jSONObjectLIZ);
                    ALogger.i("ExchangeDiamondPlugin", StringBuilderCache.release(sb2));
                    InterfaceC921800ZzD service = C21161317km.a.getService(InterfaceC21162017kt.class);
                    Intrinsics.checkNotNull(service);
                    InterfaceC21162017kt interfaceC21162017kt = (InterfaceC21162017kt) service;
                    if (interfaceC21162017kt.LJII(diamondCount)) {
                        InterfaceC21185817oj interfaceC21185817oj = new InterfaceC21185817oj() { // from class: X.0soG
                            @Override // X.InterfaceC21185817oj
                            public final void LIZJ() {
                                ALogger.i("GiftTransaction", "ExchangeDiamondPlugin: onExchangeCancel");
                                info.LJIIIZ(new C1644910snW(ExchangeDiamondPluginCustomResultCode.ExchangeCancel));
                                nextPlugin.invoke(response);
                            }

                            @Override // X.InterfaceC21185817oj
                            public final void LIZIZ() {
                                ALogger.i("GiftTransaction", "ExchangeDiamondPlugin: onExchangeReturn");
                                info.finish();
                                nextPlugin.invoke(C1644980snd.LIZJ);
                                IGiftService iGiftService = (IGiftService) ServiceManager.getService(IGiftService.class);
                                if (iGiftService != null) {
                                    Bundle bundle = new Bundle();
                                    bundle.putString("gift_show_from", "exchange_panel");
                                    iGiftService.openGiftDialog((IBaseUser) null, bundle);
                                }
                            }

                            @Override // X.InterfaceC21185817oj
                            public final void LIZ(Throwable th) {
                                int errorCode;
                                ALogger.i("GiftTransaction", "ExchangeDiamondPlugin: onExchangeError");
                                if (th != null) {
                                    if ((th instanceof ApiServerException) && ((errorCode = ((ApiException) th).getErrorCode()) == IAutoExchangeService.ExchangeRiskCode.ExchangeCodeNameCard.getValue() || errorCode == IAutoExchangeService.ExchangeRiskCode.ExchangeCodeRealName.getValue() || errorCode == IAutoExchangeService.ExchangeRiskCode.HotsoonExchangeExceeding.getValue())) {
                                        return;
                                    }
                                    info.LJIIIZ(new C1644910snW(ExchangeDiamondPluginCustomResultCode.ExchangeFailed));
                                    nextPlugin.invoke(response);
                                }
                            }

                            @Override // X.InterfaceC21185817oj
                            public final void LIZLLL(final InterfaceC1645410soK interfaceC1645410soK) {
                                nextPlugin.invoke(C1644980snd.LIZJ);
                                ALogger.i("GiftTransaction", "ExchangeDiamondPlugin: exchange success");
                                info.LIZJ(new InterfaceC1644880snT() { // from class: X.0soI
                                    @Override // X.InterfaceC1644880snT
                                    public final Map<String, String> LIZ() {
                                        return MapsKt__MapsKt.emptyMap();
                                    }

                                    @Override // X.InterfaceC1644880snT
                                    public final void LIZIZ(InterfaceC1645360soF info2, AbstractC1644790snK curResponse) {
                                        Intrinsics.checkNotNullParameter(info2, "info");
                                        Intrinsics.checkNotNullParameter(curResponse, "curResponse");
                                        if (curResponse instanceof C1644920snX) {
                                            ALogger.i("GiftTransaction", "ExchangeDiamondPlugin: send gift success");
                                            InterfaceC1645410soK interfaceC1645410soK2 = interfaceC1645410soK;
                                            if (interfaceC1645410soK2 != null) {
                                                interfaceC1645410soK2.LIZ(info2.LJFF().LIZ);
                                            }
                                        }
                                    }
                                });
                                info.LJII(1);
                                info.finish();
                            }
                        };
                        Activity topActivity = ((InterfaceC20992016yZ) C658270Pl8.LIZ(InterfaceC20992016yZ.class)).getTopActivity();
                        if (topActivity != null) {
                            interfaceC21162017kt.LIZ(new C21170117mC(topActivity, ExchangeType.EXCHANGE_TYPE_GIFT, diamondCount, interfaceC21185817oj, iLiteGiftProtocol.getImage(), linkedHashMap, Long.valueOf(iLiteGiftProtocol.getId())));
                        } else {
                            interfaceC21185817oj.LIZJ();
                        }
                        return C1644970snc.LIZIZ;
                    }
                }
                return response;
            }
        });
        arrayList2.add(new AbstractC1645050snk() { // from class: X.0snz
            /* JADX WARN: Removed duplicated region for block: B:79:0x01ca  */
            @Override // X.AbstractC1645050snk, X.InterfaceC1644740snF
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.AbstractC1644790snK LIZ(X.InterfaceC1645360soF r35, X.AbstractC1644790snK r36, java.util.List<? extends X.InterfaceC1644880snT> r37, kotlin.jvm.functions.Function1<? super X.AbstractC1644790snK, kotlin.Unit> r38) {
                /*
                    Method dump skipped, instructions count: 477
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1645200snz.LIZ(X.0soF, X.0snK, java.util.List, kotlin.jvm.functions.Function1):X.0snK");
            }
        });
        arrayList2.add(new AbstractC1645050snk() { // from class: X.0snp
            @Override // X.AbstractC1645050snk, X.InterfaceC1644740snF
            public final AbstractC1644790snK LIZ(InterfaceC1645360soF info, AbstractC1644790snK response, List<? extends InterfaceC1644880snT> listener, Function1<? super AbstractC1644790snK, Unit> nextPlugin) {
                Context context;
                Intrinsics.checkNotNullParameter(info, "info");
                Intrinsics.checkNotNullParameter(response, "response");
                Intrinsics.checkNotNullParameter(listener, "listener");
                Intrinsics.checkNotNullParameter(nextPlugin, "nextPlugin");
                if (response instanceof C1644780snJ) {
                    C1644780snJ c1644780snJ = (C1644780snJ) response;
                    if (c1644780snJ.LIZLLL.getErrorCode() == 90501) {
                        C1648000ssV.LIZJ(info.LJFF().LIZLLL());
                        InterfaceC1641350shm interfaceC1641350shmLIZJ = C1644670sn8.LIZJ(false);
                        if (interfaceC1641350shmLIZJ != null && (context = interfaceC1641350shmLIZJ.getContext()) != null) {
                            C1649570sv2 c1649570sv2Uv = ((InterfaceC1644390smg) C658270Pl8.LIZ(InterfaceC1644390smg.class)).Uv(0, context);
                            c1649570sv2Uv.LIZJ(true);
                            c1649570sv2Uv.LJII();
                            c1649570sv2Uv.LIZ(0, R.string.__res_0x7f119f43, new DialogInterface.OnClickListener() { // from class: X.0snt
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i) {
                                    dialogInterface.dismiss();
                                }
                            });
                            c1649570sv2Uv.LJIIIZ();
                        }
                        return new C1644780snJ(c1644780snJ.LIZLLL, true, c1644780snJ.LIZJ);
                    }
                }
                return response;
            }
        });
        arrayList2.add(new AbstractC1645050snk() { // from class: X.0so6
            @Override // X.AbstractC1645050snk, X.InterfaceC1644740snF
            public final AbstractC1644790snK LIZ(InterfaceC1645360soF info, AbstractC1644790snK response, List<? extends InterfaceC1644880snT> listener, Function1<? super AbstractC1644790snK, Unit> nextPlugin) {
                FansClubEntranceParams.Page page;
                String anchorId;
                String string;
                InterfaceC957220auL interfaceC957220auLSD;
                Intrinsics.checkNotNullParameter(info, "info");
                Intrinsics.checkNotNullParameter(response, "response");
                Intrinsics.checkNotNullParameter(listener, "listener");
                Intrinsics.checkNotNullParameter(nextPlugin, "nextPlugin");
                if (response instanceof C1644780snJ) {
                    C1644780snJ c1644780snJ = (C1644780snJ) response;
                    if (c1644780snJ.LIZLLL.getErrorCode() == 43011 && ((Boolean) C1646470sq2.LJFF.getValue(null, C1646470sq2.LIZ[4])).booleanValue() && !C1641980sin.LJII()) {
                        IRoom iRoom = info.LJFF().LJJIIZI;
                        if (C1646450sq0.LIZJ()) {
                            page = FansClubEntranceParams.Page.FansClub;
                        } else {
                            page = FansClubEntranceParams.Page.Default;
                        }
                        InterfaceC1614080rzn interfaceC1614080rznLIZJ = C1635900sYz.LIZJ();
                        if (interfaceC1614080rznLIZJ != null && (interfaceC957220auLSD = interfaceC1614080rznLIZJ.SD(new FansClubEntranceParams(page, false, "fans_gift", (String) null, (FansClubEntranceParams.Entrance) null, false, (String) null, 250))) != null) {
                            interfaceC957220auLSD.show();
                        }
                        C21198317qk.LIZ(R.string.__res_0x7f11995b, 0);
                        HashMap map = new HashMap();
                        String str = "0";
                        if (iRoom == null || (anchorId = iRoom.getAnchorId()) == null) {
                            anchorId = "0";
                        }
                        map.put("anchor_id", anchorId);
                        if (iRoom != null && (string = Long.valueOf(iRoom.getId()).toString()) != null) {
                            str = string;
                        }
                        map.put("room_id", str);
                        C1148580fsz c1148580fsz = new C1148580fsz();
                        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
                        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                        ScopeManager.LIZ.getClass();
                        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                        if (objLJFF != null) {
                            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_fans_club_gift_notfan_click", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                            return new C1644780snJ(c1644780snJ.LIZLLL, true, c1644780snJ.LIZJ);
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
                    }
                }
                return response;
            }
        });
        arrayList2.add(new AbstractC1645050snk() { // from class: X.0sp3
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r4v10 */
            /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Object] */
            @Override // X.AbstractC1645050snk, X.InterfaceC1644740snF
            public final AbstractC1644790snK LIZ(InterfaceC1645360soF info, AbstractC1644790snK response, List<? extends InterfaceC1644880snT> listener, Function1<? super AbstractC1644790snK, Unit> nextPlugin) throws Throwable {
                Object objLJFF;
                ArrayList<PluginInfo> arrayListLJFF;
                DIYGiftCardLocalInfo dIYGiftCardLocalInfo;
                Intrinsics.checkNotNullParameter(info, "info");
                Intrinsics.checkNotNullParameter(response, "response");
                Intrinsics.checkNotNullParameter(listener, "listener");
                Intrinsics.checkNotNullParameter(nextPlugin, "nextPlugin");
                if (Lists.isEmpty(info.LJFF().LJIIL)) {
                    return response;
                }
                int i = 0;
                boolean z = false;
                Object objLJFF2 = null;
                Object objLJFF3 = null;
                T t2 = 0;
                if (response instanceof C1644780snJ) {
                    GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
                    if (giftScopeLIZIZ != null) {
                        ScopeManager.LIZ.getClass();
                        objLJFF3 = ScopeManager.LJFF(giftScopeLIZIZ, C1649750svK.class);
                    }
                    C1649750svK c1649750svK = (C1649750svK) objLJFF3;
                    if (c1649750svK != null) {
                        ArrayList<PluginInfo> arrayList3 = info.LJFF().LJIIL;
                        long j = info.LJFF().LIZ;
                        if (((C1644780snJ) response).LIZLLL.getErrorCode() == 4006067) {
                            z = true;
                        }
                        c1649750svK.LIZ(z, arrayList3, j);
                    }
                } else if (response instanceof C1644920snX) {
                    final ArrayList<PluginInfo> arrayList4 = info.LJFF().LJIIL;
                    if (arrayList4 != null) {
                        GiftScope giftScopeLIZIZ2 = C1650630swk.LIZIZ();
                        if (giftScopeLIZIZ2 != null) {
                            ScopeManager.LIZ.getClass();
                            objLJFF = ScopeManager.LJFF(giftScopeLIZIZ2, C1649750svK.class);
                        } else {
                            objLJFF = null;
                        }
                        final C1649750svK c1649750svK2 = (C1649750svK) objLJFF;
                        if (c1649750svK2 != null) {
                            final long j2 = info.LJFF().LIZ;
                            final ArrayList<DIYGiftCardLocalInfo> arrayList5 = c1649750svK2.c.get(String.valueOf(j2));
                            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                            if (arrayList5 != null) {
                                int size = arrayList5.size();
                                while (true) {
                                    if (i >= size) {
                                        break;
                                    }
                                    if (arrayList5 != null && (dIYGiftCardLocalInfo = arrayList5.get(i)) != null) {
                                        arrayListLJFF = C1651930syq.LJFF(dIYGiftCardLocalInfo);
                                    } else {
                                        arrayListLJFF = null;
                                    }
                                    if (C1651930syq.LJI(arrayListLJFF, arrayList4)) {
                                        if (arrayList5 != null) {
                                            t2 = arrayList5.get(i);
                                        }
                                        objectRef.element = t2;
                                    } else {
                                        i++;
                                    }
                                }
                            }
                            if (objectRef.element != 0) {
                                Single.create(new SingleOnSubscribe() { // from class: X.0sp6
                                    @Override // io.reactivex.SingleOnSubscribe
                                    public final void subscribe(SingleEmitter<Boolean> it) {
                                        Intrinsics.checkNotNullParameter(it, "it");
                                        C1649750svK c1649750svK3 = c1649750svK2;
                                        long j3 = j2;
                                        DIYGiftCardLocalInfo dIYGiftCardLocalInfo2 = objectRef.element;
                                        c1649750svK3.getClass();
                                        C1649750svK.LIZJ(j3, dIYGiftCardLocalInfo2, null);
                                        it.onSuccess(Boolean.TRUE);
                                    }
                                }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new LiveEmptyObserver<Boolean>() { // from class: X.0sr4
                                    @Override // com.bytedance.android.livesdk.user.LiveEmptyObserver, io.reactivex.SingleObserver
                                    public final void onSuccess(Object obj) {
                                        ArrayList<DIYGiftCardLocalInfo> arrayList6;
                                        DIYGiftCardLocalInfo dIYGiftCardLocalInfo2;
                                        ((Boolean) obj).booleanValue();
                                        ArrayList<DIYGiftCardLocalInfo> arrayList7 = arrayList5;
                                        if (arrayList7 != null) {
                                            arrayList7.remove(objectRef.element);
                                        }
                                        C1650130svw c1650130svw = c1649750svK2.b;
                                        long j3 = j2;
                                        DIYGiftCardLocalInfo targetCard = objectRef.element;
                                        c1650130svw.getClass();
                                        Intrinsics.checkNotNullParameter(targetCard, "targetCard");
                                        if (c1650130svw.a.get(String.valueOf(j3)) != null && (arrayList6 = c1650130svw.a.get(String.valueOf(j3))) != null) {
                                            int size2 = arrayList6.size();
                                            int i2 = 0;
                                            while (true) {
                                                if (i2 >= size2) {
                                                    break;
                                                }
                                                if (arrayList6 != null && (dIYGiftCardLocalInfo2 = arrayList6.get(i2)) != null && C1647120sr5.LIZ(dIYGiftCardLocalInfo2, targetCard)) {
                                                    if (i2 != -1) {
                                                        if (arrayList6 != null) {
                                                            arrayList6.remove(i2);
                                                            arrayList6.add(0, targetCard);
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                } else {
                                                    i2++;
                                                }
                                            }
                                            if (arrayList6 == null) {
                                                return;
                                            }
                                            arrayList6.add(targetCard);
                                        }
                                    }
                                });
                                c1649750svK2.d.put(String.valueOf(j2), arrayList4);
                                return response;
                            }
                            if (!C1651930syq.LJI(arrayList4, c1649750svK2.d.get(String.valueOf(j2)))) {
                                Single.create(new SingleOnSubscribe() { // from class: X.0sp7
                                    @Override // io.reactivex.SingleOnSubscribe
                                    public final void subscribe(SingleEmitter<Object> it) {
                                        Intrinsics.checkNotNullParameter(it, "it");
                                        C1649750svK c1649750svK3 = c1649750svK2;
                                        long j3 = j2;
                                        ArrayList<PluginInfo> arrayList6 = arrayList4;
                                        c1649750svK3.getClass();
                                        C1649750svK.LIZJ(j3, null, arrayList6);
                                    }
                                }).subscribeOn(Schedulers.io()).subscribe(new LiveEmptyObserver());
                                c1649750svK2.d.put(String.valueOf(j2), arrayList4);
                                return response;
                            }
                        }
                    }
                } else {
                    GiftScope giftScopeLIZIZ3 = C1650630swk.LIZIZ();
                    if (giftScopeLIZIZ3 != null) {
                        ScopeManager.LIZ.getClass();
                        objLJFF2 = ScopeManager.LJFF(giftScopeLIZIZ3, C1649750svK.class);
                    }
                    C1649750svK c1649750svK3 = (C1649750svK) objLJFF2;
                    if (c1649750svK3 != null) {
                        c1649750svK3.LIZ(false, info.LJFF().LJIIL, info.LJFF().LIZ);
                        return response;
                    }
                }
                return response;
            }
        });
        arrayList2.add(new AbstractC1645050snk() { // from class: X.0snq
            @Override // X.AbstractC1645050snk, X.InterfaceC1644740snF
            public final AbstractC1644790snK LIZ(InterfaceC1645360soF info, AbstractC1644790snK response, List<? extends InterfaceC1644880snT> listener, Function1<? super AbstractC1644790snK, Unit> nextPlugin) {
                Object objLJFF;
                Context context;
                Intrinsics.checkNotNullParameter(info, "info");
                Intrinsics.checkNotNullParameter(response, "response");
                Intrinsics.checkNotNullParameter(listener, "listener");
                Intrinsics.checkNotNullParameter(nextPlugin, "nextPlugin");
                if (response instanceof C1644850snQ) {
                    String strLIZJ = info.LJFF().LIZJ();
                    GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
                    if (giftScopeLIZIZ != null) {
                        ScopeManager.LIZ.getClass();
                        objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, C1647180srB.class);
                    } else {
                        objLJFF = null;
                    }
                    C1647180srB c1647180srB = (C1647180srB) objLJFF;
                    if (c1647180srB != null) {
                        c1647180srB.LIZ(strLIZJ, ChangeReceiverSource.Other);
                    }
                    InterfaceC1641350shm interfaceC1641350shmLIZJ = C1644670sn8.LIZJ(false);
                    if (interfaceC1641350shmLIZJ != null && (context = interfaceC1641350shmLIZJ.getContext()) != null) {
                        C1442730nXQ.LIZ(context, ((C1644780snJ) response).LIZLLL);
                    }
                    C1644780snJ c1644780snJ = (C1644780snJ) response;
                    c1644780snJ.getClass();
                    return new C1644780snJ(c1644780snJ.LIZLLL, true, c1644780snJ.LIZJ);
                }
                return response;
            }
        });
        arrayList2.add(new AbstractC1645050snk() { // from class: X.0so4
            @Override // X.AbstractC1645050snk, X.InterfaceC1644740snF
            public final AbstractC1644790snK LIZ(InterfaceC1645360soF info, AbstractC1644790snK response, List<? extends InterfaceC1644880snT> listener, Function1<? super AbstractC1644790snK, Unit> nextPlugin) {
                Intrinsics.checkNotNullParameter(info, "info");
                Intrinsics.checkNotNullParameter(response, "response");
                Intrinsics.checkNotNullParameter(listener, "listener");
                Intrinsics.checkNotNullParameter(nextPlugin, "nextPlugin");
                ReadOnlyProperty readOnlyProperty = C1646420spx.LIZLLL;
                KProperty<?>[] kPropertyArr = C1646420spx.LIZ;
                if (((Boolean) readOnlyProperty.getValue(null, kPropertyArr[2])).booleanValue() && (response instanceof C1644940snZ) && !info.LJFF().LJIILLIIL) {
                    String value = info.LIZIZ().LIZLLL;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("send gift timeout, traceId = ");
                    sb.append(value);
                    C21223317um.LIZJ(4, "GiftSendTimeoutReportPlugin", StringBuilderCache.release(sb), null);
                    C17HY c17hy = C17HY.LIZ;
                    C1643170ski c1643170ski = new C1643170ski();
                    c17hy.getClass();
                    Intrinsics.checkNotNullParameter(value, "value");
                    c1643170ski.LIZ.put("rpc-persist-webcast-trace-id", value);
                    Observable observableO1 = ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).o1(INetworkService.Biz.Revenue, "/webcast/gift/report/", TypesJVMKt.getJavaType(Reflection.typeOf(Unit.class)), Extra.class, c1643170ski.LIZLLL, c1643170ski.LIZ, c1643170ski.LIZIZ, c1643170ski.LIZJ, c1643170ski.LJ, c1643170ski.LJFF, c1643170ski.LJI);
                    C1637570sbg c1637570sbg = RxUtil.LIZ;
                    observableO1.compose(new C945080aal()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS83S1000000_32(value, 4), 217), new AConsumerS119S0100000_32((Function1) new ALambdaS83S1000000_32(value, 5), 217));
                }
                if (((Boolean) C1646420spx.LJ.getValue(null, kPropertyArr[3])).booleanValue() && (response instanceof C1644940snZ) && info.LJFF().LJIILLIIL) {
                    String value2 = info.LIZIZ().LIZLLL;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("send prop timeout, traceId = ");
                    sb2.append(value2);
                    C21223317um.LIZJ(4, "GiftSendTimeoutReportPlugin", StringBuilderCache.release(sb2), null);
                    C17HY c17hy2 = C17HY.LIZ;
                    C1643170ski c1643170ski2 = new C1643170ski();
                    c17hy2.getClass();
                    Intrinsics.checkNotNullParameter(value2, "value");
                    c1643170ski2.LIZ.put("rpc-persist-webcast-trace-id", value2);
                    Observable observableO12 = ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).o1(INetworkService.Biz.Revenue, "/webcast/props/report/", TypesJVMKt.getJavaType(Reflection.typeOf(Unit.class)), Extra.class, c1643170ski2.LIZLLL, c1643170ski2.LIZ, c1643170ski2.LIZIZ, c1643170ski2.LIZJ, c1643170ski2.LJ, c1643170ski2.LJFF, c1643170ski2.LJI);
                    C1637570sbg c1637570sbg2 = RxUtil.LIZ;
                    observableO12.compose(new C945080aal()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS83S1000000_32(value2, 6), 217), new AConsumerS119S0100000_32((Function1) new ALambdaS83S1000000_32(value2, 7), 217));
                }
                return response;
            }
        });
        arrayList2.add(new AbstractC1645050snk() { // from class: X.0sud
            /* JADX WARN: Removed duplicated region for block: B:21:0x006e  */
            /* JADX WARN: Removed duplicated region for block: B:27:0x0086  */
            @Override // X.AbstractC1645050snk, X.InterfaceC1644740snF
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final X.AbstractC1644790snK LIZ(X.InterfaceC1645360soF r17, X.AbstractC1644790snK r18, java.util.List<? extends X.InterfaceC1644880snT> r19, kotlin.jvm.functions.Function1<? super X.AbstractC1644790snK, kotlin.Unit> r20) {
                /*
                    Method dump skipped, instructions count: 622
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1649320sud.LIZ(X.0soF, X.0snK, java.util.List, kotlin.jvm.functions.Function1):X.0snK");
            }
        });
        ArrayList arrayList3 = (ArrayList) giftTransaction.LJIIL;
        arrayList3.add(new AbstractC1645050snk() { // from class: X.0soE
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.AbstractC1645050snk, X.InterfaceC1644740snF
            public final void LIZJ(InterfaceC1645360soF info, ISendGiftResult iSendGiftResult, List<? extends InterfaceC1644880snT> listener, Function1<? super AbstractC1644790snK, Unit> nextPlugin) throws JSONException {
                int diamondCount;
                int multiSendSuccessCount;
                Object objLJFF;
                Object objLJFF2;
                Long lValueOf;
                Integer num;
                Object objLJFF3;
                Long lLJIIJJI;
                String sortExtra;
                IGiftBuffInfo iGiftBuffInfoLJIIIIZZ;
                String sortExtra2;
                Object objLJFF4;
                GiftExtraInfo giftExtraInfoLJIIJ;
                SeriesGiftsInfo seriesGift;
                GiftExtraInfo giftExtraInfoLJIIJ2;
                long jLJIILJJIL;
                boolean z;
                String str;
                Integer numValueOf;
                InterfaceC1162304Zu interfaceC1162304Zu;
                DIYCardSelectType dIYCardSelectType;
                Object objLJFF5;
                Object objLJFF6;
                Map<String, String> map;
                IRoom iRoomK6;
                Object objLJFF7;
                Object objLJFF8;
                int diamondCount2;
                int i;
                int diamondCount3;
                Object objLJFF9;
                long buffGiftId;
                int diamondCount4;
                IGiftBuffInfo iGiftBuffInfoLJIIIIZZ2;
                Intrinsics.checkNotNullParameter(info, "info");
                Intrinsics.checkNotNullParameter(listener, "listener");
                Intrinsics.checkNotNullParameter(nextPlugin, "nextPlugin");
                if (info.LIZIZ().LIZIZ <= 0) {
                    return;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator it = ((ArrayList) listener).iterator();
                while (it.hasNext()) {
                    linkedHashMap.putAll(((InterfaceC1644880snT) it.next()).LIZ());
                }
                Object objLJFF10 = null;
                long j = 0;
                if (info.LIZLLL()) {
                    GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
                    if (giftScopeLIZIZ != null) {
                        ScopeManager.LIZ.getClass();
                        objLJFF7 = ScopeManager.LJFF(giftScopeLIZIZ, GiftDataStorageService.class);
                    } else {
                        objLJFF7 = null;
                    }
                    GiftDataStorageService giftDataStorageService = (GiftDataStorageService) objLJFF7;
                    if (giftDataStorageService != null) {
                        giftDataStorageService.c += info.LIZIZ().LIZIZ;
                    }
                    GiftScope giftScopeLIZIZ2 = C1650630swk.LIZIZ();
                    if (giftScopeLIZIZ2 != null) {
                        ScopeManager.LIZ.getClass();
                        objLJFF8 = ScopeManager.LJFF(giftScopeLIZIZ2, GiftDataStorageService.class);
                    } else {
                        objLJFF8 = null;
                    }
                    GiftDataStorageService giftDataStorageService2 = (GiftDataStorageService) objLJFF8;
                    if (giftDataStorageService2 != null) {
                        if (info.LJFF().LJIIJ > 0) {
                            int i2 = info.LIZIZ().LIZIZ;
                            ILiteGiftProtocol iLiteGiftProtocol = info.LIZIZ().LIZ;
                            if (iLiteGiftProtocol != null) {
                                diamondCount3 = iLiteGiftProtocol.getDiamondCount();
                            } else {
                                diamondCount3 = 0;
                            }
                            int i3 = i2 * diamondCount3;
                            int i4 = info.LIZIZ().LIZIZ;
                            GiftScope giftScopeLIZIZ3 = C1650630swk.LIZIZ();
                            if (giftScopeLIZIZ3 != null) {
                                ScopeManager.LIZ.getClass();
                                objLJFF9 = ScopeManager.LJFF(giftScopeLIZIZ3, GiftExtraRepo.class);
                            } else {
                                objLJFF9 = null;
                            }
                            GiftExtraRepo giftExtraRepo = (GiftExtraRepo) objLJFF9;
                            if (giftExtraRepo != null && (iGiftBuffInfoLJIIIIZZ2 = giftExtraRepo.LJIIIIZZ(info.LJFF().LJIIJ, info.LJFF().LIZ)) != null) {
                                buffGiftId = iGiftBuffInfoLJIIIIZZ2.getBuffGiftId();
                            } else {
                                buffGiftId = 0;
                            }
                            IGift iGiftLJIIIIZZ = GiftManagerKt.LJIIIIZZ(buffGiftId, null);
                            if (iGiftLJIIIIZZ != null) {
                                diamondCount4 = iGiftLJIIIIZZ.getDiamondCount();
                            } else {
                                diamondCount4 = 0;
                            }
                            i = i3 + (i4 * diamondCount4);
                        } else {
                            int i5 = info.LIZIZ().LIZIZ;
                            ILiteGiftProtocol iLiteGiftProtocol2 = info.LIZIZ().LIZ;
                            if (iLiteGiftProtocol2 != null) {
                                diamondCount2 = iLiteGiftProtocol2.getDiamondCount();
                            } else {
                                diamondCount2 = 0;
                            }
                            i = i5 * diamondCount2;
                        }
                        giftDataStorageService2.b += i;
                    }
                }
                IGift iGiftLJIIIIZZ2 = GiftManagerKt.LJIIIIZZ(info.LJFF().LIZ, null);
                if (iGiftLJIIIIZZ2 != null) {
                    diamondCount = iGiftLJIIIIZZ2.getDiamondCount();
                } else {
                    diamondCount = 0;
                }
                if (iSendGiftResult != null) {
                    boolean z2 = true;
                    if (info.LJFF().LJIJJ) {
                        multiSendSuccessCount = iSendGiftResult.getMultiSendSuccessCount();
                    } else {
                        multiSendSuccessCount = 1;
                    }
                    ArrayList<PluginInfo> arrayList4 = info.LJFF().LJIIL;
                    GiftScope giftScopeLIZIZ4 = C1650630swk.LIZIZ();
                    if (giftScopeLIZIZ4 != null) {
                        ScopeManager.LIZ.getClass();
                        objLJFF = ScopeManager.LJFF(giftScopeLIZIZ4, GiftExtraRepo.class);
                    } else {
                        objLJFF = null;
                    }
                    GiftExtraRepo giftExtraRepo2 = (GiftExtraRepo) objLJFF;
                    if (giftExtraRepo2 != null && (giftExtraInfoLJIIJ2 = giftExtraRepo2.LJIIJ(iSendGiftResult.getGiftId())) != null && giftExtraInfoLJIIJ2.getDiyGiftToolbarInfo() != null && arrayList4 != null && (!arrayList4.isEmpty())) {
                        ArrayList arrayList5 = new ArrayList();
                        Iterator<PluginInfo> it2 = arrayList4.iterator();
                        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                        while (it2.hasNext()) {
                            PluginInfo next = it2.next();
                            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                            arrayList5.add(Integer.valueOf((int) next.getPluginId()));
                        }
                        GiftScope giftScopeLIZIZ5 = C1650630swk.LIZIZ();
                        if (giftScopeLIZIZ5 != null) {
                            ScopeManager.LIZ.getClass();
                            objLJFF10 = ScopeManager.LJFF(giftScopeLIZIZ5, GiftExtraRepo.class);
                        }
                        GiftExtraRepo giftExtraRepo3 = (GiftExtraRepo) objLJFF10;
                        if (giftExtraRepo3 != null) {
                            jLJIILJJIL = giftExtraRepo3.LJIILJJIL(info.LJFF().LIZ, diamondCount, arrayList4);
                        } else {
                            jLJIILJJIL = 0;
                        }
                        long j2 = jLJIILJJIL - diamondCount;
                        if (j2 >= 0) {
                            j = j2;
                        }
                        long j3 = info.LJFF().LIZ;
                        int i6 = info.LIZIZ().LIZIZ / (info.LJFF().LJIILL * multiSendSuccessCount);
                        int i7 = info.LJFF().LJIILL;
                        if (info.LJFF().LIZIZ == SendGiftSource.JsbPage) {
                            z = true;
                        } else {
                            z = false;
                        }
                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                        InterfaceC1642330sjM interfaceC1642330sjMLJI = C1645650soi.LJI();
                        if (interfaceC1642330sjMLJI != null && (iRoomK6 = interfaceC1642330sjMLJI.k6()) != null) {
                            linkedHashMap2.put("anchor_id", iRoomK6.getAnchorId());
                            linkedHashMap2.put("room_id", String.valueOf(iRoomK6.getRoomId()));
                        }
                        linkedHashMap2.put("user_id", ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUserId());
                        linkedHashMap2.put("gift_id", String.valueOf(j3));
                        linkedHashMap2.put("customize_item", arrayList5.toString());
                        linkedHashMap2.put("customize_price", String.valueOf(j));
                        linkedHashMap2.put("combo_cnt", String.valueOf(i6));
                        linkedHashMap2.put("group_cnt", String.valueOf(i7));
                        linkedHashMap2.put("count", String.valueOf(i6 * i7));
                        linkedHashMap2.put("money", String.valueOf(i6 * j * i7));
                        if (z) {
                            str = "customize_page";
                        } else {
                            str = "gift_tab";
                        }
                        linkedHashMap2.put("click_entrance", str);
                        String str2 = "null";
                        if (!z) {
                            if (!GiftUtilsKt.LJIJJLI()) {
                                if (C1646450sq0.LJII().LIZLLL()) {
                                    GiftScope giftScopeLIZIZ6 = C1650630swk.LIZIZ();
                                    if (giftScopeLIZIZ6 != null) {
                                        ScopeManager.LIZ.getClass();
                                        objLJFF6 = ScopeManager.LJFF(giftScopeLIZIZ6, GiftLogService.class);
                                    } else {
                                        objLJFF6 = null;
                                    }
                                    C1645800sox c1645800sox = (C1645800sox) objLJFF6;
                                    if (c1645800sox != null && (map = c1645800sox.b) != null) {
                                        linkedHashMap2.putAll(map);
                                    }
                                } else {
                                    GiftScope giftScopeLIZIZ7 = C1650630swk.LIZIZ();
                                    if (giftScopeLIZIZ7 != null) {
                                        ScopeManager.LIZ.getClass();
                                        objLJFF5 = ScopeManager.LJFF(giftScopeLIZIZ7, GiftLogService.class);
                                    } else {
                                        objLJFF5 = null;
                                    }
                                    C1645800sox c1645800sox2 = (C1645800sox) objLJFF5;
                                    if (c1645800sox2 != null) {
                                        Object obj = ((LinkedHashMap) c1645800sox2.a).get("diy_card_chosen_type");
                                        if (obj != 0) {
                                            str2 = obj;
                                        }
                                        linkedHashMap2.put("chosen_type", str2);
                                    }
                                }
                            } else {
                                GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
                                if (giftContextLIZIZ != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) giftContextLIZIZ.S.LIZ(giftContextLIZIZ, GiftContext.p2[51])) != null && (dIYCardSelectType = (DIYCardSelectType) interfaceC1162304Zu.getValue()) != null) {
                                    numValueOf = Integer.valueOf(dIYCardSelectType.ordinal());
                                } else {
                                    numValueOf = null;
                                }
                                linkedHashMap2.put("chosen_type", String.valueOf(numValueOf));
                            }
                        } else {
                            linkedHashMap2.put("chosen_type", "null");
                        }
                        C1148580fsz c1148580fsz = new C1148580fsz();
                        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap2);
                        C20936016pX c20936016pX = new C20936016pX();
                        c20936016pX.LIZIZ(LogCommon.ROOM);
                        c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
                        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
                        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                        ScopeManager.LIZ.getClass();
                        Object objLJFF11 = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
                        if (objLJFF11 != null) {
                            ((InterfaceC20867216eR) objLJFF11).LLIZLLLIL("send_customize_item", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
                        }
                    }
                    List<SeriesGift> list = info.LJFF().LJJI;
                    String name = info.LJFF().LJJII;
                    if (name == null) {
                        GiftScope giftScopeLIZIZ8 = C1650630swk.LIZIZ();
                        if (giftScopeLIZIZ8 != null) {
                            ScopeManager.LIZ.getClass();
                            objLJFF4 = ScopeManager.LJFF(giftScopeLIZIZ8, GiftExtraRepo.class);
                        } else {
                            objLJFF4 = null;
                        }
                        GiftExtraRepo giftExtraRepo4 = (GiftExtraRepo) objLJFF4;
                        if (giftExtraRepo4 != null && (giftExtraInfoLJIIJ = giftExtraRepo4.LJIIJ(iSendGiftResult.getGiftId())) != null && (seriesGift = giftExtraInfoLJIIJ.getSeriesGift()) != null) {
                            name = seriesGift.getName();
                        } else {
                            name = null;
                        }
                    }
                    if (list == null || !(!list.isEmpty())) {
                        z2 = false;
                    }
                    String str3 = "";
                    if (z2) {
                        for (SeriesGift seriesGift2 : list) {
                            if (seriesGift2.getGiftId() == info.LJFF().LIZ) {
                                sortExtra2 = info.LJFF().LJJJJ;
                            } else {
                                IGift iGiftLJIIIIZZ3 = GiftManagerKt.LJIIIIZZ(seriesGift2.getGiftId(), null);
                                if (iGiftLJIIIIZZ3 == null || (sortExtra2 = iGiftLJIIIIZZ3.getSortExtra()) == null) {
                                    sortExtra2 = "";
                                }
                            }
                            C1645650soi.LJJIZ(info.LJFF(), info.LJFF().LJI(), info.LJFF().LJJIIZI, info.LIZIZ().LIZIZ / (info.LJFF().LJIILL * multiSendSuccessCount), info.LJFF().LJIILL, iSendGiftResult, info.LJFF().LJIIJJI, linkedHashMap, info.LIZIZ().LIZJ, 0, info.LJFF().LJIILIIL, diamondCount, j, info.LJIIIIZZ(), seriesGift2, info.LJFF().LJJIFFI, name, info.LJFF().LJJJI, info.LIZLLL(), sortExtra2, info.LJFF().LJJJJI, info.LJFF().LJJJJLI, info.LJFF().LJJIIZ, 1024);
                        }
                    } else {
                        C1645650soi.LJJIZ(info.LJFF(), info.LJFF().LJI(), info.LJFF().LJJIIZI, info.LIZIZ().LIZIZ / (info.LJFF().LJIILL * multiSendSuccessCount), info.LJFF().LJIILL, iSendGiftResult, info.LJFF().LJIIJJI, linkedHashMap, info.LIZIZ().LIZJ, 0, info.LJFF().LJIILIIL, diamondCount, j, info.LJIIIIZZ(), null, info.LJFF().LJJIFFI, name, info.LJFF().LJJJI, info.LIZLLL(), info.LJFF().LJJJJ, info.LJFF().LJJJJI, info.LJFF().LJJJJLI, info.LJFF().LJJIIZ, 33792);
                    }
                    GiftScope giftScopeLIZIZ9 = C1650630swk.LIZIZ();
                    if (giftScopeLIZIZ9 != null) {
                        ScopeManager.LIZ.getClass();
                        objLJFF2 = ScopeManager.LJFF(giftScopeLIZIZ9, GiftExtraRepo.class);
                    } else {
                        objLJFF2 = null;
                    }
                    GiftExtraRepo giftExtraRepo5 = (GiftExtraRepo) objLJFF2;
                    if (giftExtraRepo5 != null && (iGiftBuffInfoLJIIIIZZ = giftExtraRepo5.LJIIIIZZ(info.LJFF().LJIIJ, info.LJFF().LIZ)) != null) {
                        lValueOf = Long.valueOf(iGiftBuffInfoLJIIIIZZ.getBuffGiftId());
                    } else {
                        lValueOf = null;
                    }
                    if (info.LJFF().LJIIJ > 0 && lValueOf != null) {
                        num = null;
                        IGift iGiftLJIIIIZZ4 = GiftManagerKt.LJIIIIZZ(lValueOf.longValue(), null);
                        if (iGiftLJIIIIZZ4 != null && (sortExtra = iGiftLJIIIIZZ4.getSortExtra()) != null) {
                            str3 = sortExtra;
                        }
                        C1645650soi.LJJIZ(C1645340soD.LIZIZ(info.LJFF(), lValueOf.longValue(), null, null, null, null, 0L, 0, null, -1026, 262143), info.LJFF().LJI(), info.LJFF().LJJIIZI, info.LIZIZ().LIZIZ / info.LJFF().LJIILL, info.LJFF().LJIILL, iSendGiftResult, "gift_panel", linkedHashMap, info.LIZIZ().LIZJ, info.LJFF().LJIIJ, false, 0, 0L, info.LJIIIIZZ(), null, null, null, info.LJFF().LJJJI, info.LIZLLL(), str3, info.LJFF().LJJJJI, info.LJFF().LJJJJLI, info.LJFF().LJJIIZ, 243712);
                    } else {
                        num = null;
                    }
                    GiftScope giftScopeLIZIZ10 = C1650630swk.LIZIZ();
                    if (giftScopeLIZIZ10 != null) {
                        ScopeManager.LIZ.getClass();
                        objLJFF3 = ScopeManager.LJFF(giftScopeLIZIZ10, GiftExtraRepo.class);
                    } else {
                        objLJFF3 = num;
                    }
                    GiftExtraRepo giftExtraRepo6 = (GiftExtraRepo) objLJFF3;
                    if (giftExtraRepo6 != null && (lLJIIJJI = giftExtraRepo6.LJIIJJI(info.LJFF().LIZ)) != null) {
                        C1645340soD c1645340soDLIZIZ = C1645340soD.LIZIZ(info.LJFF(), lLJIIJJI.longValue(), null, null, null, null, 0L, 0, null, -1026, 262143);
                        String strLJI = info.LJFF().LJI();
                        IRoom iRoom = info.LJFF().LJJIIZI;
                        long j4 = info.LIZIZ().LIZIZ / (info.LJFF().LJIILL * multiSendSuccessCount);
                        long j5 = info.LJFF().LJIILL;
                        String str4 = info.LJFF().LJIIJJI;
                        DataCenter dataCenter = info.LIZIZ().LIZJ;
                        boolean zLJIIIIZZ = info.LJIIIIZZ();
                        boolean zLIZLLL = info.LIZLLL();
                        String str5 = info.LJFF().LJJJI;
                        IGift iGiftLJIIIIZZ5 = GiftManagerKt.LJIIIIZZ(lLJIIJJI.longValue(), num);
                        Comparable sortExtra3 = num;
                        if (iGiftLJIIIIZZ5 != null) {
                            sortExtra3 = iGiftLJIIIIZZ5.getSortExtra();
                        }
                        C1645650soi.LJJIZ(c1645340soDLIZIZ, strLJI, iRoom, j4, j5, iSendGiftResult, str4, linkedHashMap, dataCenter, 0, false, 0, 0L, zLJIIIIZZ, null, null, null, str5, zLIZLLL, sortExtra3, info.LJFF().LJJJJI, info.LJFF().LJJJJLI, info.LJFF().LJJIIZ, 244736);
                    }
                }
            }
        });
        arrayList3.add(new AbstractC1645050snk() { // from class: X.0sno
            @Override // X.AbstractC1645050snk, X.InterfaceC1644740snF
            public final void LIZJ(InterfaceC1645360soF info, ISendGiftResult iSendGiftResult, List<? extends InterfaceC1644880snT> listener, Function1<? super AbstractC1644790snK, Unit> nextPlugin) {
                Intrinsics.checkNotNullParameter(info, "info");
                Intrinsics.checkNotNullParameter(listener, "listener");
                Intrinsics.checkNotNullParameter(nextPlugin, "nextPlugin");
                super.LIZJ(info, iSendGiftResult, listener, nextPlugin);
                if (info.LIZIZ().LIZIZ > 0) {
                    ((InterfaceC926200a6J) C658270Pl8.LIZ(InterfaceC926200a6J.class)).Gv();
                }
            }
        });
        arrayList3.add(new AbstractC1645050snk() { // from class: X.0snm
            @Override // X.AbstractC1645050snk, X.InterfaceC1644740snF
            public final void LIZJ(InterfaceC1645360soF info, ISendGiftResult iSendGiftResult, List<? extends InterfaceC1644880snT> listener, Function1<? super AbstractC1644790snK, Unit> nextPlugin) throws Throwable {
                Object objLJFF;
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(info, "info");
                Intrinsics.checkNotNullParameter(listener, "listener");
                Intrinsics.checkNotNullParameter(nextPlugin, "nextPlugin");
                Object objLJFF2 = null;
                if (iSendGiftResult != null) {
                    GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
                    if (giftScopeLIZIZ != null) {
                        ScopeManager.LIZ.getClass();
                        objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, GiftDataStorageService.class);
                    } else {
                        objLJFF = null;
                    }
                    GiftDataStorageService giftDataStorageService = (GiftDataStorageService) objLJFF;
                    if (giftDataStorageService != null) {
                        long repeatCount = iSendGiftResult.getRepeatCount();
                        IGift gift = iSendGiftResult.getGift();
                        if (gift != null && (numValueOf = Integer.valueOf(gift.getType())) != null && (numValueOf.intValue() == 2 || numValueOf.intValue() == 13)) {
                            giftDataStorageService.f += repeatCount;
                        }
                    }
                }
                if (info.LIZIZ().LIZIZ > 0) {
                    GiftScope giftScopeLIZIZ2 = C1650630swk.LIZIZ();
                    if (giftScopeLIZIZ2 != null) {
                        ScopeManager.LIZ.getClass();
                        objLJFF2 = ScopeManager.LJFF(giftScopeLIZIZ2, SendGiftRelationService.class);
                    }
                    SendGiftRelationService sendGiftRelationService = (SendGiftRelationService) objLJFF2;
                    if (sendGiftRelationService != null) {
                        sendGiftRelationService.LJIIIZ(info.LJFF().LJI(), info.LJFF().LIZIZ);
                    }
                }
            }
        });
        arrayList3.add(new AbstractC1645050snk() { // from class: X.0snv
            @Override // X.AbstractC1645050snk, X.InterfaceC1644740snF
            public final void LIZJ(InterfaceC1645360soF info, ISendGiftResult iSendGiftResult, List<? extends InterfaceC1644880snT> listener, Function1<? super AbstractC1644790snK, Unit> nextPlugin) {
                Object objLJFF;
                Intrinsics.checkNotNullParameter(info, "info");
                Intrinsics.checkNotNullParameter(listener, "listener");
                Intrinsics.checkNotNullParameter(nextPlugin, "nextPlugin");
                if (!((C1645170snw) C1646440spz.LJLIIIL.getValue(null, C1646440spz.LIZ[76])).LIZ()) {
                    return;
                }
                IGift iGiftLJIIIIZZ = GiftManagerKt.LJIIIIZZ(info.LJFF().LIZ, null);
                if (iGiftLJIIIIZZ != null && !C1649690svE.LIZ(iGiftLJIIIIZZ) && (iGiftLJIIIIZZ.getReqExtraType() & 8) == 8) {
                    GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
                    if (giftScopeLIZIZ != null) {
                        ScopeManager.LIZ.getClass();
                        objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, InterfaceC1645180snx.class);
                    } else {
                        objLJFF = null;
                    }
                    InterfaceC1645180snx interfaceC1645180snx = (InterfaceC1645180snx) objLJFF;
                    if (interfaceC1645180snx != null) {
                        interfaceC1645180snx.LIZ(((C1645170snw) r5.getValue(null, r9[76])).LIZIZ(), CollectionsKt__CollectionsJVMKt.listOf(Long.valueOf(info.LJFF().LIZ)));
                    }
                }
                super.LIZJ(info, iSendGiftResult, listener, nextPlugin);
            }
        });
        giftTransaction.LJIIL();
    }

    public final Observable<ExtraResponse<ISendGiftResult, ? extends Extra>> LJII(C1645340soD giftParams, int i) throws JSONException {
        Intrinsics.checkNotNullParameter(giftParams, "giftParams");
        GiftTransaction giftTransactionLIZJ = LIZJ(C1645340soD.LIZIZ(giftParams, 0L, null, SendGiftStrategy.ONLY_SEND_ONCE, null, null, 0L, 0, null, -16385, 262143));
        giftTransactionLIZJ.LJII(i);
        Observable<ExtraResponse<ISendGiftResult, ? extends Extra>> observableDoOnSubscribe = giftTransactionLIZJ.LIZ().doOnSubscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32((InterfaceC1645360soF) giftTransactionLIZJ, 425), 232));
        Intrinsics.checkNotNullExpressionValue(observableDoOnSubscribe, "doOnSubscribe(...)");
        return observableDoOnSubscribe;
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x02cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.C1645340soD LIZ(X.C1645340soD r28, com.bytedance.android.livesdkapi.depend.model.live.IRoom r29) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 839
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.core.scope.service.SendGiftService.LIZ(X.0soD, com.bytedance.android.livesdkapi.depend.model.live.IRoom):X.0soD");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0082  */
    @Override // X.InterfaceC21223517uo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.reactivex.Observable<com.bytedance.android.livesdk.gift.model.ISendGiftResult> S20(java.lang.String r68, X.C1645130sns r69, int r70) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 388
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.core.scope.service.SendGiftService.S20(java.lang.String, X.0sns, int):io.reactivex.Observable");
    }

    public SendGiftService(GiftScope scope, DataCenter dataCenter, C1647440srb receiverService, InterfaceC1642330sjM roomDataService, GiftReceiverRepoService giftReceiverRepoService) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(receiverService, "receiverService");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(giftReceiverRepoService, "giftReceiverRepoService");
        this.a = scope;
        this.b = dataCenter;
        this.c = receiverService;
        this.d = roomDataService;
        this.e = giftReceiverRepoService;
        this.f = new HashMap();
        this.g = new ArrayList();
        this.h = ((Boolean) C1646440spz.LJJJLZIJ.getValue(null, C1646440spz.LIZ[54])).booleanValue();
        this.k = 1;
    }
}
