package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MkX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C581460MkX {

    @SerializedName("method")
    public final String LIZ;

    @SerializedName("times")
    public final int LIZIZ;

    @SerializedName("hit_threshold")
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C581460MkX)) {
            return false;
        }
        C581460MkX c581460MkX = (C581460MkX) obj;
        return Intrinsics.areEqual(this.LIZ, c581460MkX.LIZ) && this.LIZIZ == c581460MkX.LIZIZ && this.LIZJ == c581460MkX.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SmartAssistantMessageTips(method=");
        sb.append(this.LIZ);
        sb.append(", times=");
        sb.append(this.LIZIZ);
        sb.append(", hitThreshold=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public C581460MkX() {
        this(null, 0, 0);
    }

    public C581460MkX(String str, int i, int i2) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
