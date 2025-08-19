package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01HP, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01HP {

    @SerializedName("personal_bottom_bar_whitelist")
    public final List<String> LIZ;

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public C01HP() {
        this(CollectionsKt__CollectionsKt.emptyList());
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FansToolLynxConfig:%s", this.LIZ);
    }

    public C01HP(List<String> enterFroms) {
        Intrinsics.checkNotNullParameter(enterFroms, "enterFroms");
        this.LIZ = enterFroms;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01HP)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C01HP) obj).LIZ}, new Object[]{this.LIZ});
    }
}
