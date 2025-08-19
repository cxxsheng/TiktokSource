package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m4O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1386290m4O {
    public final C1386300m4P LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1386290m4O)) {
            return false;
        }
        C1386290m4O c1386290m4O = (C1386290m4O) obj;
        return Intrinsics.areEqual(this.LIZ, c1386290m4O.LIZ) && this.LIZIZ == c1386290m4O.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1386290m4O.LIZJ);
    }

    public final int hashCode() {
        C1386300m4P c1386300m4P = this.LIZ;
        int iHashCode = (((c1386300m4P == null ? 0 : c1386300m4P.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        String str = this.LIZJ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PublishQuickStoryStates(friendsDailyBtnStatus=");
        sb.append(this.LIZ);
        sb.append(", enableShowFriendsDailyBubble=");
        sb.append(this.LIZIZ);
        sb.append(", shootWay=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1386290m4O(C1386300m4P c1386300m4P, boolean z, String str) {
        this.LIZ = c1386300m4P;
        this.LIZIZ = z;
        this.LIZJ = str;
    }

    public static C1386290m4O LIZ(C1386290m4O c1386290m4O, C1386300m4P c1386300m4P, boolean z, int i) {
        String str;
        if ((i & 1) != 0) {
            c1386300m4P = c1386290m4O.LIZ;
        }
        if ((i & 2) != 0) {
            z = c1386290m4O.LIZIZ;
        }
        if ((i & 4) != 0) {
            str = c1386290m4O.LIZJ;
        } else {
            str = null;
        }
        c1386290m4O.getClass();
        return new C1386290m4O(c1386300m4P, z, str);
    }
}
