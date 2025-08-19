package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UnK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C787030UnK {

    @SerializedName("schema")
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final HashMap<String, String> LIZIZ;

    @SerializedName("activity_id")
    public final String LIZJ;

    @SerializedName("activity_type")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C787030UnK)) {
            return false;
        }
        C787030UnK c787030UnK = (C787030UnK) obj;
        return Intrinsics.areEqual(this.LIZ, c787030UnK.LIZ) && Intrinsics.areEqual(this.LIZIZ, c787030UnK.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c787030UnK.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c787030UnK.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        HashMap<String, String> map = this.LIZIZ;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FacialGuessOutShareInfo(schema=");
        sb.append(this.LIZ);
        sb.append(", ext=");
        sb.append(this.LIZIZ);
        sb.append(", activityId=");
        sb.append(this.LIZJ);
        sb.append(", activityType=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final HashMap<String, String> LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public C787030UnK() {
        this(null, null, null, null);
    }

    public C787030UnK(String str, HashMap<String, String> map, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = map;
        this.LIZJ = str2;
        this.LIZLLL = str3;
    }
}
