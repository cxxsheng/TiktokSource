package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* renamed from: X.0thE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1679450thE {
    public static final C1679470thG LJIIJJI = new Object() { // from class: X.0thG
    };

    @SerializedName(Constants.APP_ID)
    public int LIZ;

    @SerializedName(PushMessageHelper.MESSAGE_TYPE)
    public int LIZIZ;

    @SerializedName("device_id")
    public long LIZJ;

    @SerializedName("device_type")
    public int LIZLLL;

    @SerializedName("to_device_id")
    public long LJ;

    @SerializedName("to_device_type")
    public int LJFF;

    @SerializedName("user_id")
    public long LJI;

    @SerializedName("expiry_time")
    public long LJII;

    @SerializedName("continuation_info")
    public C1679460thF LJIIIIZZ;

    @SerializedName("point_data")
    public String LJIIIZ;

    @SerializedName("room_schema")
    public String LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1679450thE)) {
            return false;
        }
        C1679450thE c1679450thE = (C1679450thE) obj;
        return this.LIZ == c1679450thE.LIZ && this.LIZIZ == c1679450thE.LIZIZ && this.LIZJ == c1679450thE.LIZJ && this.LIZLLL == c1679450thE.LIZLLL && this.LJ == c1679450thE.LJ && this.LJFF == c1679450thE.LJFF && this.LJI == c1679450thE.LJI && this.LJII == c1679450thE.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c1679450thE.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1679450thE.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1679450thE.LJIIJ);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        long j = this.LIZJ;
        int i2 = (((i + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZLLL) * 31;
        long j2 = this.LJ;
        int i3 = (((i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.LJFF) * 31;
        long j3 = this.LJI;
        int i4 = (i3 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.LJII;
        int i5 = (i4 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        C1679460thF c1679460thF = this.LJIIIIZZ;
        int iHashCode = (i5 + (c1679460thF == null ? 0 : c1679460thF.hashCode())) * 31;
        String str = this.LJIIIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJIIJ;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return "MultiDeviceResumeLongConnectData(appId=" + this.LIZ + ", messageType=" + this.LIZIZ + ", deviceId=" + this.LIZJ + ", deviceType=" + this.LIZLLL + ", toDeviceId=" + this.LJ + ", toDeviceType=" + this.LJFF + ", userId=" + this.LJI + ", expiryTime=" + this.LJII + ", sampleItemInfo=" + this.LJIIIIZZ + ", pointData=" + this.LJIIIZ + ", roomSchema=" + this.LJIIJ + ')';
    }

    public final long LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LJIIIZ;
    }

    public final String LJ() {
        return this.LJIIJ;
    }

    public final C1679460thF LJFF() {
        return this.LJIIIIZZ;
    }

    public final int LJI() {
        return this.LJFF;
    }

    public final long LJII() {
        return this.LJI;
    }

    public C1679450thE() {
        this(AppContextManager.INSTANCE.getAppId(), 0, 0L, 0, 0L, 0, 0L, 0L, null, null, null);
    }

    public final byte[] LJIIIIZZ() {
        String json = GsonProtectorUtils.toJson(GsonUtil.getGson(), this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        byte[] bytes = json.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return bytes;
    }

    public C1679450thE(int i, int i2, long j, int i3, long j2, int i4, long j3, long j4, C1679460thF c1679460thF, String str, String str2) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = j;
        this.LIZLLL = i3;
        this.LJ = j2;
        this.LJFF = i4;
        this.LJI = j3;
        this.LJII = j4;
        this.LJIIIIZZ = c1679460thF;
        this.LJIIIZ = str;
        this.LJIIJ = str2;
    }
}
