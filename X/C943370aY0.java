package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aY0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C943370aY0 {

    @SerializedName("err_no")
    public final int LIZ;

    @SerializedName("err_tips")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C943370aY0)) {
            return false;
        }
        C943370aY0 c943370aY0 = (C943370aY0) obj;
        return this.LIZ == c943370aY0.LIZ && Intrinsics.areEqual(this.LIZIZ, c943370aY0.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LuckyBagPositionResponse(errorNumber=");
        sb.append(this.LIZ);
        sb.append(", errorTips=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C943370aY0() {
        this(-1, null);
    }

    public final boolean LIZJ() {
        if (this.LIZ == 0) {
            return true;
        }
        return false;
    }

    public C943370aY0(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
