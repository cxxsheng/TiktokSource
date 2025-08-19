package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0GeN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C424760GeN {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("include_music_and_trend_path")
    public final boolean LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C424760GeN) {
            return CheckNpe.checkEqual(((C424760GeN) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TemplateFollowupSupportShootConfig:%s,%s", LIZJ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public C424760GeN() {
        this(false, false);
    }

    public C424760GeN(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
