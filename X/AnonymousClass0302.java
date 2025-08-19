package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0302, reason: invalid class name */
/* loaded from: classes12.dex */
public final class AnonymousClass0302 {

    @SerializedName("group_name")
    public final String LIZ;

    @SerializedName("unload_component_factory_list")
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass0302)) {
            return false;
        }
        AnonymousClass0302 anonymousClass0302 = (AnonymousClass0302) obj;
        return Intrinsics.areEqual(this.LIZ, anonymousClass0302.LIZ) && Intrinsics.areEqual(this.LIZIZ, anonymousClass0302.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UnLoadTetrisGroup(groupName=");
        sb.append(this.LIZ);
        sb.append(", unLoadComponentFactoryList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public AnonymousClass0302() {
        this(null, null);
    }

    public AnonymousClass0302(String str, List<String> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
