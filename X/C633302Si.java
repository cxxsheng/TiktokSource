package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;

/* renamed from: X.02Si, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C633302Si {

    @SerializedName("task_list")
    public final List<AnonymousClass1503> LIZ;

    public final List<AnonymousClass1503> LIZ() {
        return this.LIZ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LuckyTaskTimerConfig$TaskPackModel:%s", this.LIZ);
    }

    public C633302Si(List<AnonymousClass1503> list) {
        this.LIZ = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C633302Si)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C633302Si) obj).LIZ}, new Object[]{this.LIZ});
    }
}
