package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0zwv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919820zwv {

    @SerializedName("pendant_config")
    public final C20489114ze LIZ;

    public final C20489114ze LIZ() {
        return this.LIZ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LuckyBackPendantModel:%s", this.LIZ);
    }

    public C1919820zwv(C20489114ze c20489114ze) {
        this.LIZ = c20489114ze;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1919820zwv)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1919820zwv) obj).LIZ}, new Object[]{this.LIZ});
    }
}
