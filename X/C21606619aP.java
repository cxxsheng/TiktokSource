package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.profile.format.FormatMyProfileAvatarStatus;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19aP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21606619aP {
    public static final String LIZ(FormatMyProfileAvatarStatus formatMyProfileAvatarStatus) {
        Intrinsics.checkNotNullParameter(formatMyProfileAvatarStatus, "<this>");
        int i = C21606519aO.LIZ[formatMyProfileAvatarStatus.ordinal()];
        if (i != 1 && i != 2) {
            if (i != 3) {
                if (i != 4) {
                    return "";
                }
                return "2";
            }
            return ProfileManager.VERSION;
        }
        return "0";
    }
}
