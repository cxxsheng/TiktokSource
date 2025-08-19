package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uhs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C783650Uhs {

    @SerializedName("business_id")
    public final String LIZ;

    @SerializedName("component_id")
    public final String LIZIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZJ;

    @SerializedName("schema")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C783650Uhs)) {
            return false;
        }
        C783650Uhs c783650Uhs = (C783650Uhs) obj;
        return Intrinsics.areEqual(this.LIZ, c783650Uhs.LIZ) && Intrinsics.areEqual(this.LIZIZ, c783650Uhs.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c783650Uhs.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c783650Uhs.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CaptionInfoStub(businessId=");
        sb.append(this.LIZ);
        sb.append(", componentId=");
        sb.append(this.LIZIZ);
        sb.append(", title=");
        sb.append(this.LIZJ);
        sb.append(", schema=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public C783650Uhs() {
        this(null, null, null, null);
    }

    public C783650Uhs(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
