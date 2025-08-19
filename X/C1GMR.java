package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GMR, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GMR {

    @SerializedName("use_disk_cache")
    public final boolean LIZ;

    @SerializedName("use_download_decrypt_cache")
    public final boolean LIZIZ;

    @SerializedName("use_heif_transcode")
    public final boolean LIZJ;

    @SerializedName("permission_version")
    public final int LIZLLL;

    @SerializedName("cache_file_dir_path")
    public final String LJ;

    public C1GMR() {
        this(false, false, false, 0, null, 31, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1GMR)) {
            return false;
        }
        C1GMR c1gmr = (C1GMR) obj;
        return this.LIZ == c1gmr.LIZ && this.LIZIZ == c1gmr.LIZIZ && this.LIZJ == c1gmr.LIZJ && this.LIZLLL == c1gmr.LIZLLL && Intrinsics.areEqual(this.LJ, c1gmr.LJ);
    }

    public final int hashCode() {
        int i = (((((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL) * 31;
        String str = this.LJ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImMediaDownloadCommonConfig(useDiskCache=");
        sb.append(this.LIZ);
        sb.append(", useDownloadDecryptCache=");
        sb.append(this.LIZIZ);
        sb.append(", useHeifTranscode=");
        sb.append(this.LIZJ);
        sb.append(", permissionVersion=");
        sb.append(this.LIZLLL);
        sb.append(", cacheFileDirPath=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJ;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZIZ;
    }

    public final boolean LJ() {
        return this.LIZJ;
    }

    public C1GMR(boolean z, boolean z2, boolean z3, int i, String str) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = i;
        this.LJ = str;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1GMR(boolean z, boolean z2, boolean z3, int i, String str, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        String str2 = str;
        int i3 = i;
        boolean z4 = z2;
        boolean z5 = (i2 & 1) != 0 ? true : z;
        z4 = (i2 & 2) != 0 ? true : z4;
        boolean z6 = (i2 & 4) == 0 ? z3 : true;
        i3 = (i2 & 8) != 0 ? 30 : i3;
        if ((i2 & 16) != 0) {
            String str3 = C0KV4.LIZ;
            str2 = C0KV4.LIZ;
        }
        this(z5, z4, z6, i3, str2);
    }
}
