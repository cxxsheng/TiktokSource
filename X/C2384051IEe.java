package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IEe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2384051IEe {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("subtitle")
    public final String LIZIZ;

    @SerializedName("btn_title")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2384051IEe)) {
            return false;
        }
        C2384051IEe c2384051IEe = (C2384051IEe) obj;
        return Intrinsics.areEqual(this.LIZ, c2384051IEe.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2384051IEe.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2384051IEe.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMGroupIncentiveCardItem(title=");
        sb.append(this.LIZ);
        sb.append(", subtitle=");
        sb.append(this.LIZIZ);
        sb.append(", btnTitle=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public C2384051IEe() {
        this(null, null, null);
    }

    public C2384051IEe(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
