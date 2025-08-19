package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17w2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21231117w2 {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final int LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), this.LIZLLL, Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21231117w2) {
            return CheckNpe.checkEqual(((C21231117w2) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FrequencyParams:%s,%s,%s,%s,%s", LIZ());
    }

    public C21231117w2() {
        this("", 0, 0, "", 0);
    }

    public C21231117w2(String scene, int i, int i2, String activityId, int i3) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        this.LIZ = scene;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = activityId;
        this.LJ = i3;
    }
}
