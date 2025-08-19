package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0KOP, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KOP {

    @SerializedName("disable_video_upload_opt")
    public final int LIZ;

    @SerializedName("socket_num")
    public final int LIZIZ;

    @SerializedName("disable_big_file")
    public final int LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0KOP) {
            return CheckNpe.checkEqual(((C0KOP) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PoiCommentVideoUploadOptConfig:%s,%s,%s", LIZJ());
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public C0KOP() {
        this(0, 1, 0);
    }

    public C0KOP(int i, int i2, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
    }
}
