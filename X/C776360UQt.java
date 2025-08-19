package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0UQt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C776360UQt {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("size")
    public final int LIZIZ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C776360UQt) {
            return CheckNpe.checkEqual(((C776360UQt) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AICreationLoraRefImageCompressInfo$UploadConfig:%s,%s", LIZIZ());
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C776360UQt() {
        this(true, 1080);
    }

    public C776360UQt(boolean z, int i) {
        this.LIZ = z;
        this.LIZIZ = i;
    }
}
