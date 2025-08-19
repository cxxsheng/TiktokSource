package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gog, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C431150Gog {

    @SerializedName("media_path")
    public final String LIZ;

    @SerializedName("size")
    public final long LIZIZ;

    @SerializedName("media_type")
    public final String LIZJ;

    @SerializedName("cover_path")
    public String LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C431150Gog) {
            return CheckNpe.checkEqual(((C431150Gog) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MediaFile:%s,%s,%s,%s", LIZ());
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C431150Gog() {
        this("", 0L, "", "");
    }

    public final void LIZJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZLLL = str;
    }

    public C431150Gog(String path, long j, String mediaType, String coverPath) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(coverPath, "coverPath");
        this.LIZ = path;
        this.LIZIZ = j;
        this.LIZJ = mediaType;
        this.LIZLLL = coverPath;
    }
}
