package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.service.RelationService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10a1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19311010a1 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Aweme aweme) {
        if (aweme != null && aweme.getMobParams() != null && !TextUtils.isEmpty(aweme.getMobParams().get("gd_label")) && TextUtils.equals(aweme.getMobParams().get("is_outer_push"), ProfileManager.VERSION)) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ(C19348710g6 userProfileData) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(userProfileData, "userProfileData");
        if ((userProfileData.LJJJJL == 1 && userProfileData.LJJJJLL == 0 && !Intrinsics.areEqual(userProfileData.LJI, "recently_removed_follow_card")) || TextUtils.equals(userProfileData.LJI, "follow_card_push") || TextUtils.equals(userProfileData.LJI, "follow_card_push_publish") || TextUtils.equals(userProfileData.LJI, "homepage_familiar") || RelationService.INSTANCE.isRecUserBigCard(userProfileData.LIZIZ) || (((aweme = userProfileData.LIZIZ) != null && aweme.isFamiliar()) || LIZ(aweme) || (C381700Er7.LIZIZ.LJIIJ(userProfileData.LJJIIZI) && !Intrinsics.areEqual(userProfileData.LJI, "recently_removed_follow_card")))) {
            return true;
        }
        return false;
    }
}
