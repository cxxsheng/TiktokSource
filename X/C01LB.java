package X;

import com.bytedance.ies.ui_for_d.downlaod.DefaultRes;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01LB, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01LB {

    @SerializedName("default-resource")
    public List<DefaultRes> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01LB) && Intrinsics.areEqual(this.LIZ, ((C01LB) obj).LIZ);
    }

    public final int hashCode() {
        List<DefaultRes> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PluginData(defaultRes=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<DefaultRes> LIZ() {
        return this.LIZ;
    }

    public C01LB() {
        this(new ArrayList());
    }

    public C01LB(List<DefaultRes> list) {
        this.LIZ = list;
    }
}
