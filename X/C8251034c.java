package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.034c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8251034c {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("list")
    public final List<AnonymousClass0302> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8251034c)) {
            return false;
        }
        C8251034c c8251034c = (C8251034c) obj;
        return this.LIZ == c8251034c.LIZ && Intrinsics.areEqual(this.LIZIZ, c8251034c.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<AnonymousClass0302> list = this.LIZIZ;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UnLoadTetrisComponentList(enable=");
        sb.append(this.LIZ);
        sb.append(", list=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final List<AnonymousClass0302> LIZIZ() {
        return this.LIZIZ;
    }

    public C8251034c() {
        this(false, null);
    }

    public C8251034c(boolean z, List<AnonymousClass0302> list) {
        this.LIZ = z;
        this.LIZIZ = list;
    }
}
