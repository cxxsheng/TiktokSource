package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ome, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1490610ome {
    public final String LIZ;
    public final long LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1490610ome) {
            return CheckNpe.checkEqual(((C1490610ome) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PreTranscodeData:%s,%s,%s", LIZ());
    }

    public C1490610ome(String url, long j, String mobParams) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        this.LIZ = url;
        this.LIZIZ = j;
        this.LIZJ = mobParams;
    }
}
