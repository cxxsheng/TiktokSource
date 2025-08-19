package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AvI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C282370AvI {

    @SerializedName("icon")
    public String LIZ;

    @SerializedName("feed_url")
    public String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C282370AvI)) {
            return false;
        }
        C282370AvI c282370AvI = (C282370AvI) obj;
        return Intrinsics.areEqual(this.LIZ, c282370AvI.LIZ) && Intrinsics.areEqual(this.LIZIZ, c282370AvI.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveEntranceConfig(icon=");
        sb.append(this.LIZ);
        sb.append(", feedUrl=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C282370AvI() {
        this(null, "");
    }

    public C282370AvI(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
