package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LXF, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LXF {

    @SerializedName("max_retry_count")
    public final int LIZ;

    @SerializedName("retry_interval")
    public final int LIZIZ;

    @SerializedName("body_buffer_extra")
    public final int LIZJ;

    @SerializedName("max_body_buffer_size")
    public final int LIZLLL;

    @SerializedName("timeout_write")
    public final int LJ;

    @SerializedName("timeout_read")
    public final int LJFF;

    @SerializedName("timeout_connect")
    public final int LJI;

    @SerializedName("max_parallel_upload")
    public final int LJII;

    @SerializedName("upload_time_out")
    public final long LJIIIIZZ;

    @SerializedName("mime_type_map")
    public final Map<String, String> LJIIIZ;

    @SerializedName("forbid_retry_code")
    public final List<Integer> LJIIJ;

    public final Object[] LJI() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI), Integer.valueOf(this.LJII), Long.valueOf(this.LJIIIIZZ), this.LJIIIZ, this.LJIIJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0LXF) {
            return CheckNpe.checkEqual(((C0LXF) obj).LJI(), LJI());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJI());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SettingsImageUploadConfig$Config:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LJI());
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final List<Integer> LIZIZ() {
        return this.LJIIJ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final int LIZLLL() {
        return this.LJII;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public final Map<String, String> LJFF() {
        return this.LJIIIZ;
    }

    public final int LJII() {
        return this.LIZIZ;
    }

    public final int LJIIIIZZ() {
        return this.LJI;
    }

    public final int LJIIIZ() {
        return this.LJFF;
    }

    public final int LJIIJ() {
        return this.LJ;
    }

    public final long LJIIJJI() {
        return this.LJIIIIZZ;
    }

    public C0LXF() {
        this(1, 10000, 524288, 10485760, 120000, 120000, 120000, 8, 60000L, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(LiveAudienceAvatarConfig.V1, "image/heic")), CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{7921, 7922}));
    }

    public C0LXF(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, long j, Map<String, String> mimeTypeMap, List<Integer> forbidRetryCode) {
        Intrinsics.checkNotNullParameter(mimeTypeMap, "mimeTypeMap");
        Intrinsics.checkNotNullParameter(forbidRetryCode, "forbidRetryCode");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = i6;
        this.LJI = i7;
        this.LJII = i8;
        this.LJIIIIZZ = j;
        this.LJIIIZ = mimeTypeMap;
        this.LJIIJ = forbidRetryCode;
    }
}
