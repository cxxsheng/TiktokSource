package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0V9S, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0V9S {

    @SerializedName("message")
    public final String LIZ;

    @SerializedName("data")
    public final C0V9R LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0V9S)) {
            return false;
        }
        C0V9S c0v9s = (C0V9S) obj;
        return Intrinsics.areEqual(this.LIZ, c0v9s.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0v9s.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C0V9R c0v9r = this.LIZIZ;
        return iHashCode + (c0v9r == null ? 0 : c0v9r.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PhoneNumCheckResult(message=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0V9R LIZ() {
        return this.LIZIZ;
    }

    public C0V9S() {
        this("", null);
    }

    public C0V9S(String message, C0V9R c0v9r) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZ = message;
        this.LIZIZ = c0v9r;
    }
}
