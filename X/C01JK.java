package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.01JK, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01JK {

    @SerializedName("cache_groups")
    public final List<Object> LIZ;

    public C01JK() {
        this(CollectionsKt__CollectionsKt.emptyList());
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CacheConfig:%s", this.LIZ);
    }

    public C01JK(List<Object> list) {
        this.LIZ = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01JK)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C01JK) obj).LIZ}, new Object[]{this.LIZ});
    }
}
