package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XNT, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XNT {
    public final int LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;
    public final int LJ;

    public C0XNT() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Long.valueOf(this.LIZJ), this.LIZLLL, Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0XNT) {
            return CheckNpe.checkEqual(((C0XNT) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ReplayUploadConfig:%s,%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C0XNT(int i) {
        this(0, 64, 0L, "", "");
    }

    public C0XNT(int i, int i2, long j, String did, String channel) {
        Intrinsics.checkNotNullParameter(did, "did");
        Intrinsics.checkNotNullParameter(channel, "channel");
        this.LIZ = i;
        this.LIZIZ = did;
        this.LIZJ = j;
        this.LIZLLL = channel;
        this.LJ = i2;
    }
}
