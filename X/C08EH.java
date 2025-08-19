package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08EH, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08EH {

    @SerializedName("code")
    public final long LIZ;

    @SerializedName("msg")
    public final String LIZIZ;

    @SerializedName("data")
    public final C08EI LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C08EH)) {
            return false;
        }
        C08EH c08eh = (C08EH) obj;
        return this.LIZ == c08eh.LIZ && Intrinsics.areEqual(this.LIZIZ, c08eh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c08eh.LIZJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        C08EI c08ei = this.LIZJ;
        return iHashCode + (c08ei != null ? c08ei.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MarketingWidgetGuideResponse(code=");
        sb.append(this.LIZ);
        sb.append(", msg=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C08EI LIZ() {
        return this.LIZJ;
    }

    public C08EH() {
        this(-1L, null, null);
    }

    public C08EH(long j, String str, C08EI c08ei) {
        this.LIZ = j;
        this.LIZIZ = str;
        this.LIZJ = c08ei;
    }
}
