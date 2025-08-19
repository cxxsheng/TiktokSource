package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0uTI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1709250uTI extends C1708580uSD {
    public final boolean b;
    public final boolean c;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.b), Boolean.valueOf(this.c)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1709250uTI) {
            return CheckNpe.checkEqual(((C1709250uTI) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StrangerChatNoticeTopBarState:%s,%s", LIZIZ());
    }

    @Override // X.C1708580uSD
    public final boolean LIZ() {
        return this.b;
    }

    public C1709250uTI() {
        this(false, false);
    }

    public C1709250uTI(boolean z, boolean z2) {
        super(z);
        this.b = z;
        this.c = z2;
    }
}
