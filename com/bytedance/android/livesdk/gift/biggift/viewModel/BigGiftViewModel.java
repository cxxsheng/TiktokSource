package com.bytedance.android.livesdk.gift.biggift.viewModel;

import X.C07VH;
import X.C0E5W;
import X.C0QF8;
import X.C0QF9;
import X.C1486800ogV;
import X.C1641370sho;
import X.C1641790siU;
import X.C1644670sn8;
import X.C1644730snE;
import X.C1645340soD;
import X.C1645650soi;
import X.C1646260sph;
import X.C1646400spv;
import X.C1646420spx;
import X.C1647160sr9;
import X.C1648880stv;
import X.C1648910sty;
import X.C1649050suC;
import X.C17G4;
import X.C21198317qk;
import X.C21223317um;
import X.C21230317vu;
import X.C21248617yr;
import X.InterfaceC1162204Zt;
import X.InterfaceC1486810ogW;
import X.InterfaceC1616790s4A;
import X.InterfaceC1645360soF;
import X.InterfaceC1649530suy;
import Y.AConsumerS119S0100000_32;
import android.os.SystemClock;
import com.bytedance.android.annie.param.GsonMap;
import com.bytedance.android.annie.param.UtilsKt;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.gift.configmodel.GiftAfterSendConfig;
import com.bytedance.android.livesdk.gift.model.DIYGiftCardInfo;
import com.bytedance.android.livesdk.gift.model.SubscribeGiftPackInfo;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.repo.GiftExtraRepo;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.model.GiftTransactionReqCount;
import com.bytedance.android.livesdk.gift.platform.core.model.ReceiverType;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.DialogAfterSendService;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.FePageAfterSendService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class BigGiftViewModel implements C07VH {
    public final C1646400spv a;
    public final DialogAfterSendService b;
    public final FePageAfterSendService c;
    public final GiftExtraRepo d;
    public final InterfaceC1649530suy e;
    public InterfaceC1645360soF f;
    public DIYGiftCardInfo g;
    public final NextLiveData<C1648880stv> h;
    public final C1649050suC i;
    public final NextLiveData<Map<String, Object>> j;
    public final CompositeDisposable k;
    public int l;

    @Override // X.C07VH
    public final void onStop() {
        this.k.dispose();
    }

    @Override // X.C07VH
    public final void onStart() {
        RxUtilKt.LIZIZ(this.e.NN().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 274), 179)), this.k);
    }

    public final void LIZJ() {
        InterfaceC1645360soF interfaceC1645360soF;
        C1645340soD c1645340soDLJFF;
        String strValueOf;
        String strValueOf2;
        C1648880stv c1648880stvLIZ = null;
        if (this.h.getValue() != null) {
            C1648880stv value = this.h.getValue();
            Intrinsics.checkNotNull(value);
            if (value.LIZIZ > 1 && (interfaceC1645360soF = this.f) != null && (c1645340soDLJFF = interfaceC1645360soF.LJFF()) != null) {
                if (!c1645340soDLJFF.LJIILLIIL) {
                    strValueOf = String.valueOf(c1645340soDLJFF.LIZ);
                } else {
                    strValueOf = null;
                }
                if (c1645340soDLJFF.LJIILLIIL) {
                    strValueOf2 = String.valueOf(c1645340soDLJFF.LIZ);
                } else {
                    strValueOf2 = null;
                }
                this.e.H01().onNext(new C21230317vu(this.l, strValueOf, strValueOf2, C1647160sr9.LIZ().LIZ()));
            }
        }
        this.l = 0;
        InterfaceC1645360soF interfaceC1645360soF2 = this.f;
        if (interfaceC1645360soF2 != null) {
            interfaceC1645360soF2.finish();
        }
        this.f = null;
        NextLiveData<C1648880stv> nextLiveData = this.h;
        C1648880stv value2 = nextLiveData.getValue();
        if (value2 != null) {
            c1648880stvLIZ = C1648880stv.LIZ(value2, CurrentState.DisMiss, 0, 0, null, 60);
        }
        nextLiveData.setValue(c1648880stvLIZ);
    }

    public final void LIZIZ() {
        C1645340soD c1645340soDLJFF;
        Long lLJIIJJI;
        InterfaceC1616790s4A interfaceC1616790s4A;
        InterfaceC1645360soF interfaceC1645360soF = this.f;
        if (interfaceC1645360soF != null && (c1645340soDLJFF = interfaceC1645360soF.LJFF()) != null && (lLJIIJJI = this.d.LJIIJJI(c1645340soDLJFF.LIZ)) != null) {
            long jLongValue = lLJIIJJI.longValue();
            LIZJ();
            GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
            if (giftContextLIZIZ != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) giftContextLIZIZ.f6537J.LIZ(giftContextLIZIZ, GiftContext.p2[39])) != null) {
                interfaceC1616790s4A.LIZ(new C1646260sph(jLongValue, 0, 1, null, null, null, c1645340soDLJFF.LJIIJJI, c1645340soDLJFF.LJFF(), null, null, false, 0L, 0, null, null, false, null, null, null, null, null, false, false, c1645340soDLJFF.LJJIZ, c1645340soDLJFF.LJJJ, null, false, null, null, null, AFLambdaS365S0000000_12.get$arr$(41), 2097151800));
            }
        }
    }

    public final int LIZLLL(int i, boolean z) {
        C17G4 c17g4LIZLLL;
        IBaseUser owner;
        InterfaceC1162204Zt<IRoom> room;
        IRoom value;
        ReceiverType receiverType;
        List<IBaseUser> list;
        Integer numValueOf;
        int i2;
        int i3;
        C1648910sty c1648910sty;
        C1648910sty c1648910sty2;
        int i4;
        C1644730snE c1644730snELIZIZ;
        long j;
        C1645340soD c1645340soDLJFF;
        long j2;
        C1645340soD c1645340soDLJFF2;
        long j3;
        long j4;
        boolean z2;
        long jLIZLLL;
        String str;
        String strLIZJ;
        String strLJI;
        long jLJ;
        int i5;
        long j5;
        long j6;
        boolean z3;
        long jLIZLLL2;
        String strLJI2;
        long jLJ2;
        int i6;
        C1645340soD c1645340soDLJFF3;
        C1645340soD c1645340soDLJFF4;
        C1645340soD c1645340soDLJFF5;
        C1645340soD c1645340soDLJFF6;
        FePageAfterSendService fePageAfterSendService;
        if (!z && (fePageAfterSendService = this.c) != null && C1646420spx.LIZLLL().LIZ().LIZJ() == GiftAfterSendConfig.FePageConfigType.DURATION_TYPE.getType()) {
            fePageAfterSendService.LIZIZ();
        }
        C1646400spv c1646400spv = this.a;
        InterfaceC1645360soF interfaceC1645360soF = this.f;
        C1648880stv c1648880stvLIZ = null;
        c1648910sty = null;
        C1648910sty c1648910sty3 = null;
        if ((interfaceC1645360soF == null || (c1645340soDLJFF6 = interfaceC1645360soF.LJFF()) == null || (owner = c1645340soDLJFF6.LJFF()) == null) && ((c17g4LIZLLL = C1641370sho.LIZLLL()) == null || (room = c17g4LIZLLL.getRoom()) == null || (value = room.getValue()) == null || (owner = value.getOwner()) == null)) {
            owner = (IBaseUser) C21248617yr.LIZLLL(IBaseUser.class);
        }
        InterfaceC1645360soF interfaceC1645360soF2 = this.f;
        if (interfaceC1645360soF2 != null && (c1645340soDLJFF5 = interfaceC1645360soF2.LJFF()) != null) {
            receiverType = c1645340soDLJFF5.LJIJI;
        } else {
            receiverType = null;
        }
        InterfaceC1645360soF interfaceC1645360soF3 = this.f;
        if (interfaceC1645360soF3 != null && (c1645340soDLJFF4 = interfaceC1645360soF3.LJFF()) != null) {
            list = c1645340soDLJFF4.LJIJJLI;
        } else {
            list = null;
        }
        int iLIZJ = c1646400spv.LIZJ(owner, receiverType, list);
        int i7 = 0;
        if (iLIZJ != 0) {
            InterfaceC1645360soF interfaceC1645360soF4 = this.f;
            if (interfaceC1645360soF4 != null && (c1645340soDLJFF3 = interfaceC1645360soF4.LJFF()) != null) {
                j2 = c1645340soDLJFF3.LIZ;
            } else {
                j2 = 0;
            }
            C1645650soi.LJJJ(iLIZJ, 0, j2);
            InterfaceC1645360soF interfaceC1645360soF5 = this.f;
            if (interfaceC1645360soF5 != null) {
                c1645340soDLJFF2 = interfaceC1645360soF5.LJFF();
            } else {
                c1645340soDLJFF2 = null;
            }
            String idString = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUser().getIdString();
            boolean z4 = C1641790siU.LIZ;
            if (c1645340soDLJFF2 != null) {
                j3 = c1645340soDLJFF2.LIZ;
                j4 = c1645340soDLJFF2.LIZ;
                z2 = c1645340soDLJFF2.LJIILLIIL;
                jLIZLLL = c1645340soDLJFF2.LIZLLL();
            } else {
                j3 = 0;
                j4 = 0;
                z2 = false;
                jLIZLLL = 0;
            }
            String strLIZJ2 = "";
            if (idString == null) {
                str = "";
            } else {
                str = idString;
            }
            if (c1645340soDLJFF2 == null) {
                strLIZJ = "";
                strLJI = "";
                jLJ = 0;
                i5 = 0;
            } else {
                strLIZJ = c1645340soDLJFF2.LIZJ();
                strLJI = c1645340soDLJFF2.LJI();
                jLJ = c1645340soDLJFF2.LJ();
                i5 = c1645340soDLJFF2.LJJIJIIJI;
            }
            C1641790siU.LJIILL(j3, j4, "", iLIZJ, i5, jLIZLLL, z2, str, jLJ, strLIZJ, strLJI);
            if (c1645340soDLJFF2 != null) {
                j5 = c1645340soDLJFF2.LIZ;
                j6 = c1645340soDLJFF2.LIZ;
                z3 = c1645340soDLJFF2.LJIILLIIL;
                jLIZLLL2 = c1645340soDLJFF2.LIZLLL();
            } else {
                j5 = 0;
                j6 = 0;
                z3 = false;
                jLIZLLL2 = 0;
            }
            if (idString == null) {
                idString = "";
            }
            if (c1645340soDLJFF2 == null) {
                strLJI2 = "";
                jLJ2 = 0;
                i6 = 0;
            } else {
                strLIZJ2 = c1645340soDLJFF2.LIZJ();
                strLJI2 = c1645340soDLJFF2.LJI();
                jLJ2 = c1645340soDLJFF2.LJ();
                i6 = c1645340soDLJFF2.LJJIJIIJI;
            }
            C1641790siU.LJIILLIIL(j5, j6, "", iLIZJ, i6, jLIZLLL2, z3, idString, jLJ2, strLIZJ2, strLJI2);
            C21223317um.LIZJ(4, "BigGiftViewModel", "isPreCheckSendGift false", null);
            return GiftTransactionReqCount.TransactionBlock.getValue();
        }
        if (this.f == null) {
            C21223317um.LIZJ(4, "BigGiftViewModel", "giftTransaction is null, send failed", null);
        }
        C1649050suC c1649050suC = this.i;
        c1649050suC.getClass();
        if (((C0QF9) C0QF8.LIZIZ.getValue(null, C0QF8.LIZ[0])).LIZIZ()) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j7 = jElapsedRealtime - 1000;
            while (!c1649050suC.LIZ.isEmpty() && c1649050suC.LIZ.getFirst().longValue() < j7) {
                c1649050suC.LIZ.popFirst();
            }
            c1649050suC.LIZ.addLast(Long.valueOf(jElapsedRealtime));
            if (c1649050suC.LIZ.size() > ((C0QF9) C0QF8.LIZIZ.getValue(null, C0QF8.LIZ[0])).LIZ()) {
                C21198317qk.LIZIZ("连击速度过快，请稍后重试", 0);
                LIZJ();
                InterfaceC1645360soF interfaceC1645360soF6 = this.f;
                if (interfaceC1645360soF6 != null && (c1645340soDLJFF = interfaceC1645360soF6.LJFF()) != null) {
                    j = c1645340soDLJFF.LIZ;
                } else {
                    j = 0;
                }
                C1645650soi.LJJJ(106, 0, j);
                return 106;
            }
        }
        InterfaceC1645360soF interfaceC1645360soF7 = this.f;
        if (interfaceC1645360soF7 != null) {
            numValueOf = Integer.valueOf(interfaceC1645360soF7.LJII(i));
        } else {
            numValueOf = null;
        }
        InterfaceC1645360soF interfaceC1645360soF8 = this.f;
        if (interfaceC1645360soF8 != null && !interfaceC1645360soF8.isDisposed()) {
            NextLiveData<C1648880stv> nextLiveData = this.h;
            C1648880stv value2 = nextLiveData.getValue();
            if (value2 != null) {
                CurrentState currentState = CurrentState.Combo;
                C1648880stv value3 = this.h.getValue();
                if (value3 != null) {
                    i2 = value3.LIZIZ;
                } else {
                    i2 = 0;
                }
                int i8 = i2 + i;
                InterfaceC1645360soF interfaceC1645360soF9 = this.f;
                if (interfaceC1645360soF9 != null && (c1644730snELIZIZ = interfaceC1645360soF9.LIZIZ()) != null) {
                    i3 = c1644730snELIZIZ.LIZIZ;
                } else {
                    i3 = 0;
                }
                C1648880stv value4 = this.h.getValue();
                if (value4 != null && (c1648910sty = value4.LIZLLL) != null) {
                    C1648880stv value5 = this.h.getValue();
                    if (value5 != null && (c1648910sty2 = value5.LIZLLL) != null && c1648910sty2.LIZIZ - 1 > 0) {
                        i7 = i4;
                    }
                    SubscribeGiftPackInfo info = c1648910sty.LIZ;
                    Intrinsics.checkNotNullParameter(info, "info");
                    c1648910sty3 = new C1648910sty(info, i7);
                }
                c1648880stvLIZ = C1648880stv.LIZ(value2, currentState, i8, i3, c1648910sty3, 48);
            }
            nextLiveData.setValue(c1648880stvLIZ);
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return GiftTransactionReqCount.TransactionNull.getValue();
    }

    public static Map LIZ(String str, String str2, IImageModel iImageModel, List list) {
        JsonObject jsonObject;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("time_stamp", Long.valueOf(System.currentTimeMillis()));
        if (iImageModel != null) {
            JsonElement jsonTree = GsonProtectorUtils.toJsonTree(C0E5W.LIZJ, iImageModel);
            GsonMap gsonMapLJIIIIZZ = null;
            if ((jsonTree instanceof JsonObject) && (jsonObject = (JsonObject) jsonTree) != null) {
                gsonMapLJIIIIZZ = UtilsKt.LJIIIIZZ(jsonObject);
            }
            linkedHashMap.put("avatar", gsonMapLJIIIIZZ);
        }
        if (str2 != null) {
            linkedHashMap.put("activity_value", str2);
        }
        if (str != null) {
            linkedHashMap.put("feature_info", str);
        }
        if (list != null) {
            linkedHashMap.put("plugin_ids", GsonProtectorUtils.toJsonTree(GsonHelper.get(), list).toString());
        }
        return linkedHashMap;
    }

    public BigGiftViewModel(C1646400spv giftSendPreCheckService, DialogAfterSendService dialogAfterSendService, FePageAfterSendService fePageAfterSendService, GiftExtraRepo giftExtraRepo, InterfaceC1649530suy carnivalInRoomMessageService) {
        Intrinsics.checkNotNullParameter(giftSendPreCheckService, "giftSendPreCheckService");
        Intrinsics.checkNotNullParameter(dialogAfterSendService, "dialogAfterSendService");
        Intrinsics.checkNotNullParameter(fePageAfterSendService, "fePageAfterSendService");
        Intrinsics.checkNotNullParameter(giftExtraRepo, "giftExtraRepo");
        Intrinsics.checkNotNullParameter(carnivalInRoomMessageService, "carnivalInRoomMessageService");
        this.a = giftSendPreCheckService;
        this.b = dialogAfterSendService;
        this.c = fePageAfterSendService;
        this.d = giftExtraRepo;
        this.e = carnivalInRoomMessageService;
        NextLiveData<C1648880stv> nextLiveData = new NextLiveData<>();
        this.h = nextLiveData;
        this.i = new C1649050suC();
        this.j = new NextLiveData<>();
        this.k = new CompositeDisposable();
        nextLiveData.setValue(new C1648880stv(CurrentState.Init, 0, 0, null, null, null));
    }
}
