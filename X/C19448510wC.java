package X;

import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.RelationLabelUser;
import com.ss.ugc.aweme.FriendRecommendLabelUserStruct;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.10wC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19448510wC {
    public static final boolean LIZ(FriendRecommendLabelUserStruct friendRecommendLabelUserStruct) {
        Intrinsics.checkNotNullParameter(friendRecommendLabelUserStruct, "<this>");
        boolean zLIZ = C19447010vx.LIZ();
        boolean zLIZ2 = C019T.LIZ();
        String str = friendRecommendLabelUserStruct.recommendPostscript;
        if (str == null || str.length() == 0) {
            str = "";
        }
        if (!LIZIZ(friendRecommendLabelUserStruct)) {
            if ((!StringsKt__StringsKt.isBlank(str)) && zLIZ2 && zLIZ) {
                return true;
            }
            return false;
        }
        return zLIZ;
    }

    public static final boolean LIZIZ(FriendRecommendLabelUserStruct friendRecommendLabelUserStruct) {
        String string;
        Intrinsics.checkNotNullParameter(friendRecommendLabelUserStruct, "<this>");
        RelationLabelUser relationLabelUser = friendRecommendLabelUserStruct.user;
        if (relationLabelUser != null) {
            string = Long.valueOf(relationLabelUser.getUid()).toString();
        } else {
            string = null;
        }
        return Intrinsics.areEqual(string, AccountProxyService.get().userService().getCurUserId());
    }
}
