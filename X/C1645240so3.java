package X;

import com.bytedance.android.livesdk.gift.model.GiftMsgBoard;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0so3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1645240so3 {
    public static final GiftMsgBoard LIZIZ(IGift iGift) {
        Intrinsics.checkNotNullParameter(iGift, "<this>");
        return iGift.getGiftMsgBoard();
    }

    public static final List LIZJ(IGift iGift) {
        Intrinsics.checkNotNullParameter(iGift, "<this>");
        return iGift.getRequiredAssets();
    }

    public static final boolean LJ(IGift iGift) {
        Intrinsics.checkNotNullParameter(iGift, "<this>");
        return iGift.isFreeDisplay();
    }

    public static final C0AJ7 LIZ(ILiteGiftProtocol iLiteGiftProtocol) {
        IGift iGift;
        Intrinsics.checkNotNullParameter(iLiteGiftProtocol, "<this>");
        if (!(iLiteGiftProtocol instanceof IGift) || (iGift = (IGift) iLiteGiftProtocol) == null) {
            return null;
        }
        return iGift.getComboHint();
    }

    public static final boolean LIZLLL(ILiteGiftProtocol iLiteGiftProtocol) {
        Intrinsics.checkNotNullParameter(iLiteGiftProtocol, "<this>");
        if (iLiteGiftProtocol.getType() != 2 && iLiteGiftProtocol.getType() != 8 && iLiteGiftProtocol.getType() != 4 && iLiteGiftProtocol.getType() != 13) {
            return false;
        }
        return true;
    }
}
