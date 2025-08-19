package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07oC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2015307oC {

    @SerializedName("url")
    public final String LIZ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NavigateToMethod$Params:%s", this.LIZ);
    }

    public C2015307oC(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = url;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2015307oC)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C2015307oC) obj).LIZ}, new Object[]{this.LIZ});
    }
}
