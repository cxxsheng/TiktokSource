package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ISq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C471090ISq {

    @SerializedName("maxNum")
    public final int LIZ;

    @SerializedName("cdnURL")
    public final String LIZIZ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C471090ISq) {
            return CheckNpe.checkEqual(((C471090ISq) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ECSplicingParamsConfig:%s,%s", LIZJ());
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C471090ISq() {
        this(20, "https://lf-sourcecdn-tos.bytegecko.com/obj/byte-gurd-source/10996/gecko/resource/ecom_live_splicing_params/index.js");
    }

    public C471090ISq(int i, String cdnURL) {
        Intrinsics.checkNotNullParameter(cdnURL, "cdnURL");
        this.LIZ = i;
        this.LIZIZ = cdnURL;
    }
}
