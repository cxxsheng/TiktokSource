package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xTO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1824630xTO {

    @SerializedName("living")
    public final C1824650xTQ LIZ;

    @SerializedName("voip")
    public final C1824650xTQ LIZIZ;

    @SerializedName("format_live")
    public final C1824650xTQ LIZJ;

    @SerializedName("format_voice_chat")
    public final C1824650xTQ LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1824630xTO)) {
            return false;
        }
        C1824630xTO c1824630xTO = (C1824630xTO) obj;
        return Intrinsics.areEqual(this.LIZ, c1824630xTO.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1824630xTO.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1824630xTO.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1824630xTO.LIZLLL);
    }

    public final int hashCode() {
        C1824650xTQ c1824650xTQ = this.LIZ;
        int iHashCode = (c1824650xTQ == null ? 0 : c1824650xTQ.hashCode()) * 31;
        C1824650xTQ c1824650xTQ2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c1824650xTQ2 == null ? 0 : c1824650xTQ2.hashCode())) * 31;
        C1824650xTQ c1824650xTQ3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c1824650xTQ3 == null ? 0 : c1824650xTQ3.hashCode())) * 31;
        C1824650xTQ c1824650xTQ4 = this.LIZLLL;
        return iHashCode3 + (c1824650xTQ4 != null ? c1824650xTQ4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BusyDialogConfig(living=");
        sb.append(this.LIZ);
        sb.append(", voip=");
        sb.append(this.LIZIZ);
        sb.append(", formatLive=");
        sb.append(this.LIZJ);
        sb.append(", formatVoiceChat=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1824650xTQ LIZ() {
        return this.LIZJ;
    }

    public final C1824650xTQ LIZIZ() {
        return this.LIZLLL;
    }

    public final C1824650xTQ LIZJ() {
        return this.LIZ;
    }

    public final C1824650xTQ LIZLLL() {
        return this.LIZIZ;
    }

    public C1824630xTO(C1824650xTQ c1824650xTQ, C1824650xTQ c1824650xTQ2, C1824650xTQ c1824650xTQ3, C1824650xTQ c1824650xTQ4) {
        this.LIZ = c1824650xTQ;
        this.LIZIZ = c1824650xTQ2;
        this.LIZJ = c1824650xTQ3;
        this.LIZLLL = c1824650xTQ4;
    }
}
