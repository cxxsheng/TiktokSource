package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bAQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967190bAQ {

    @SerializedName("im_info")
    public C967180bAP LIZ;

    @SerializedName("share_info")
    public C1484250ocO LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C967190bAQ)) {
            return false;
        }
        C967190bAQ c967190bAQ = (C967190bAQ) obj;
        return Intrinsics.areEqual(this.LIZ, c967190bAQ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c967190bAQ.LIZIZ);
    }

    public final int hashCode() {
        C967180bAP c967180bAP = this.LIZ;
        int iHashCode = (c967180bAP == null ? 0 : c967180bAP.hashCode()) * 31;
        C1484250ocO c1484250ocO = this.LIZIZ;
        return iHashCode + (c1484250ocO != null ? c1484250ocO.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveLifeShareModel(imInfo=");
        sb.append(this.LIZ);
        sb.append(", shareInfo=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C967180bAP LIZ() {
        return this.LIZ;
    }

    public final C1484250ocO LIZIZ() {
        return this.LIZIZ;
    }

    public C967190bAQ(C967180bAP c967180bAP, C1484250ocO c1484250ocO) {
        this.LIZ = c967180bAP;
        this.LIZIZ = c1484250ocO;
    }
}
