package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b8k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966150b8k {

    @SerializedName("results")
    public final List<C1180840gj1> LIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final C966160b8l LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C966150b8k)) {
            return false;
        }
        C966150b8k c966150b8k = (C966150b8k) obj;
        return Intrinsics.areEqual(this.LIZ, c966150b8k.LIZ) && Intrinsics.areEqual(this.LIZIZ, c966150b8k.LIZIZ);
    }

    public final int hashCode() {
        List<C1180840gj1> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        C966160b8l c966160b8l = this.LIZIZ;
        return iHashCode + (c966160b8l != null ? c966160b8l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SAMIResultsData(results=");
        sb.append(this.LIZ);
        sb.append(", extra=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C966160b8l LIZ() {
        return this.LIZIZ;
    }

    public final List<C1180840gj1> LIZIZ() {
        return this.LIZ;
    }

    public C966150b8k() {
        this(null, null);
    }

    public C966150b8k(List<C1180840gj1> list, C966160b8l c966160b8l) {
        this.LIZ = list;
        this.LIZIZ = c966160b8l;
    }
}
