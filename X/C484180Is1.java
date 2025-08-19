package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Is1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C484180Is1 {

    @SerializedName("is_open_mock")
    public final boolean LIZ;

    @SerializedName("mock_cloud_ws_port")
    public final int LIZIZ;

    @SerializedName("game_app_id")
    public final String LIZJ;

    @SerializedName("mock_cloud_ws_ip")
    public final String LIZLLL;

    @SerializedName("tt_start_delay_time_mil")
    public final int LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C484180Is1)) {
            return false;
        }
        C484180Is1 c484180Is1 = (C484180Is1) obj;
        return this.LIZ == c484180Is1.LIZ && this.LIZIZ == c484180Is1.LIZIZ && Intrinsics.areEqual(this.LIZJ, c484180Is1.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c484180Is1.LIZLLL) && this.LJ == c484180Is1.LJ;
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MockCloudConfig(isOpenMock=");
        sb.append(this.LIZ);
        sb.append(", mockCloudWsPort=");
        sb.append(this.LIZIZ);
        sb.append(", gameAppId=");
        sb.append(this.LIZJ);
        sb.append(", mockCloudWsIp=");
        sb.append(this.LIZLLL);
        sb.append(", scStartDelayTimeMil=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LJ;
    }

    public final boolean LJ() {
        return this.LIZ;
    }

    public C484180Is1(boolean z, int i, String str, String str2, int i2) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = i2;
    }
}
