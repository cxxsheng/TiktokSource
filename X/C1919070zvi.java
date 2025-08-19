package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zvi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1919070zvi {

    @SerializedName("subtitle")
    public final String LIZ;

    @SerializedName("need_icon")
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1919070zvi)) {
            return false;
        }
        C1919070zvi c1919070zvi = (C1919070zvi) obj;
        return Intrinsics.areEqual(this.LIZ, c1919070zvi.LIZ) && this.LIZIZ == c1919070zvi.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BgPlayCopyRightEntranceConfig(_subtitle=");
        sb.append(this.LIZ);
        sb.append(", needIcon=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        String str = this.LIZ;
        if (str == null) {
            return "";
        }
        return str;
    }

    public C1919070zvi() {
        this("当前作品暂不支持", false);
    }

    public C1919070zvi(String str) {
        this(str, false);
    }

    public C1919070zvi(String str, boolean z) {
        this.LIZ = str;
        this.LIZIZ = z;
    }
}
