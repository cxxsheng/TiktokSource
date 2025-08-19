package X;

import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("enable_av_matcher")
/* renamed from: X.01Am, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C332101Am {
    public static final boolean LIZ;

    static {
        boolean z = false;
        if (C385001Uv.LJ("ab_repo_cold_boot").LIZ("enable_av_matcher", "com/ss/android/ugc/aweme/experiment/AvMatcherExp", "ExpGroup2", false)) {
            z = true;
        }
        LIZ = z;
    }
}
