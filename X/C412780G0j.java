package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G0j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C412780G0j {

    @SerializedName("results")
    public final List<C1180860gj3> LIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final C412770G0i LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C412780G0j)) {
            return false;
        }
        C412780G0j c412780G0j = (C412780G0j) obj;
        return Intrinsics.areEqual(this.LIZ, c412780G0j.LIZ) && Intrinsics.areEqual(this.LIZIZ, c412780G0j.LIZIZ);
    }

    public final int hashCode() {
        List<C1180860gj3> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        C412770G0i c412770G0i = this.LIZIZ;
        return iHashCode + (c412770G0i != null ? c412770G0i.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AsrResultsData(results=");
        sb.append(this.LIZ);
        sb.append(", extra=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C412770G0i LIZ() {
        return this.LIZIZ;
    }

    public final List<C1180860gj3> LIZIZ() {
        return this.LIZ;
    }

    public C412780G0j() {
        this(null, null);
    }

    public C412780G0j(List<C1180860gj3> list, C412770G0i c412770G0i) {
        this.LIZ = list;
        this.LIZIZ = c412770G0i;
    }
}
