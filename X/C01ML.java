package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01ML, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01ML {

    @SerializedName("upsert_conv_info")
    public List<C407290FrI> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01ML) && Intrinsics.areEqual(this.LIZ, ((C01ML) obj).LIZ);
    }

    public final int hashCode() {
        List<C407290FrI> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BatchUpsertSettingsExtRequestBody(convInfo=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01ML() {
        this(null);
    }

    public C01ML(List<C407290FrI> list) {
        this.LIZ = list;
    }
}
