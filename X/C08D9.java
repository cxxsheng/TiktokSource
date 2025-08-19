package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08D9, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08D9 {

    @SerializedName("item_id")
    public final String LIZ;

    @SerializedName("aweme_index")
    public int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C08D9) {
            return CheckNpe.checkEqual(((C08D9) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UpdateCurrentPositionModel:%s,%s", LIZ());
    }

    public C08D9() {
        this("", 0);
    }

    public C08D9(String item_id, int i) {
        Intrinsics.checkNotNullParameter(item_id, "item_id");
        this.LIZ = item_id;
        this.LIZIZ = i;
    }
}
