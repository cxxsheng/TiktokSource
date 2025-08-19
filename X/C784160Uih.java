package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uih, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C784160Uih {
    public final String LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C784160Uih) {
            return CheckNpe.checkEqual(((C784160Uih) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GeckoSource:%s,%s", LIZ());
    }

    public C784160Uih() {
        this("", "");
    }

    public C784160Uih(String channel, String bundle) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.LIZ = channel;
        this.LIZIZ = bundle;
    }
}
