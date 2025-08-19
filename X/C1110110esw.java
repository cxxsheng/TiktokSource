package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@ABKey("no_popup_for_new_user_in24h")
/* renamed from: X.0esw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1110110esw {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"UpLoadBindDialogColdBootRegistry", "LoginAndContactGuideRegistry", "RecommendUserDialogRegistryForColdBoot", "ProfileAvatarEditFeedBubbleRegistry", "ShowAutoPlayPromptRegistry", "RecallPersonalRecommendDialogRegistry"});
    public static final List<String> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"LoginAndContactGuideRegistry", "ProfileAvatarEditFeedBubbleRegistry", "ShowAutoPlayPromptRegistry"});

    @JvmStatic
    public static final boolean LIZ(String popupStrategyId) {
        Intrinsics.checkNotNullParameter(popupStrategyId, "popupStrategyId");
        int intValue = ABManager.getInstance().getIntValue(true, "no_popup_for_new_user_in24h", 31744, 0);
        if (intValue != 1) {
            if (intValue != 2) {
                return false;
            }
            return LIZIZ.contains(popupStrategyId);
        }
        return LIZ.contains(popupStrategyId);
    }
}
