package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.034O, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C034O {

    @SerializedName("items")
    public Map<String, C1473560oL9> LIZ;

    public final Map<String, C1473560oL9> LIZ() {
        return this.LIZ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HighIntentionPrefRecord:%s", this.LIZ);
    }

    public C034O() {
        this(new LinkedHashMap());
    }

    public final void LIZIZ(Map<String, C1473560oL9> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.LIZ = map;
    }

    public C034O(Map<String, C1473560oL9> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.LIZ = items;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C034O)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C034O) obj).LIZ}, new Object[]{this.LIZ});
    }
}
