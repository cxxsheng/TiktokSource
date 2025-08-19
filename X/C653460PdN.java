package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PdN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C653460PdN {

    @SerializedName("id")
    public final String LIZ;

    @SerializedName("audio_path")
    public final String LIZIZ;

    @SerializedName("start")
    public final long LIZJ;

    @SerializedName("duration")
    public final long LIZLLL;

    @SerializedName("device_alg_delay")
    public final int LJ;

    public final Object[] LIZLLL() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C653460PdN) {
            return CheckNpe.checkEqual(((C653460PdN) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AudioRecordItemModel:%s,%s,%s,%s,%s", LIZLLL());
    }

    public final int LIZ() {
        return this.LJ;
    }

    public final long LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public final long LJFF() {
        return this.LIZJ;
    }

    public C653460PdN(String recordId, String filePath, long j, long j2, int i) {
        Intrinsics.checkNotNullParameter(recordId, "recordId");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        this.LIZ = recordId;
        this.LIZIZ = filePath;
        this.LIZJ = j;
        this.LIZLLL = j2;
        this.LJ = i;
    }
}
