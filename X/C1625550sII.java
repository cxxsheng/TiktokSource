package X;

import com.bytedance.android.live.messagewindow.business.card.PortraitBottomRightBannerCard;
import com.bytedance.android.live.room.api.messagewindow.identity.CardTypeAndPriority;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sII, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1625550sII implements InterfaceC1625560sIJ<AbstractC1625090sHY> {
    public final PortraitBottomRightBannerCard LIZ;

    public C1625550sII(PortraitBottomRightBannerCard portraitBottomRightBannerCard) {
        this.LIZ = portraitBottomRightBannerCard;
    }

    @Override // X.InterfaceC1625560sIJ
    public final InterfaceC1625660sIT LIZ(InterfaceC1625070sHW us, AbstractC1625090sHY winner) {
        Intrinsics.checkNotNullParameter(us, "us");
        Intrinsics.checkNotNullParameter(winner, "winner");
        if (Intrinsics.areEqual(winner.b, CardTypeAndPriority.AudienceLink.getType())) {
            PortraitBottomRightBannerCard portraitBottomRightBannerCard = this.LIZ;
            if (portraitBottomRightBannerCard != null) {
                portraitBottomRightBannerCard.LJJJ();
            }
            return C1625650sIS.LIZ;
        }
        return new C1625580sIL() { // from class: X.0sIM
        };
    }

    @Override // X.InterfaceC1625560sIJ
    public final InterfaceC1625570sIK LIZIZ(AbstractC1625090sHY us, InterfaceC1625070sHW interfaceC1625070sHW) {
        AbstractC1625090sHY others = (AbstractC1625090sHY) interfaceC1625070sHW;
        Intrinsics.checkNotNullParameter(us, "us");
        Intrinsics.checkNotNullParameter(others, "others");
        if (us.c >= others.c) {
            return C1625620sIP.LIZ;
        }
        if (Intrinsics.areEqual(others.b, CardTypeAndPriority.AudienceLink.getType())) {
            PortraitBottomRightBannerCard portraitBottomRightBannerCard = this.LIZ;
            if (portraitBottomRightBannerCard != null) {
                portraitBottomRightBannerCard.LJJJ();
            }
            return C1625630sIQ.LIZ;
        }
        return new C1625600sIN(0);
    }
}
