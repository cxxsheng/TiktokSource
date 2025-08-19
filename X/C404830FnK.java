package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Objects;

/* renamed from: X.0FnK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404830FnK implements InterfaceC404840FnL {

    @SerializedName("tickets")
    public final ArrayList<C813010Vo8> LIZ;

    public final ArrayList<C813010Vo8> LIZ() {
        return this.LIZ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ServerDataV2:%s", this.LIZ);
    }

    public C404830FnK(ArrayList<C813010Vo8> arrayList) {
        this.LIZ = arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C404830FnK)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C404830FnK) obj).LIZ}, new Object[]{this.LIZ});
    }
}
