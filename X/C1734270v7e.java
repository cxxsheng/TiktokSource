package X;

import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0v7e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1734270v7e implements State {
    public final boolean a;
    public final boolean b;
    public final int c;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.a), Boolean.valueOf(this.b), Integer.valueOf(this.c)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1734270v7e) {
            return CheckNpe.checkEqual(((C1734270v7e) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GifRecomReplyState:%s,%s,%s", LIZIZ());
    }

    public C1734270v7e() {
        this(false, false, 4);
    }

    public C1734270v7e(boolean z, boolean z2, int i) {
        this.a = z;
        this.b = z2;
        this.c = i;
    }

    public static C1734270v7e LIZ(C1734270v7e c1734270v7e, boolean z, boolean z2) {
        int i = c1734270v7e.c;
        c1734270v7e.getClass();
        return new C1734270v7e(z, z2, i);
    }
}
