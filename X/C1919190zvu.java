package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zvu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919190zvu {

    @SerializedName("show_spu_tab")
    public boolean LIZ;

    @SerializedName("spu_tab_schema")
    public String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1919190zvu)) {
            return false;
        }
        C1919190zvu c1919190zvu = (C1919190zvu) obj;
        return this.LIZ == c1919190zvu.LIZ && Intrinsics.areEqual(this.LIZIZ, c1919190zvu.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SpuTabInfo(showSpuTab=");
        sb.append(this.LIZ);
        sb.append(", spuTabSchema=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C1919190zvu() {
        this(false, "");
    }

    public C1919190zvu(boolean z, String str) {
        this.LIZ = z;
        this.LIZIZ = str;
    }
}
