package X;

import com.ss.android.ugc.aweme.profile.format.FormatMyProfileAvatarStatus;
import kotlin.jvm.JvmStatic;

/* renamed from: X.19aQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21606719aQ {
    @JvmStatic
    public static FormatMyProfileAvatarStatus LIZ(int i) {
        for (FormatMyProfileAvatarStatus formatMyProfileAvatarStatus : FormatMyProfileAvatarStatus.values()) {
            if (formatMyProfileAvatarStatus.getCode() == i) {
                return formatMyProfileAvatarStatus;
            }
        }
        return FormatMyProfileAvatarStatus.INVALID;
    }
}
