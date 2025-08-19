package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Hy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C351501Hy {

    @SerializedName("header_title")
    public final String LIZ;

    public final String LIZ() {
        return this.LIZ;
    }

    public C351501Hy() {
        this("");
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AboutData:%s", this.LIZ);
    }

    public C351501Hy(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZ = title;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C351501Hy)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C351501Hy) obj).LIZ}, new Object[]{this.LIZ});
    }
}
