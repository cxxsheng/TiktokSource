package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EdH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C373120EdH {

    @SerializedName("url")
    public final String LIZ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FeedbackApi$Url:%s", this.LIZ);
    }

    public C373120EdH(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = url;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C373120EdH)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C373120EdH) obj).LIZ}, new Object[]{this.LIZ});
    }
}
