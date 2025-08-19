package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02GT, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02GT {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C02GT) {
            return CheckNpe.checkEqual(((C02GT) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PathDetail:%s,%s,%s", LIZ());
    }

    public C02GT(String sourceUrl, String channelName, String sourcePath) {
        Intrinsics.checkNotNullParameter(sourceUrl, "sourceUrl");
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        Intrinsics.checkNotNullParameter(sourcePath, "sourcePath");
        this.LIZ = sourceUrl;
        this.LIZIZ = channelName;
        this.LIZJ = sourcePath;
    }
}
