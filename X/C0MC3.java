package X;

import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.feed.model.FavoritesFolderInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MC3, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MC3 {
    public static final boolean LIZ(FavoritesFolderInfo favoritesFolderInfo) {
        Intrinsics.checkNotNullParameter(favoritesFolderInfo, "<this>");
        if (favoritesFolderInfo.getFilterReason() == 1 || favoritesFolderInfo.getFilterReason() == 3) {
            return false;
        }
        if (favoritesFolderInfo.getFilterReason() == 0 || PlatformAbility.LIZIZ.getAccount().getCurUserId().equals(String.valueOf(favoritesFolderInfo.getUserId()))) {
            return true;
        }
        return false;
    }
}
