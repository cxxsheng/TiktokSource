package X;

import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1EPY, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EPY {
    public final PoiStruct LIZ;
    public final long LIZIZ;
    public final float LIZJ;

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public C1EPY(PoiStruct origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.LIZ = origin;
        this.LIZIZ = 10L;
        this.LIZJ = 0.1f;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1EPY)) {
            return false;
        }
        return Intrinsics.areEqual(this.LIZ, ((C1EPY) obj).LIZ);
    }
}
