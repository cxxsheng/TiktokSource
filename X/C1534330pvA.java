package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pvA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1534330pvA {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public C1534330pvA() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1534330pvA) {
            return CheckNpe.checkEqual(((C1534330pvA) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GeckoResourceInfo:%s,%s,%s", LIZ());
    }

    public /* synthetic */ C1534330pvA(int i) {
        this("", "", "");
    }

    public C1534330pvA(String accessKey, String channel, String bundle) {
        Intrinsics.checkNotNullParameter(accessKey, "accessKey");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.LIZ = accessKey;
        this.LIZIZ = channel;
        this.LIZJ = bundle;
    }
}
