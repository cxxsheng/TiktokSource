package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19SN, reason: invalid class name */
/* loaded from: classes40.dex */
public class C19SN {
    public final int LIZ;

    public final String LIZ() {
        if (Intrinsics.areEqual(this, C19S0.LIZIZ)) {
            return "click_caption";
        }
        if (Intrinsics.areEqual(this, C19S2.LIZIZ) || Intrinsics.areEqual(this, C19S1.LIZIZ)) {
            return "click_btn";
        }
        if (Intrinsics.areEqual(this, C19S3.LIZIZ)) {
            return "click_long_caption";
        }
        if (Intrinsics.areEqual(this, C21585319Su.LIZIZ)) {
            return "touch_caption";
        }
        if (Intrinsics.areEqual(this, C21585419Sv.LIZIZ)) {
            return "touch_btn";
        }
        if (Intrinsics.areEqual(this, C1030860cp7.LIZIZ)) {
            return "click_blank";
        }
        return "unknown";
    }

    public C19SN(int i) {
        this.LIZ = i;
    }
}
