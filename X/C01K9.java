package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.01K9, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01K9 {

    @SerializedName("schema")
    public final String LIZ;

    public final String LIZ() {
        return this.LIZ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LuckyTaskTimerConfig$Interaction:%s", this.LIZ);
    }

    public C01K9(String str) {
        this.LIZ = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01K9)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C01K9) obj).LIZ}, new Object[]{this.LIZ});
    }
}
