package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0U8w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C771710U8w {

    @SerializedName("key")
    public final String LIZ;

    @SerializedName("name")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C771710U8w)) {
            return false;
        }
        C771710U8w c771710U8w = (C771710U8w) obj;
        return Intrinsics.areEqual(this.LIZ, c771710U8w.LIZ) && Intrinsics.areEqual(this.LIZIZ, c771710U8w.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CategoryBean(key=");
        sb.append(this.LIZ);
        sb.append(", name=");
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

    public C771710U8w(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
