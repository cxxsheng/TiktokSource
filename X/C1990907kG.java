package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07kG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1990907kG {

    @SerializedName("memory_list")
    public final List<C1260040iml> LIZ;

    public final List<C1260040iml> LIZ() {
        return this.LIZ;
    }

    public C1990907kG() {
        this(new ArrayList());
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AppMemorySummary:%s", this.LIZ);
    }

    public C1990907kG(List<C1260040iml> memoryList) {
        Intrinsics.checkNotNullParameter(memoryList, "memoryList");
        this.LIZ = memoryList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1990907kG)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1990907kG) obj).LIZ}, new Object[]{this.LIZ});
    }
}
