package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.gift.GiftType;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol;
import com.bytedance.android.livesdk.gift.model.SeriesPlayGiftData;
import com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt;
import com.bytedance.android.livesdk.gift.platform.core.utils.GiftUtilsKt;
import com.bytedance.android.livesdk.message.model.IAssetEffectUtilMessage;
import com.bytedance.android.livesdk.message.model.IAssetMessage;
import com.bytedance.android.livesdk.message.model.IGiftMessage;
import com.bytedance.android.livesdk.message.model.ILightGiftMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sdf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1638800sdf {
    public static final /* synthetic */ int LIZJ = 0;
    public IBaseUser LIZ;
    public final C1638550sdG LIZIZ = new C1638550sdG();

    public static ILiteGiftProtocol LIZIZ(IGiftMessage msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        IGift iGiftLJI = GiftUtilsKt.LJI(msg);
        if (iGiftLJI == null) {
            return (ILiteGiftProtocol) ((FlexModel) C21248617yr.LIZLLL(IGift.class));
        }
        return iGiftLJI;
    }

    public final NormalGiftMessage LIZ(InterfaceC1638630sdO interfaceC1638630sdO) {
        C1638530sdE c1638530sdE;
        C1638530sdE c1638530sdE2;
        long id = 0;
        Integer numValueOf = null;
        if (interfaceC1638630sdO instanceof IGiftMessage) {
            IGiftMessage iGiftMessage = (IGiftMessage) interfaceC1638630sdO;
            IGift iGiftLJI = GiftUtilsKt.LJI(iGiftMessage);
            if (iGiftLJI != null) {
                numValueOf = Integer.valueOf(iGiftLJI.getType());
            }
            GiftType giftTypeLJIJ = GiftManagerKt.LJIJ(numValueOf);
            List<SeriesPlayGiftData> seriesGiftData = iGiftMessage.getSeriesGiftData();
            if (seriesGiftData != null) {
                seriesGiftData.isEmpty();
            }
            boolean z = false;
            if (giftTypeLJIJ != GiftType.MIDDLE_GIFT && giftTypeLJIJ != GiftType.SPECIAL_GIFT && giftTypeLJIJ != GiftType.STICKER_GIFT && giftTypeLJIJ != GiftType.INTERACT_GIFT && giftTypeLJIJ != GiftType.UNKNOWN && (giftTypeLJIJ != GiftType.MULTI_INTERACT || (iGiftMessage.getForceDisplayEffects() & 2) == 0)) {
                z = true;
            }
            return this.LIZIZ.LIZ(iGiftMessage, LIZIZ(iGiftMessage), this.LIZ, z);
        }
        if (interfaceC1638630sdO instanceof IAssetMessage) {
            C1638550sdG c1638550sdG = this.LIZIZ;
            IBaseUser iBaseUser = this.LIZ;
            c1638550sdG.getClass();
            return C1638550sdG.LIZIZ((IAssetMessage) interfaceC1638630sdO, iBaseUser);
        }
        if (interfaceC1638630sdO instanceof IAssetEffectUtilMessage) {
            IAssetEffectUtilMessage iAssetEffectUtilMessage = (IAssetEffectUtilMessage) interfaceC1638630sdO;
            this.LIZIZ.getClass();
            if (iAssetEffectUtilMessage.getCommonData() != null) {
                c1638530sdE2 = new C1638530sdE(iAssetEffectUtilMessage.getCommonData().getMessageId(), 0L, false);
            } else {
                c1638530sdE2 = new C1638530sdE(0L, 0L, false);
            }
            c1638530sdE2.f6520t = iAssetEffectUtilMessage;
            return c1638530sdE2;
        }
        if (!(interfaceC1638630sdO instanceof ILightGiftMessage)) {
            return null;
        }
        ILightGiftMessage iLightGiftMessage = (ILightGiftMessage) interfaceC1638630sdO;
        this.LIZIZ.getClass();
        IGift gift = iLightGiftMessage.getGift();
        if (gift != null) {
            id = gift.getId();
        }
        if (iLightGiftMessage.getCommonData() != null) {
            c1638530sdE = new C1638530sdE(iLightGiftMessage.getCommonData().getMessageId(), id, false);
        } else {
            c1638530sdE = new C1638530sdE(0L, id, false);
        }
        c1638530sdE.f6520t = iLightGiftMessage;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (c1638530sdE.LJIIZILJ() == null) {
            return c1638530sdE;
        }
        c1638530sdE.L = jCurrentTimeMillis;
        return c1638530sdE;
    }
}
