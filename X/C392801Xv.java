package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Xv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C392801Xv {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("subtitle")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C392801Xv)) {
            return false;
        }
        C392801Xv c392801Xv = (C392801Xv) obj;
        return Intrinsics.areEqual(this.LIZ, c392801Xv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c392801Xv.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AllowanceGuideMaskCondition(title=");
        sb.append(this.LIZ);
        sb.append(", subTitle=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C392801Xv() {
        this(null, null);
    }

    public C392801Xv(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
