package X;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CJl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public abstract class AbstractC315820CJl {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;

    public final String toString() {
        if (Intrinsics.areEqual(this, C315060CGn.LJ)) {
            return "Self";
        }
        if (Intrinsics.areEqual(this, C0CK2.LJ)) {
            return "Admin";
        }
        if (Intrinsics.areEqual(this, C315070CGo.LJ)) {
            return "SongEnd";
        }
        if (Intrinsics.areEqual(this, C0CK7.LJ)) {
            return "SettingOff";
        }
        if (Intrinsics.areEqual(this, C0CK4.LJ)) {
            return "Background";
        }
        if (Intrinsics.areEqual(this, C0CK6.LJ)) {
            return "LeaveChannel";
        }
        if (Intrinsics.areEqual(this, C0CK3.LJ)) {
            return "AnchorSwitchScene";
        }
        if (Intrinsics.areEqual(this, C0CK5.LJ)) {
            return "CommonSwitchScene";
        }
        if (Intrinsics.areEqual(this, C315050CGm.LJ)) {
            return "SingModeChange";
        }
        if (Intrinsics.areEqual(this, C315080CGp.LJ)) {
            return "VideoSingModeChange";
        }
        throw new NoWhenBranchMatchedException();
    }

    public AbstractC315820CJl(boolean z, boolean z2, int i) {
        boolean z3;
        if ((i & 1) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        z = (i & 2) != 0 ? true : z;
        boolean z4 = (i & 4) != 0;
        z2 = (i & 8) != 0 ? false : z2;
        this.LIZ = z3;
        this.LIZIZ = z;
        this.LIZJ = z4;
        this.LIZLLL = z2;
    }
}
