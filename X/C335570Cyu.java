package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cyu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C335570Cyu {

    @SerializedName("pre_page_click_start")
    public final Long LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C335570Cyu) && Intrinsics.areEqual(this.LIZ, ((C335570Cyu) obj).LIZ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        if (l == null) {
            return 0;
        }
        return l.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECPerformanceData(prePageClickTime=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZ;
    }

    public C335570Cyu() {
        this(null);
    }

    public C335570Cyu(Long l) {
        this.LIZ = l;
    }
}
