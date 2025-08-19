package X;

import com.bytedance.android.ec.core.utils.UserUtils;
import com.bytedance.common.profilesdk.ProfileManager;

/* renamed from: X.0D9f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C338640D9f {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Integer num, String str) {
        if (num != null && num.intValue() != -1 && !UserUtils.INSTANCE.isSelf(str)) {
            if (num.intValue() != 1 && num.intValue() != 2) {
                return "0";
            }
            return ProfileManager.VERSION;
        }
        return null;
    }
}
