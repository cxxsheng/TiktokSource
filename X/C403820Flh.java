package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Flh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C403820Flh {

    @SerializedName("id")
    public final String LIZ;

    public final String LIZ() {
        return this.LIZ;
    }

    public C403820Flh() {
        this("");
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SendDraftEndInfo:%s", this.LIZ);
    }

    public C403820Flh(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZ = id;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C403820Flh)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C403820Flh) obj).LIZ}, new Object[]{this.LIZ});
    }
}
