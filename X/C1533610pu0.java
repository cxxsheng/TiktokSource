package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pu0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1533610pu0 {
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
        if (obj instanceof C1533610pu0) {
            return CheckNpe.checkEqual(((C1533610pu0) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Tempo2DefaultResourceLoader$GeckoInfo:%s,%s,%s", LIZ());
    }

    public C1533610pu0(String url, String channel, String bundle) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.LIZ = url;
        this.LIZIZ = channel;
        this.LIZJ = bundle;
    }
}
