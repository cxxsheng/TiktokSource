package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CxS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C334670CxS {
    public static final /* synthetic */ int LIZJ = 0;

    @SerializedName("url")
    public final String LIZ;

    @SerializedName("entrance_info")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C334670CxS)) {
            return false;
        }
        C334670CxS c334670CxS = (C334670CxS) obj;
        return Intrinsics.areEqual(this.LIZ, c334670CxS.LIZ) && Intrinsics.areEqual(this.LIZIZ, c334670CxS.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PDPTradeInClickParams(url=");
        sb.append(this.LIZ);
        sb.append(", entranceInfo=");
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

    public C334670CxS() {
        this(null, null);
    }

    public C334670CxS(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
