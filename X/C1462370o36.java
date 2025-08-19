package X;

import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o36, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1462370o36 extends C1462400o39 {
    public static final /* synthetic */ int LJIIJ = 0;
    public final DataCenter LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final int LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final int LJIIIIZZ;
    public final int LJIIIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI), Boolean.valueOf(this.LJII), Integer.valueOf(this.LJIIIIZZ), Integer.valueOf(this.LJIIIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1462370o36) {
            return CheckNpe.checkEqual(((C1462370o36) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ILiveOpenFeatureSceneFilter$SceneFilterContext:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C1462370o36(DataCenter dataCenter, int i, boolean z, boolean z2, int i2, boolean z3, boolean z4, boolean z5, int i3, int i4) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LIZ = dataCenter;
        this.LIZIZ = i;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = i2;
        this.LJFF = z3;
        this.LJI = z4;
        this.LJII = z5;
        this.LJIIIIZZ = i3;
        this.LJIIIZ = i4;
    }
}
