package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Sp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C634002Sp {

    @SerializedName("activities")
    public final List<C787020UnJ> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C634002Sp) && Intrinsics.areEqual(this.LIZ, ((C634002Sp) obj).LIZ);
    }

    public final int hashCode() {
        List<C787020UnJ> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TaskConfigList(activities=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C787020UnJ> LIZ() {
        return this.LIZ;
    }

    public C634002Sp() {
        this(new ArrayList());
    }

    public C634002Sp(List<C787020UnJ> list) {
        this.LIZ = list;
    }
}
