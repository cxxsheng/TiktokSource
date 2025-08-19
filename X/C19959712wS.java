package X;

import com.ss.android.ugc.aweme.profile.model.User;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12wS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19959712wS {
    public static final void LIZ(C19960012wV c19960012wV, User user, boolean z) {
        float f;
        float f2;
        Intrinsics.checkNotNullParameter(c19960012wV, "<this>");
        Intrinsics.checkNotNullParameter(user, "user");
        if (c19960012wV.LIZJ) {
            return;
        }
        if (z) {
            c19960012wV.LIZJ = true;
        }
        c19960012wV.LJI("aweme_cnt", Integer.valueOf(user.getAwemeCount()), false);
        long totalFavorited = user.totalFavoritedNew;
        if (totalFavorited <= 0) {
            totalFavorited = user.getTotalFavorited();
        }
        c19960012wV.LJI("fav_cnt", Long.valueOf(totalFavorited), false);
        c19960012wV.LJI("follower_cnt", Integer.valueOf(user.getFollowerCount()), false);
        c19960012wV.LJI("following_cnt", Integer.valueOf(user.getFollowingCount()), false);
        c19960012wV.LJI("collect_cnt", Integer.valueOf(user.getCollectCount()), false);
        c19960012wV.LJI("gender", Integer.valueOf(user.getGender()), false);
        float f3 = 1.0f;
        if (C19315810an.LIZIZ(user)) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        c19960012wV.LJI("has_follow", Float.valueOf(f), false);
        if (C19315810an.LJIIJ(user)) {
            f2 = 1.0f;
        } else {
            f2 = 0.0f;
        }
        c19960012wV.LJI("is_follow", Float.valueOf(f2), false);
        if (!user.isFullUser()) {
            f3 = 0.0f;
        }
        c19960012wV.LJI("is_full", Float.valueOf(f3), false);
        c19960012wV.LJI("sp_follow", Integer.valueOf(user.specialFollowStatus), false);
        c19960012wV.LJI("mix_cnt", Integer.valueOf(user.getMixCount()), false);
    }
}
