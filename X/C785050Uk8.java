package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.abtest.FillingType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uk8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C785050Uk8 {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("filling_type")
    public final String LIZIZ;

    @SerializedName("user_max_count")
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C785050Uk8)) {
            return false;
        }
        C785050Uk8 c785050Uk8 = (C785050Uk8) obj;
        return Intrinsics.areEqual(this.LIZ, c785050Uk8.LIZ) && Intrinsics.areEqual(this.LIZIZ, c785050Uk8.LIZIZ) && this.LIZJ == c785050Uk8.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FoldMsgConfig(text=");
        sb.append(this.LIZ);
        sb.append(", fillingType=");
        sb.append(this.LIZIZ);
        sb.append(", userCount=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZJ;
    }

    public C785050Uk8() {
        this(" %s 条折叠消息", FillingType.COUNT.getValue(), 3);
    }

    public C785050Uk8(String str, String str2, int i) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
    }
}
