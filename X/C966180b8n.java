package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b8n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966180b8n {

    @SerializedName("results")
    public final List<C1180850gj2> LIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final C966170b8m LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C966180b8n)) {
            return false;
        }
        C966180b8n c966180b8n = (C966180b8n) obj;
        return Intrinsics.areEqual(this.LIZ, c966180b8n.LIZ) && Intrinsics.areEqual(this.LIZIZ, c966180b8n.LIZIZ);
    }

    public final int hashCode() {
        List<C1180850gj2> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        C966170b8m c966170b8m = this.LIZIZ;
        return iHashCode + (c966170b8m != null ? c966170b8m.hashCode() : 0);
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

    public final C966170b8m LIZ() {
        return this.LIZIZ;
    }

    public final List<C1180850gj2> LIZIZ() {
        return this.LIZ;
    }

    public C966180b8n() {
        this(null, null);
    }

    public C966180b8n(List<C1180850gj2> list, C966170b8m c966170b8m) {
        this.LIZ = list;
        this.LIZIZ = c966170b8m;
    }
}
