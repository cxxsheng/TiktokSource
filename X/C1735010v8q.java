package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v8q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1735010v8q {

    @SerializedName("to_uid")
    public final String LIZ;

    @SerializedName("sec_time")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1735010v8q)) {
            return false;
        }
        C1735010v8q c1735010v8q = (C1735010v8q) obj;
        return Intrinsics.areEqual(this.LIZ, c1735010v8q.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1735010v8q.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LightMsgUserInfo(toUid=");
        sb.append(this.LIZ);
        sb.append(", sendTime=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C1735010v8q(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
