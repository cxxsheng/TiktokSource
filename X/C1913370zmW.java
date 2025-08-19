package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zmW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1913370zmW {

    @SerializedName("dito_recovery_backup_api_path")
    public final String LIZ;

    @SerializedName("dito_recovery_backup_h5_url")
    public final String LIZIZ;

    @SerializedName("dito_recovery_backup_static_title")
    public final String LIZJ;

    @SerializedName("dito_recovery_backup_static_description")
    public final String LIZLLL;

    @SerializedName("dito_recovery_enable_ext_error_code")
    public final Boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1913370zmW)) {
            return false;
        }
        C1913370zmW c1913370zmW = (C1913370zmW) obj;
        return Intrinsics.areEqual(this.LIZ, c1913370zmW.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1913370zmW.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1913370zmW.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1913370zmW.LIZLLL) && Intrinsics.areEqual(this.LJ, c1913370zmW.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.LJ;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DitoRecoveryConfig(backupApiPath=");
        sb.append(this.LIZ);
        sb.append(", backupH5Url=");
        sb.append(this.LIZIZ);
        sb.append(", backupStaticTitle=");
        sb.append(this.LIZJ);
        sb.append(", backupStaticDescription=");
        sb.append(this.LIZLLL);
        sb.append(", enableExtErrorCode=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final Boolean LJ() {
        return this.LJ;
    }

    public C1913370zmW() {
        this(null, null, null, null, null);
    }

    public C1913370zmW(String str, String str2, String str3, String str4, Boolean bool) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = bool;
    }
}
