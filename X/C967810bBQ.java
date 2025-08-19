package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bBQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967810bBQ {

    @SerializedName("schema")
    public final String LIZ;

    @SerializedName("trigger_action")
    public final int LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C967810bBQ)) {
            return false;
        }
        C967810bBQ c967810bBQ = (C967810bBQ) obj;
        return Intrinsics.areEqual(this.LIZ, c967810bBQ.LIZ) && this.LIZIZ == c967810bBQ.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxConfig(schema=");
        sb.append(this.LIZ);
        sb.append(", triggerAction=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C967810bBQ() {
        this(null, 0);
    }

    public C967810bBQ(String str, int i) {
        this.LIZ = str;
        this.LIZIZ = i;
    }
}
