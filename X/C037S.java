package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.037S, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C037S {

    @SerializedName("cur_ts")
    public Long LIZ;

    @SerializedName("template_unread")
    public List<C1022270cbG> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C037S)) {
            return false;
        }
        C037S c037s = (C037S) obj;
        return Intrinsics.areEqual(this.LIZ, c037s.LIZ) && Intrinsics.areEqual(this.LIZIZ, c037s.LIZIZ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        List<C1022270cbG> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TemplateCountStruct(curTs=");
        sb.append(this.LIZ);
        sb.append(", unreadTemplateList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZ;
    }

    public final List<C1022270cbG> LIZIZ() {
        return this.LIZIZ;
    }

    public C037S() {
        this(null, null);
    }

    public C037S(Long l, List<C1022270cbG> list) {
        this.LIZ = l;
        this.LIZIZ = list;
    }
}
