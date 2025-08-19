package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0azX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C960440azX {

    @SerializedName("darkAvatar")
    public String LIZ;

    @SerializedName("avatar")
    public String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C960440azX)) {
            return false;
        }
        C960440azX c960440azX = (C960440azX) obj;
        return Intrinsics.areEqual(this.LIZ, c960440azX.LIZ) && Intrinsics.areEqual(this.LIZIZ, c960440azX.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BottomSourceInfo(darkAvatar=");
        sb.append(this.LIZ);
        sb.append(", avatar=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C960440azX() {
        this(null, null);
    }

    public C960440azX(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
