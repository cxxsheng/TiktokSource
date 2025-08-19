package X;

import com.ss.android.ugc.aweme.privacy.model.UserSelectSceneConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04sF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1276004sF {
    public static final boolean LIZ(UserSelectSceneConfig userSelectSceneConfig) {
        String str;
        String str2 = null;
        if (userSelectSceneConfig != null) {
            str = userSelectSceneConfig.LIZ;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, "close_friends_select_dialog")) {
            if (userSelectSceneConfig != null) {
                str2 = userSelectSceneConfig.LIZ;
            }
            if (!Intrinsics.areEqual(str2, "invite_friends_select_dialog")) {
                return true;
            }
            return false;
        }
        return false;
    }
}
