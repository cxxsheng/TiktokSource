package X;

import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.124d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197376124d extends C197378124f {
    public final C124W LIZ;

    public static String LIZJ(boolean z) {
        return z ? ProfileManager.VERSION : "0";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C197376124d(C124W cgTracker) {
        super(cgTracker);
        Intrinsics.checkNotNullParameter(cgTracker, "cgTracker");
        this.LIZ = cgTracker;
    }
}
