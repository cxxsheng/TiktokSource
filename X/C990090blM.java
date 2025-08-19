package X;

import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0blM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C990090blM {
    public static final /* synthetic */ int LJ = 0;
    public final NearbyCities.CityBean LIZ;
    public final int LIZIZ;
    public final NearbyPageType LIZJ;
    public final boolean LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ, Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C990090blM) {
            return CheckNpe.checkEqual(((C990090blM) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NearbyCityChangeEvent:%s,%s,%s,%s", LIZ());
    }

    public C990090blM(NearbyCities.CityBean city, int i, NearbyPageType pageTab, boolean z) {
        Intrinsics.checkNotNullParameter(city, "city");
        Intrinsics.checkNotNullParameter(pageTab, "pageTab");
        this.LIZ = city;
        this.LIZIZ = i;
        this.LIZJ = pageTab;
        this.LIZLLL = z;
    }
}
