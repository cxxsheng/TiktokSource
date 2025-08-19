package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01fm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C434301fm {

    @SerializedName("name")
    public final String LIZ;

    @SerializedName("type")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C434301fm)) {
            return false;
        }
        C434301fm c434301fm = (C434301fm) obj;
        return Intrinsics.areEqual(this.LIZ, c434301fm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c434301fm.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxConfigKV(name=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C434301fm() {
        this(null, null);
    }

    public C434301fm(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
