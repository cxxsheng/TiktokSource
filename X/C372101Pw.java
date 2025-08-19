package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Pw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C372101Pw {

    @SerializedName("intercept_id_list")
    public final List<String> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C372101Pw) && Intrinsics.areEqual(this.LIZ, ((C372101Pw) obj).LIZ);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SnackBarGlobalInterceptConfig(interceptIdList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZ;
    }

    public C372101Pw() {
        this(null);
    }

    public C372101Pw(List<String> list) {
        this.LIZ = list;
    }
}
