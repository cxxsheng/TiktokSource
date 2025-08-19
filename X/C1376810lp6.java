package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.PitayaTaskInfo;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0lp6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1376810lp6 {
    public double LIZ;
    public double LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public Integer LJ;
    public String LJFF;
    public String LJI;
    public PitayaTaskInfo LJII;
    public String LJIIIIZZ;

    public C1376810lp6() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1376810lp6)) {
            return false;
        }
        C1376810lp6 c1376810lp6 = (C1376810lp6) obj;
        return Double.compare(this.LIZ, c1376810lp6.LIZ) == 0 && Double.compare(this.LIZIZ, c1376810lp6.LIZIZ) == 0 && Intrinsics.areEqual(this.LIZJ, c1376810lp6.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1376810lp6.LIZLLL) && Intrinsics.areEqual(this.LJ, c1376810lp6.LJ) && Intrinsics.areEqual(this.LJFF, c1376810lp6.LJFF) && Intrinsics.areEqual(this.LJI, c1376810lp6.LJI) && Intrinsics.areEqual(this.LJII, c1376810lp6.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1376810lp6.LJIIIIZZ);
    }

    public final int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.LIZ);
        int i = ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32))) * 31;
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.LIZIZ);
        int i2 = (i + ((int) ((jDoubleToLongBits2 >>> 32) ^ jDoubleToLongBits2))) * 31;
        String str = this.LIZJ;
        int iHashCode = (i2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJI;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        PitayaTaskInfo pitayaTaskInfo = this.LJII;
        int iHashCode6 = (iHashCode5 + (pitayaTaskInfo == null ? 0 : pitayaTaskInfo.hashCode())) * 31;
        String str5 = this.LJIIIIZZ;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("F2fGroupRequestParam(longitude=");
        sb.append(this.LIZ);
        sb.append(", latitude=");
        sb.append(this.LIZIZ);
        sb.append(", command=");
        sb.append(this.LIZJ);
        sb.append(", groupId=");
        sb.append(this.LIZLLL);
        sb.append(", enterType=");
        sb.append(this.LJ);
        sb.append(", enterSource=");
        sb.append(this.LJFF);
        sb.append(", taskId=");
        sb.append(this.LJI);
        sb.append(", mango2025TaskInfo=");
        sb.append(this.LJII);
        sb.append(", commandType=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JsonObject LIZ() {
        boolean z;
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("longitude", Double.valueOf(this.LIZ));
        jsonObject.addProperty("latitude", Double.valueOf(this.LIZIZ));
        String str = this.LIZJ;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        String str2 = "";
        if (!z) {
            String str3 = this.LIZJ;
            if (str3 == null) {
                str3 = "";
            }
            jsonObject.addProperty(MiPushCommandMessage.KEY_COMMAND, str3);
        }
        String str4 = this.LIZLLL;
        if (str4 != null && !StringsKt__StringsKt.isBlank(str4)) {
            String str5 = this.LIZLLL;
            if (str5 != null) {
                str2 = str5;
            }
            jsonObject.addProperty("group_id", str2);
        }
        return jsonObject;
    }

    public C1376810lp6(int i) {
        this.LIZ = 0.0d;
        this.LIZIZ = 0.0d;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = null;
    }
}
