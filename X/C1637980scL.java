package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.gift.model.GiftTrayInfo;
import com.bytedance.android.livesdk.gift.model.GiftTrayInfoKt;
import com.bytedance.android.livesdk.gift.model.TrayPostEffect;
import com.bytedance.android.livesdk.gift.model.TrayPreEffect;
import com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.message.model.IGiftMessage;
import com.bytedance.android.livesdk.revenue.experience.RevExpBizScene;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomCart;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0scL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1637980scL {
    public static final C1637990scM LIZ = (C1637990scM) C1638650sdQ.LJIL.getValue(null, C1638650sdQ.LIZ[21]);

    @JvmStatic
    public static final boolean LIZ() {
        C1611220rvB c1611220rvBNm0;
        InterfaceC1638000scN interfaceC1638000scN = (InterfaceC1638000scN) C658270Pl8.LIZ(InterfaceC1638000scN.class);
        if (interfaceC1638000scN != null && (c1611220rvBNm0 = interfaceC1638000scN.Nm0(RevExpBizScene.DEGRADE_BUSINESS_REVENUE_GIFT_TRAY_ANIMATION)) != null && c1611220rvBNm0.LIZ) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        GiftContext giftContextLIZIZ;
        InterfaceC1162304Zu interfaceC1162304Zu;
        if (!((List) C1638650sdQ.LJIIIIZZ.getValue(null, C1638650sdQ.LIZ[7])).contains(Integer.valueOf(((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).getCurrentScene())) || (giftContextLIZIZ = C1644670sn8.LIZIZ()) == null || (interfaceC1162304Zu = (InterfaceC1162304Zu) giftContextLIZIZ.H0.LIZ(giftContextLIZIZ, GiftContext.p2[60])) == null || !((Boolean) interfaceC1162304Zu.getValue()).booleanValue()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZJ() {
        IRoom room;
        IRoomCart roomCart;
        if (!C1641000shD.LIZ() || (((Number) C1638650sdQ.LJIILL.getValue(null, C1638650sdQ.LIZ[14])).intValue() & 1) != 1) {
            return false;
        }
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM == null || (room = interfaceC1642330sjM.k6()) == null || (roomCart = room.getRoomCart()) == null || roomCart.getShowCartExt() != 1) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LJFF(Integer num) {
        if (CollectionsKt___CollectionsKt.contains((List) C1638650sdQ.LJIJJ.getValue(null, C1638650sdQ.LIZ[19]), num)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final boolean LIZLLL(boolean z) {
        if (!LIZIZ()) {
            ReadOnlyProperty readOnlyProperty = C1638650sdQ.LJIIIZ;
            KProperty<?>[] kPropertyArr = C1638650sdQ.LIZ;
            if (!((Boolean) readOnlyProperty.getValue(null, kPropertyArr[8])).booleanValue()) {
                if (z && ((Boolean) C1638650sdQ.LJIIJ.getValue(null, kPropertyArr[9])).booleanValue()) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean LJ(NormalGiftMessage normalGiftMessage) {
        IGiftMessage iGiftMessageLJIILLIIL;
        GiftTrayInfo trayInfo;
        GiftTrayInfo trayInfo2;
        TrayPostEffect trayPostEffect;
        IImageModel postEffectImg;
        IGiftMessage iGiftMessageLJIILLIIL2;
        GiftTrayInfo trayInfo3;
        TrayPreEffect trayPreEffect;
        IImageModel preEffectImg;
        if (normalGiftMessage == null || (iGiftMessageLJIILLIIL = normalGiftMessage.LJIILLIIL()) == null || (trayInfo = iGiftMessageLJIILLIIL.getTrayInfo()) == null || !trayInfo.getUserHighLayer() || !((Boolean) C1638650sdQ.LJIIJJI.getValue(null, C1638650sdQ.LIZ[10])).booleanValue() || LIZIZ()) {
            return false;
        }
        if (normalGiftMessage != null && (iGiftMessageLJIILLIIL2 = normalGiftMessage.LJIILLIIL()) != null && (trayInfo3 = iGiftMessageLJIILLIIL2.getTrayInfo()) != null && (trayPreEffect = trayInfo3.getTrayPreEffect()) != null && (preEffectImg = trayPreEffect.getPreEffectImg()) != null && preEffectImg.isValid()) {
            return true;
        }
        IGiftMessage iGiftMessageLJIILLIIL3 = normalGiftMessage.LJIILLIIL();
        if (iGiftMessageLJIILLIIL3 != null && (trayInfo2 = iGiftMessageLJIILLIIL3.getTrayInfo()) != null && (trayPostEffect = trayInfo2.getTrayPostEffect()) != null && (postEffectImg = trayPostEffect.getPostEffectImg()) != null && postEffectImg.isValid()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final Integer LJI(NormalGiftMessage normalGiftMessage) {
        int iIntValue;
        int iIntValue2;
        Integer num;
        Integer num2;
        if (normalGiftMessage == null) {
            return 0;
        }
        List list = (List) C1638650sdQ.LJIILJJIL.getValue(null, C1638650sdQ.LIZ[13]);
        int iLJIJ = (int) normalGiftMessage.LJIJ(true);
        if (list != null) {
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C370701Pi c370701Pi = (C370701Pi) obj;
                if (c370701Pi != null) {
                    List<Integer> listLIZ = c370701Pi.LIZ();
                    if (listLIZ != null && (num2 = (Integer) CollectionsKt___CollectionsKt.getOrNull(listLIZ, 0)) != null) {
                        iIntValue = num2.intValue();
                    } else {
                        iIntValue = UserPublishActiveness.INVALID_VALUE;
                    }
                    if (iLJIJ < iIntValue) {
                        continue;
                    } else {
                        List<Integer> listLIZ2 = c370701Pi.LIZ();
                        if (listLIZ2 != null && (num = (Integer) CollectionsKt___CollectionsKt.getOrNull(listLIZ2, 1)) != null) {
                            iIntValue2 = num.intValue();
                        } else {
                            iIntValue2 = Integer.MIN_VALUE;
                        }
                        if (iLJIJ < iIntValue2) {
                            return Integer.valueOf(i);
                        }
                    }
                }
                i = i2;
            }
        }
        return 0;
    }

    @JvmStatic
    public static final IImageModel LJII(NormalGiftMessage normalGiftMessage) {
        int iIntValue;
        int iIntValue2;
        List<String> listEmptyList;
        Integer num;
        Integer num2;
        if (normalGiftMessage == null) {
            return null;
        }
        IImageModel iImageModel = (IImageModel) ((FlexModel) C21248617yr.LIZLLL(IImageModel.class));
        List list = (List) C1638650sdQ.LJIILJJIL.getValue(null, C1638650sdQ.LIZ[13]);
        int iLJIJ = (int) normalGiftMessage.LJIJ(true);
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C370701Pi c370701Pi = (C370701Pi) it.next();
                if (c370701Pi != null) {
                    List<Integer> listLIZ = c370701Pi.LIZ();
                    if (listLIZ != null && (num2 = (Integer) CollectionsKt___CollectionsKt.getOrNull(listLIZ, 0)) != null) {
                        iIntValue = num2.intValue();
                    } else {
                        iIntValue = UserPublishActiveness.INVALID_VALUE;
                    }
                    if (iLJIJ < iIntValue) {
                        continue;
                    } else {
                        List<Integer> listLIZ2 = c370701Pi.LIZ();
                        if (listLIZ2 != null && (num = (Integer) CollectionsKt___CollectionsKt.getOrNull(listLIZ2, 1)) != null) {
                            iIntValue2 = num.intValue();
                        } else {
                            iIntValue2 = Integer.MIN_VALUE;
                        }
                        if (iLJIJ < iIntValue2) {
                            List<String> listLIZIZ = c370701Pi.LIZIZ();
                            if (listLIZIZ == null || (listEmptyList = CollectionsKt__CollectionsJVMKt.shuffled(listLIZIZ)) == null) {
                                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                            }
                            iImageModel.setUrls(listEmptyList);
                            if (iImageModel.isValid()) {
                                return iImageModel;
                            }
                        }
                    }
                }
            }
        }
        return null;
    }

    @JvmStatic
    public static final float LJIIIIZZ(NormalGiftMessage normalGiftMessage) {
        IGiftMessage iGiftMessageLJIILLIIL;
        C2527309oa roomHotInfo;
        Object next;
        List<C370801Pj> listLIZIZ;
        Float realTraySlideRate;
        if (normalGiftMessage != null && (iGiftMessageLJIILLIIL = normalGiftMessage.LJIILLIIL()) != null) {
            C1637990scM c1637990scM = LIZ;
            if (!c1637990scM.LIZ()) {
                GiftTrayInfo trayInfo = iGiftMessageLJIILLIIL.getTrayInfo();
                if (trayInfo == null || (realTraySlideRate = GiftTrayInfoKt.getRealTraySlideRate(trayInfo)) == null) {
                    return 1.0f;
                }
                return realTraySlideRate.floatValue();
            }
            int totalMoney = (int) normalGiftMessage.getTotalMoney();
            int iLIZJ = c1637990scM.LIZJ();
            int i = -1;
            if (iLIZJ == 1) {
                C2527309oa roomHotInfo2 = iGiftMessageLJIILLIIL.getRoomHotInfo();
                if (roomHotInfo2 != null) {
                    i = roomHotInfo2.c;
                }
            } else if (iLIZJ == 2 && (roomHotInfo = iGiftMessageLJIILLIIL.getRoomHotInfo()) != null) {
                i = roomHotInfo.b;
            }
            Iterator<T> it = c1637990scM.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((C659650PnM) next).LIZ() == i) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C659650PnM c659650PnM = (C659650PnM) next;
            if (c659650PnM != null && (listLIZIZ = c659650PnM.LIZIZ()) != null) {
                for (C370801Pj c370801Pj : listLIZIZ) {
                    if (c370801Pj.LIZ().size() == 2) {
                        int iIntValue = c370801Pj.LIZ().get(0).intValue();
                        int iIntValue2 = c370801Pj.LIZ().get(1).intValue();
                        if (iIntValue <= totalMoney && totalMoney < iIntValue2) {
                            return c370801Pj.LIZIZ() / 100.0f;
                        }
                    }
                }
            }
        }
        return 1.0f;
    }
}
