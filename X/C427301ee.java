package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01ee, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C427301ee {

    @SerializedName("StatusCode")
    public final int LIZ;

    @SerializedName("StatusMessage")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C427301ee)) {
            return false;
        }
        C427301ee c427301ee = (C427301ee) obj;
        return this.LIZ == c427301ee.LIZ && Intrinsics.areEqual(this.LIZIZ, c427301ee.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseResp(StatusCode=");
        sb.append(this.LIZ);
        sb.append(", StatusMessage=");
        sb.append((Object) this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C427301ee(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
