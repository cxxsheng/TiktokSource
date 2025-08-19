package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aRQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C939290aRQ {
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
        if (obj instanceof C939290aRQ) {
            return CheckNpe.checkEqual(((C939290aRQ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AnnieForestResourceLoader$VideoConfig:%s,%s,%s", LIZ());
    }

    public C939290aRQ(String key, long j, String url) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = key;
        this.LIZIZ = j;
        this.LIZJ = url;
    }
}
