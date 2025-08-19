package X;

import android.text.TextUtils;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol;
import com.bytedance.android.livesdk.gift.model.SeriesPlayGiftData;
import com.bytedance.android.livesdk.gift.model.SeriesTrayInfo;
import com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage;
import com.bytedance.android.livesdk.message.model.IGiftMessage;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0scP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1638020scP {
    @JvmStatic
    public static final void LIZIZ(NormalGiftMessage normalGiftMessage, InterfaceC1637790sc2 strategy) {
        String idString;
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        if (normalGiftMessage == null || (normalGiftMessage instanceof C1638570sdI)) {
            return;
        }
        IBaseUser iBaseUser = normalGiftMessage.e;
        if (iBaseUser != null) {
            idString = iBaseUser.getIdString();
        } else {
            idString = null;
        }
        if (!TextUtils.equals(idString, ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUserId())) {
            LIZ(normalGiftMessage, strategy);
        }
    }

    @JvmStatic
    public static final void LIZJ(NormalGiftMessage normalGiftMessage, InterfaceC1637790sc2 strategy) {
        String idString;
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        if (normalGiftMessage == null || (normalGiftMessage instanceof C1638570sdI)) {
            return;
        }
        IBaseUser iBaseUser = normalGiftMessage.e;
        if (iBaseUser != null) {
            idString = iBaseUser.getIdString();
        } else {
            idString = null;
        }
        if (TextUtils.equals(idString, ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUserId())) {
            LIZ(normalGiftMessage, strategy);
        }
    }

    @JvmStatic
    public static final void LIZ(NormalGiftMessage normalGiftMessage, InterfaceC1637790sc2 strategy) {
        boolean z;
        IGiftMessage iGiftMessageLJIILLIIL;
        IGift gift;
        String nickName;
        boolean z2;
        String idString;
        boolean zIsForFansClub;
        String name;
        IImageModel staticImage;
        String idString2;
        String nickName2;
        boolean zIsForFansClub2;
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        if (normalGiftMessage == null) {
            return;
        }
        List<SeriesPlayGiftData> list = normalGiftMessage.F;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            long totalMoney = normalGiftMessage.getTotalMoney() * normalGiftMessage.k;
            int iLJII = strategy.LJII(totalMoney);
            long j = normalGiftMessage.f6519m + normalGiftMessage.n;
            long j2 = normalGiftMessage.k;
            List<SeriesPlayGiftData> list2 = normalGiftMessage.F;
            if (list2 != null) {
                for (SeriesPlayGiftData seriesPlayGiftData : list2) {
                    IGift gift2 = seriesPlayGiftData.getGift();
                    if (gift2 != null) {
                        name = gift2.getName();
                    } else {
                        name = null;
                    }
                    SeriesTrayInfo seriesTrayInfo = seriesPlayGiftData.getSeriesTrayInfo();
                    if (seriesTrayInfo != null && (staticImage = seriesTrayInfo.getStaticImage()) != null) {
                        InterfaceC1636030sZC interfaceC1636030sZC = (InterfaceC1636030sZC) C658270Pl8.LIZ(InterfaceC1636030sZC.class);
                        String strLJIJI = normalGiftMessage.LJIJI();
                        Intrinsics.checkNotNullExpressionValue(strLJIJI, "getUniqueKey(...)");
                        IBaseUser iBaseUser = normalGiftMessage.e;
                        if (iBaseUser != null) {
                            idString2 = iBaseUser.getIdString();
                        } else {
                            idString2 = null;
                        }
                        boolean zEquals = TextUtils.equals(idString2, ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUserId());
                        StringBuilder sb = StringBuilderCache.get();
                        IBaseUser iBaseUser2 = normalGiftMessage.e;
                        if (iBaseUser2 != null) {
                            nickName2 = iBaseUser2.getNickName();
                        } else {
                            nickName2 = null;
                        }
                        sb.append(nickName2);
                        sb.append(' ');
                        sb.append(name);
                        String strRelease = StringBuilderCache.release(sb);
                        String strValueOf = String.valueOf(j);
                        boolean z3 = normalGiftMessage instanceof C1638530sdE;
                        ILiteGiftProtocol iLiteGiftProtocol = normalGiftMessage.w;
                        if (iLiteGiftProtocol != null) {
                            zIsForFansClub2 = iLiteGiftProtocol.isForFansClub();
                        } else {
                            zIsForFansClub2 = false;
                        }
                        interfaceC1636030sZC.jm0(strLJIJI, zEquals, staticImage, strRelease, iLJII, j2, strValueOf, z3, zIsForFansClub2, totalMoney);
                    }
                }
                return;
            }
            return;
        }
        long j3 = normalGiftMessage.g * normalGiftMessage.k;
        int iLJII2 = strategy.LJII(j3);
        String string = normalGiftMessage.c;
        if ((string == null || StringsKt__StringsKt.isBlank(string)) && ((iGiftMessageLJIILLIIL = normalGiftMessage.LJIILLIIL()) == null || (gift = iGiftMessageLJIILLIIL.getGift()) == null || (string = gift.getName()) == null || StringsKt__StringsKt.isBlank(string))) {
            string = ((InterfaceC1639050se4) C658270Pl8.LIZ(InterfaceC1639050se4.class)).JW(normalGiftMessage.getTrayDisplayText(), null).toString();
        }
        long j4 = normalGiftMessage.f6519m + normalGiftMessage.n;
        String strValueOf2 = String.valueOf(j4);
        long j5 = normalGiftMessage.k;
        boolean z4 = normalGiftMessage instanceof C1638530sdE;
        if (z4) {
            if (C1638080scV.LIZLLL(normalGiftMessage)) {
                nickName = null;
                int iIntValue = ((Number) C1638650sdQ.LJJIIJZLJL.getValue(null, C1638650sdQ.LIZ[28])).intValue();
                if (iIntValue > 0 && j4 > iIntValue) {
                    strValueOf2 = String.format("%d+", Arrays.copyOf(new Object[]{Integer.valueOf(iIntValue)}, 1));
                    Intrinsics.checkNotNullExpressionValue(strValueOf2, "format(...)");
                }
            } else {
                nickName = null;
                if (!C1638080scV.LIZIZ(normalGiftMessage)) {
                    strValueOf2 = ProfileManager.VERSION;
                }
            }
        } else {
            nickName = null;
            if (!(normalGiftMessage instanceof C1638570sdI) && !(normalGiftMessage instanceof C1638520sdD)) {
                z2 = true;
            } else {
                z2 = false;
            }
            int iLIZIZ = C671250QEm.LIZ().LIZIZ();
            if (z2 && C671250QEm.LIZ().LIZ() && iLIZIZ > 0 && j4 > iLIZIZ) {
                strValueOf2 = String.format("%d+", Arrays.copyOf(new Object[]{Integer.valueOf(iLIZIZ)}, 1));
                Intrinsics.checkNotNullExpressionValue(strValueOf2, "format(...)");
            }
        }
        InterfaceC1636030sZC interfaceC1636030sZC2 = (InterfaceC1636030sZC) C658270Pl8.LIZ(InterfaceC1636030sZC.class);
        String strLJIJI2 = normalGiftMessage.LJIJI();
        Intrinsics.checkNotNullExpressionValue(strLJIJI2, "getUniqueKey(...)");
        IBaseUser iBaseUser3 = normalGiftMessage.e;
        if (iBaseUser3 != null) {
            idString = iBaseUser3.getIdString();
        } else {
            idString = nickName;
        }
        boolean zEquals2 = TextUtils.equals(idString, ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUserId());
        IImageModel iImageModel = normalGiftMessage.o;
        StringBuilder sb2 = new StringBuilder();
        IBaseUser iBaseUser4 = normalGiftMessage.e;
        if (iBaseUser4 != null) {
            nickName = iBaseUser4.getNickName();
        }
        sb2.append(nickName);
        sb2.append(' ');
        sb2.append(string);
        String string2 = sb2.toString();
        ILiteGiftProtocol iLiteGiftProtocol2 = normalGiftMessage.w;
        if (iLiteGiftProtocol2 != null) {
            zIsForFansClub = iLiteGiftProtocol2.isForFansClub();
        } else {
            zIsForFansClub = false;
        }
        interfaceC1636030sZC2.jm0(strLJIJI2, zEquals2, iImageModel, string2, iLJII2, j5, strValueOf2, z4, zIsForFansClub, j3);
        IBaseUser iBaseUser5 = normalGiftMessage.e;
        if (iBaseUser5 != null) {
            iBaseUser5.getNickName();
        }
    }
}
