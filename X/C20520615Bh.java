package X;

import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Bh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20520615Bh {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Boolean bool) {
        if (!Intrinsics.areEqual(bool, Boolean.TRUE)) {
            return false;
        }
        C807910Vfu c807910Vfu = C807920Vfv.LIZ;
        if (Intrinsics.areEqual(ProfileManager.VERSION, c807910Vfu.LIZ("poi_nearby_guide_show_key", "0")) || Intrinsics.areEqual(ProfileManager.VERSION, c807910Vfu.LIZ("kAWENearbyPOIEntryDidClicked", "0"))) {
            return false;
        }
        return true;
    }
}
