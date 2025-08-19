package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l19, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1345840l19 {
    public final String LIZ;
    public final long LIZIZ;

    public C1345840l19() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1345840l19) {
            return CheckNpe.checkEqual(((C1345840l19) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ShareState:%s,%s", LIZ());
    }

    static {
        new C1345840l19(0);
    }

    public /* synthetic */ C1345840l19(int i) {
        this("", 0L);
    }

    public C1345840l19(String shareText, long j) {
        Intrinsics.checkNotNullParameter(shareText, "shareText");
        this.LIZ = shareText;
        this.LIZIZ = j;
    }
}
