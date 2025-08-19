package X;

import com.ss.android.ugc.aweme.sticker.repository.params.MaterialFeatureSource;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yoK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1876050yoK {
    public long LIZ;
    public String LIZIZ;
    public final String LIZJ;
    public String LIZLLL;
    public final boolean LJ;
    public String LJFF;
    public long LJI;
    public final int LJII;
    public final String LJIIIIZZ;
    public String LJIIIZ;
    public final String LJIIJ;
    public MaterialFeatureSource LJIIJJI;

    public C1876050yoK() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL, Boolean.valueOf(this.LJ), this.LJFF, Long.valueOf(this.LJI), Integer.valueOf(this.LJII), this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, this.LJIIJJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1876050yoK) {
            return CheckNpe.checkEqual(((C1876050yoK) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EditSlideSlipPanelPerfData:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1876050yoK(int i) {
        String actionId = UUID.randomUUID().toString();
        MaterialFeatureSource featureSource = MaterialFeatureSource.Preset;
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        Intrinsics.checkNotNullParameter(featureSource, "featureSource");
        this.LIZ = 0L;
        this.LIZIZ = "";
        this.LIZJ = "";
        this.LIZLLL = "";
        this.LJ = true;
        this.LJFF = "";
        this.LJI = 0L;
        this.LJII = 0;
        this.LJIIIIZZ = actionId;
        this.LJIIIZ = "";
        this.LJIIJ = "";
        this.LJIIJJI = featureSource;
    }
}
