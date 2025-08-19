package X;

import android.os.Parcel;
import com.google.gson.annotations.SerializedName;
import java.util.Objects;

/* renamed from: X.0HwR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C461440HwR {

    @SerializedName("activity_id")
    public String LIZ;

    @SerializedName("act_hash")
    public String LIZIZ;

    @SerializedName("is_union_login")
    public boolean LIZJ;

    public final int hashCode() {
        return Objects.hash(this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ));
    }

    public C461440HwR(Parcel parcel) {
        boolean z;
        this.LIZ = parcel.readString();
        this.LIZIZ = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.LIZJ = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C461440HwR.class != obj.getClass()) {
            return false;
        }
        C461440HwR c461440HwR = (C461440HwR) obj;
        if (this.LIZJ == c461440HwR.LIZJ && Objects.equals(this.LIZ, c461440HwR.LIZ) && Objects.equals(this.LIZIZ, c461440HwR.LIZIZ)) {
            return true;
        }
        return false;
    }
}
