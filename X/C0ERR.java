package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ERR, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0ERR {

    @SerializedName("backup_url")
    public final String LIZ;

    @SerializedName("main_url")
    public final String LIZIZ;

    @SerializedName("uri")
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0ERR) {
            return CheckNpe.checkEqual(((C0ERR) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PicUrl:%s,%s,%s", LIZ());
    }

    public C0ERR(String backup_url, String main_url, String uri) {
        Intrinsics.checkNotNullParameter(backup_url, "backup_url");
        Intrinsics.checkNotNullParameter(main_url, "main_url");
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.LIZ = backup_url;
        this.LIZIZ = main_url;
        this.LIZJ = uri;
    }
}
