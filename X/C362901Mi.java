package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Mi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C362901Mi {

    @SerializedName("origin_enter_froms")
    public final String[] LIZ;

    @SerializedName("fixed_enter_from")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C362901Mi)) {
            return false;
        }
        C362901Mi c362901Mi = (C362901Mi) obj;
        return Intrinsics.areEqual(this.LIZ, c362901Mi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c362901Mi.LIZIZ);
    }

    public final int hashCode() {
        String[] strArr = this.LIZ;
        int iHashCode = (strArr == null ? 0 : Arrays.hashCode(strArr)) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterFromEntity(originEnterFroms=");
        sb.append(Arrays.toString(this.LIZ));
        sb.append(", fixedEnterFrom=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String[] LIZIZ() {
        return this.LIZ;
    }

    public C362901Mi() {
        this(null, null);
    }

    public C362901Mi(String[] strArr, String str) {
        this.LIZ = strArr;
        this.LIZIZ = str;
    }
}
