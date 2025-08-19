package X;

import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m7L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1388120m7L {
    public final LaunchConfig LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1388120m7L) {
            return CheckNpe.checkEqual(((C1388120m7L) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PastMemoryUrlParser$ParseResult:%s,%s", LIZ());
    }

    public C1388120m7L(LaunchConfig launchConfig, boolean z) {
        Intrinsics.checkNotNullParameter(launchConfig, "launchConfig");
        this.LIZ = launchConfig;
        this.LIZIZ = z;
    }
}
