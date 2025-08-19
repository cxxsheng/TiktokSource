package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zxR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1920140zxR {

    @SerializedName("message_tab")
    public C1920120zxP LIZ;

    @SerializedName("notice")
    public C1920130zxQ LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1920140zxR)) {
            return false;
        }
        C1920140zxR c1920140zxR = (C1920140zxR) obj;
        return Intrinsics.areEqual(this.LIZ, c1920140zxR.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1920140zxR.LIZIZ);
    }

    public final int hashCode() {
        C1920120zxP c1920120zxP = this.LIZ;
        int iHashCode = (c1920120zxP == null ? 0 : c1920120zxP.hashCode()) * 31;
        C1920130zxQ c1920130zxQ = this.LIZIZ;
        return iHashCode + (c1920130zxQ != null ? c1920130zxQ.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(msgTabConfig=");
        sb.append(this.LIZ);
        sb.append(", noticeListConfig=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1920120zxP LIZ() {
        return this.LIZ;
    }

    public final C1920130zxQ LIZIZ() {
        return this.LIZIZ;
    }

    public C1920140zxR() {
        this(null, null);
    }

    public C1920140zxR(C1920120zxP c1920120zxP, C1920130zxQ c1920130zxQ) {
        this.LIZ = c1920120zxP;
        this.LIZIZ = c1920130zxQ;
    }
}
