package X;

import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0P6S, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P6S {
    public final int LIZ = 272;
    public final int LIZIZ = 480;
    public final int LIZJ = 15;
    public final int LIZLLL = LivePhotoEditExperiments.DEFAULT;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0P6S) {
            return CheckNpe.checkEqual(((C0P6S) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IVideoQualityParam:%s,%s,%s,%s", LIZ());
    }
}
