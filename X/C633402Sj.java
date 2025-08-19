package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.02Sj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C633402Sj {

    @SerializedName("task_pack")
    public final C633302Si LIZ;

    public final C633302Si LIZ() {
        return this.LIZ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LuckyTaskTimerConfig$TaskPackData:%s", this.LIZ);
    }

    public C633402Sj(C633302Si c633302Si) {
        this.LIZ = c633302Si;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C633402Sj)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C633402Sj) obj).LIZ}, new Object[]{this.LIZ});
    }
}
