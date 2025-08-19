package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01cv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C416601cv {

    @SerializedName("data")
    public final C416701cw LIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final C416501cu LIZIZ;

    @SerializedName("status_code")
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C416601cv)) {
            return false;
        }
        C416601cv c416601cv = (C416601cv) obj;
        return Intrinsics.areEqual(this.LIZ, c416601cv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c416601cv.LIZIZ) && this.LIZJ == c416601cv.LIZJ;
    }

    public final int hashCode() {
        C416701cw c416701cw = this.LIZ;
        int iHashCode = (c416701cw == null ? 0 : c416701cw.hashCode()) * 31;
        C416501cu c416501cu = this.LIZIZ;
        return ((iHashCode + (c416501cu != null ? c416501cu.hashCode() : 0)) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EdgeBubbleResponse(data=");
        sb.append(this.LIZ);
        sb.append(", extra=");
        sb.append(this.LIZIZ);
        sb.append(", statusCode=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C416701cw LIZ() {
        return this.LIZ;
    }

    public C416601cv() {
        this(new C416701cw(new C1107540eon("drag", "", 3)), new C416501cu(0L), 0);
    }

    public C416601cv(C416701cw c416701cw, C416501cu c416501cu, int i) {
        this.LIZ = c416701cw;
        this.LIZIZ = c416501cu;
        this.LIZJ = i;
    }
}
