package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XHQ, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XHQ {

    @SerializedName("business_id")
    public final String LIZ;

    @SerializedName("business_type")
    public final String LIZIZ;

    @SerializedName("data")
    public final C0XXC LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0XHQ)) {
            return false;
        }
        C0XHQ c0xhq = (C0XHQ) obj;
        return Intrinsics.areEqual(this.LIZ, c0xhq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0xhq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0xhq.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        C0XXC c0xxc = this.LIZJ;
        return iHashCode + (c0xxc == null ? 0 : c0xxc.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ItemBean(businessId=");
        sb.append(this.LIZ);
        sb.append(", businessType=");
        sb.append(this.LIZIZ);
        sb.append(", businessData=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0XXC LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C0XHQ() {
        this("", "", null);
    }

    public C0XHQ(String businessId, String businessType, C0XXC c0xxc) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(businessType, "businessType");
        this.LIZ = businessId;
        this.LIZIZ = businessType;
        this.LIZJ = c0xxc;
    }
}
