package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01bp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C409801bp {

    @SerializedName("id")
    public final String LIZ;

    @SerializedName("code")
    public final int LIZIZ;

    @SerializedName("error_msg")
    public final String LIZJ;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C409801bp) {
            return CheckNpe.checkEqual(((C409801bp) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ReceiveDraftEndInfo:%s,%s,%s", LIZIZ());
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public C409801bp() {
        this("", 0, "");
    }

    public C409801bp(String id, int i, String errorMsg) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        this.LIZ = id;
        this.LIZIZ = i;
        this.LIZJ = errorMsg;
    }
}
