package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XPQ, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XPQ extends C0XPP {

    @SerializedName("req_business_id")
    public final String LIZIZ;

    @SerializedName(MiPushCommandMessage.KEY_REASON)
    public final String LIZJ;

    @SerializedName("im_plus_refactor")
    public final int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0XPQ)) {
            return false;
        }
        C0XPQ c0xpq = (C0XPQ) obj;
        return Intrinsics.areEqual(this.LIZIZ, c0xpq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0xpq.LIZJ) && this.LIZLLL == c0xpq.LIZLLL;
    }

    public final int hashCode() {
        String str = this.LIZIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZJ;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SideBarBody(reqByBusinessId=");
        sb.append(this.LIZIZ);
        sb.append(", reason=");
        sb.append(this.LIZJ);
        sb.append(", imPlusRefactor=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0XPQ() {
        this(null, null, 0);
    }

    public C0XPQ(String str, String str2, int i) {
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = i;
    }
}
