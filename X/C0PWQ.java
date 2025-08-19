package X;

import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PWQ, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PWQ {
    public final long LIZ;
    public final String LIZIZ;
    public String LIZJ;
    public MusicPanel LIZLLL;
    public int LJ;
    public int LJFF;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0PWQ) {
            return CheckNpe.checkEqual(((C0PWQ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MvSongInfo:%s,%s", LIZ());
    }

    public C0PWQ(long j, String singerId) {
        Intrinsics.checkNotNullParameter(singerId, "singerId");
        this.LIZ = j;
        this.LIZIZ = singerId;
    }
}
