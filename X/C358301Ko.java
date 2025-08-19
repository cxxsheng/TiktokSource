package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Ko, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C358301Ko {

    @SerializedName("share_infos")
    public final List<Object> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C358301Ko) && Intrinsics.areEqual(this.LIZ, ((C358301Ko) obj).LIZ);
    }

    public final int hashCode() {
        List<Object> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareStatusRequest(shareInfos=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C358301Ko() {
        this(new ArrayList());
    }

    public C358301Ko(List<Object> list) {
        this.LIZ = list;
    }
}
