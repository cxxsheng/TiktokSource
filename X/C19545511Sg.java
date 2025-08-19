package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11Sg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19545511Sg {

    @SerializedName("download_quic_enable")
    public final boolean LIZ;

    @SerializedName("download_quic_abtest")
    public final int LIZIZ;

    @SerializedName("download_quic_domain")
    public final String LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19545511Sg) {
            return CheckNpe.checkEqual(((C19545511Sg) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DownloadQuicConfig:%s,%s,%s", LIZJ());
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public C19545511Sg() {
        this(false, 0, "lf3-apk-channel.bytesmanager.com");
    }

    public C19545511Sg(boolean z, int i, String domain) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = domain;
    }
}
