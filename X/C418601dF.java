package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01dF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C418601dF {

    @SerializedName("id")
    public final String LIZ;

    public C418601dF() {
        this("");
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SendDraftJsonInfo:%s", this.LIZ);
    }

    public C418601dF(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ = id;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C418601dF)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C418601dF) obj).LIZ}, new Object[]{this.LIZ});
    }
}
