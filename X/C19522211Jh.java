package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.11Jh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19522211Jh {
    public static final /* synthetic */ int LIZJ = 0;
    public final long LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19522211Jh) {
            return CheckNpe.checkEqual(((C19522211Jh) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SplashAdShakeSensitivity$Schedule:%s,%s", LIZ());
    }

    public C19522211Jh(long j, long j2) {
        this.LIZ = j;
        this.LIZIZ = j2;
    }
}
