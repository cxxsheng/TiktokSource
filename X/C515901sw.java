package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01sw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C515901sw {

    @SerializedName("body")
    public final List<C517401tB> LIZ;

    public final List<C517401tB> LIZ() {
        return this.LIZ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TabInfo:%s", this.LIZ);
    }

    public C515901sw(List<C517401tB> body) {
        Intrinsics.checkNotNullParameter(body, "body");
        this.LIZ = body;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C515901sw)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C515901sw) obj).LIZ}, new Object[]{this.LIZ});
    }
}
