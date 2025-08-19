package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;

/* renamed from: X.02Sh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C633202Sh {

    @SerializedName("task_list")
    public final List<AnonymousClass1503> LIZ;

    public final List<AnonymousClass1503> LIZ() {
        return this.LIZ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LuckyTaskTimerConfig$SceneViewModel:%s", this.LIZ);
    }

    public C633202Sh(List<AnonymousClass1503> list) {
        this.LIZ = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C633202Sh)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C633202Sh) obj).LIZ}, new Object[]{this.LIZ});
    }
}
