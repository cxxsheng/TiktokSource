package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Vj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21337218Vj {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;

    public C21337218Vj() {
        this(null, 15);
    }

    public final boolean LIZ() {
        if (!Intrinsics.areEqual(this.LIZ, "Pending") && !Intrinsics.areEqual(this.LIZ, "Gone")) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C21337218Vj(String str, int i) {
        String str2;
        str = (i & 1) != 0 ? "Pending" : str;
        if ((i & 2) != 0) {
            str2 = "UnKnown";
        } else {
            str2 = null;
        }
        this(str, str2, (i & 4) != 0 ? "UnKnown" : null, false);
    }

    public C21337218Vj(String currentSplashState, String splashType, String adType, boolean z) {
        Intrinsics.checkNotNullParameter(currentSplashState, "currentSplashState");
        Intrinsics.checkNotNullParameter(splashType, "splashType");
        Intrinsics.checkNotNullParameter(adType, "adType");
        this.LIZ = currentSplashState;
        this.LIZIZ = splashType;
        this.LIZJ = z;
    }
}
