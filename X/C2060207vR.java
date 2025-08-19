package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07vR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2060207vR {

    @SerializedName("pack_results")
    public final List<C408980Fu1> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2060207vR) && Intrinsics.areEqual(this.LIZ, ((C2060207vR) obj).LIZ);
    }

    public final int hashCode() {
        List<C408980Fu1> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Data(packResults=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C408980Fu1> LIZ() {
        return this.LIZ;
    }

    public C2060207vR() {
        this(new ArrayList());
    }

    public C2060207vR(List<C408980Fu1> list) {
        this.LIZ = list;
    }
}
