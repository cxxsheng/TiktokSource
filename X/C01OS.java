package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01OS, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01OS {

    @SerializedName("url")
    public final String LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    @SerializedName("status_code")
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C01OS) {
            return CheckNpe.checkEqual(((C01OS) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("QianChuanSchemaResponse:%s,%s,%s", LIZ());
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C01OS() {
        this("", "", -1);
    }

    public C01OS(String url, String statusMsg, int i) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
        this.LIZ = url;
        this.LIZIZ = statusMsg;
        this.LIZJ = i;
    }
}
