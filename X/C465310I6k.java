package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0I6k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C465310I6k {
    public final C1552090qNo LIZ;
    public final C1552080qNn LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C465310I6k)) {
            return false;
        }
        C465310I6k c465310I6k = (C465310I6k) obj;
        return Intrinsics.areEqual(this.LIZ, c465310I6k.LIZ) && Intrinsics.areEqual(this.LIZIZ, c465310I6k.LIZIZ);
    }

    public final int hashCode() {
        C1552090qNo c1552090qNo = this.LIZ;
        int iHashCode = (c1552090qNo == null ? 0 : c1552090qNo.hashCode()) * 31;
        C1552080qNn c1552080qNn = this.LIZIZ;
        return iHashCode + (c1552080qNn != null ? c1552080qNn.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JsRequestAndResponse(jsRequest=");
        sb.append(this.LIZ);
        sb.append(", jsResponse=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C465310I6k(C1552090qNo c1552090qNo, C1552080qNn c1552080qNn) {
        this.LIZ = c1552090qNo;
        this.LIZIZ = c1552080qNn;
    }
}
