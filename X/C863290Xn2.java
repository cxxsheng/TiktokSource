package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0Xn2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C863290Xn2 {
    @JvmStatic
    public static final String LIZ(Aweme aweme) {
        boolean z;
        boolean zLIZ = C0W41.LIZ(aweme);
        if (C863280Xn1.LIZ && aweme != null && aweme.videoFullText != null) {
            z = true;
        } else {
            z = false;
        }
        if (zLIZ) {
            if (z) {
                return "3";
            }
            return ProfileManager.VERSION;
        }
        if (z) {
            return "2";
        }
        return "0";
    }
}
