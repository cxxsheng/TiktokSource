package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zWD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1903260zWD {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1903260zWD) {
            return CheckNpe.checkEqual(((C1903260zWD) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AIResourceRequest$GeckoRequest:%s,%s,%s,%s", LIZ());
    }

    public C1903260zWD(String groupName, String channelName, String bundleName, String cdnSchema) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        Intrinsics.checkNotNullParameter(bundleName, "bundleName");
        Intrinsics.checkNotNullParameter(cdnSchema, "cdnSchema");
        this.LIZ = groupName;
        this.LIZIZ = channelName;
        this.LIZJ = bundleName;
        this.LIZLLL = cdnSchema;
    }
}
