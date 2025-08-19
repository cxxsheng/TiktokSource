package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01em, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C428101em {

    @SerializedName("StatusCode")
    public final int LIZ;

    @SerializedName("StatusMessage")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C428101em)) {
            return false;
        }
        C428101em c428101em = (C428101em) obj;
        return this.LIZ == c428101em.LIZ && Intrinsics.areEqual(this.LIZIZ, c428101em.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseResp(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMessage=");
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

    public C428101em(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
