package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.play.CardPlayStrategy;

@ABKey("groupon_card_play_strategy")
/* renamed from: X.0bxM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C997530bxM {
    public static final CardPlayStrategy LIZ;

    static {
        CardPlayStrategy cardPlayStrategy;
        int intValue = ABManager.getInstance().getIntValue(true, "groupon_card_play_strategy", 31744, 0);
        if (intValue == 1) {
            cardPlayStrategy = CardPlayStrategy.ONLY_LIVE;
        } else if (intValue == 2) {
            cardPlayStrategy = CardPlayStrategy.ONLY_VIDEO;
        } else if (intValue == 3) {
            cardPlayStrategy = CardPlayStrategy.NONE;
        } else {
            cardPlayStrategy = CardPlayStrategy.ALL;
        }
        LIZ = cardPlayStrategy;
    }
}
