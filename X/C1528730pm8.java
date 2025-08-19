package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pm8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1528730pm8 {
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
        if (obj instanceof C1528730pm8) {
            return CheckNpe.checkEqual(((C1528730pm8) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PoiEvilResLoaderNew$GeckoInfo:%s,%s,%s", LIZ());
    }

    public C1528730pm8(String url, String channel, String bundle) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.LIZ = url;
        this.LIZIZ = channel;
        this.LIZJ = bundle;
    }
}
