package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.033a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8223033a {

    @SerializedName("trigger_play_progress")
    public final int LIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C8223033a) {
            return CheckNpe.checkEqual(((C8223033a) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GuideConfig:%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C8223033a() {
        this(70);
    }

    public C8223033a(int i) {
        this.LIZ = i;
    }
}
