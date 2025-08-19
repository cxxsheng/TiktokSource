package com.bytedance.android.live.recharge;

import X.C1148780ftJ;
import X.C11II;
import X.C1427620n93;
import X.C1486800ogV;
import X.C15979067i;
import X.C17N2;
import X.C17O8;
import X.C17Q1;
import X.C17Q2;
import X.C21146617iP;
import X.C21163017l3;
import X.C21171317mO;
import X.C21180417nr;
import X.InterfaceC1486810ogW;
import X.InterfaceC15980067j;
import X.InterfaceC1642330sjM;
import X.InterfaceC21145717iG;
import X.InterfaceC21145817iH;
import X.InterfaceC21148917im;
import X.InterfaceC21154717ji;
import Y.AConsumerS130S0100000_43;
import Y.AConsumerS194S0000000_43;
import Y.AFunctionS241S0000000_43;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.recharge.model.ExchangeInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public class RechargeCenter implements InterfaceC21148917im {
    public static volatile RechargeCenter sInstance;
    public boolean isFirstEnterRoom = true;
    public final InterfaceC21145817iH userIncomeRepository = C21171317mO.LIZ;
    public InterfaceC21145717iG walletBalanceService;

    @Override // X.InterfaceC21148917im
    public void syncExchangeInfo() {
        this.userIncomeRepository.LIZIZ();
    }

    private boolean userLogin() {
        return ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).isLogin();
    }

    @Override // X.InterfaceC21148917im
    public ExchangeInfo getExchangeInfo() {
        return ((C17O8) this.userIncomeRepository.LIZ().LIZIZ).LIZ();
    }

    public static InterfaceC21148917im getInstance() {
        if (sInstance == null) {
            synchronized (RechargeCenter.class) {
                if (sInstance == null) {
                    sInstance = new RechargeCenter();
                }
            }
        }
        return sInstance;
    }

    private InterfaceC21145717iG getWalletBalanceService() {
        InterfaceC21145717iG interfaceC21145717iG = this.walletBalanceService;
        if (interfaceC21145717iG != null) {
            return interfaceC21145717iG;
        }
        InterfaceC21154717ji interfaceC21154717jiLIZIZ = C21163017l3.LIZIZ();
        Intrinsics.checkNotNullParameter(interfaceC21154717jiLIZIZ, "<this>");
        InterfaceC21145717iG interfaceC21145717iG2 = (InterfaceC21145717iG) interfaceC21154717jiLIZIZ.LJIIIZ(Reflection.getOrCreateKotlinClass(InterfaceC21145717iG.class));
        this.walletBalanceService = interfaceC21145717iG2;
        return interfaceC21145717iG2;
    }

    @Override // X.InterfaceC21148917im
    public long getAvailableDiamonds() {
        if (!userLogin()) {
            return 0L;
        }
        return ((Long) getWalletBalanceService().LIZJ().getValue()).longValue();
    }

    @Override // X.InterfaceC21148917im
    public boolean isSyncWalletInfoSuccess() {
        if (getWalletBalanceService().LJJJJI().LIZIZ != C17Q2.f) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC21148917im
    public Observable<ExchangeInfo> observeExchangeInfo() {
        return C21180417nr.LIZ(this.userIncomeRepository.LIZ(), false).map(new AFunctionS241S0000000_43(1));
    }

    @Override // X.InterfaceC21148917im
    public Observable<Long> observeWallet() {
        return C21180417nr.LIZ(getWalletBalanceService().LIZJ(), false).observeOn(AndroidSchedulers.mainThread());
    }

    @Override // X.InterfaceC21148917im
    public void syncFromEnterRoom() {
        if (!userLogin()) {
            ALogger.e("RechargeCenter", "user not login");
            return;
        }
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM == null) {
            return;
        }
        IRoom room = interfaceC1642330sjM.getRoom();
        if (room.getRoomAuthStatus() != null && room.getRoomAuthStatus().isEnableGift()) {
            if (!((C1427620n93) C21146617iP.LJIIL.getValue(null, C21146617iP.LIZ[11])).LIZ()) {
                if (this.isFirstEnterRoom) {
                    getWalletBalanceService().LJJJJJ(new C11II("enter_room", null)).subscribe(new AConsumerS130S0100000_43(this, 705), new AConsumerS194S0000000_43(3));
                    return;
                }
                return;
            } else {
                if (!isNeedSyncWalletInfo()) {
                    return;
                }
                sync("enter_room");
                return;
            }
        }
        ALogger.e("RechargeCenter", "room auth error");
    }

    private boolean isNeedSyncWalletInfo() {
        int iIntValue = ((Number) C21146617iP.LJ.getValue(null, C21146617iP.LIZ[3])).intValue();
        if (iIntValue == 0) {
            return true;
        }
        String userId = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUser().getUserId();
        if (userId == null || userId.isEmpty()) {
            return false;
        }
        Preference preference = C17N2.LIZLLL;
        KProperty<?>[] kPropertyArr = C17N2.LIZ;
        Map map = (Map) preference.getValue(null, kPropertyArr[2]);
        Long l = (Long) map.get(userId);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (l != null && l.longValue() > 0) {
            if (jCurrentTimeMillis - l.longValue() >= iIntValue * 60 * 1000) {
                map.put(userId, Long.valueOf(jCurrentTimeMillis));
                preference.setValue(null, kPropertyArr[2], map);
                return true;
            }
            C1148780ftJ.LIZIZ("livesdk_wallet_info_request_intercept");
            return false;
        }
        map.put(userId, Long.valueOf(jCurrentTimeMillis));
        preference.setValue(null, kPropertyArr[2], map);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$syncFromEnterRoom$1(C17Q1 c17q1) {
        this.isFirstEnterRoom = false;
    }

    @Override // X.InterfaceC21148917im
    public void setAvailableDiamonds(long j) {
        if (!userLogin()) {
            return;
        }
        getWalletBalanceService().LJJII(j);
    }

    @Override // X.InterfaceC21148917im
    public boolean isDiamondAvailable(long j) {
        if (!userLogin() || getAvailableDiamonds() < j) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC21148917im
    public void sync(String str) {
        if (!userLogin()) {
            return;
        }
        if (str == null) {
            str = "";
        }
        getWalletBalanceService().LJJJJJ(new C11II(str, null)).subscribe();
    }

    @Override // X.InterfaceC21148917im
    public void syncWithExtra(String str, String str2) {
        if (!userLogin()) {
            return;
        }
        if (str == null) {
            str = "";
        }
        getWalletBalanceService().LJJJJJ(new C11II(str, str2)).subscribe();
    }
}
