package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03z9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1064003z9 {

    @SerializedName("text")
    public final String LIZ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecDishVO:%s", this.LIZ);
    }

    public C1064003z9(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = text;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1064003z9)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1064003z9) obj).LIZ}, new Object[]{this.LIZ});
    }
}
