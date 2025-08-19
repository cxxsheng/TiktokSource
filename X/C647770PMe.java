package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PMe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C647770PMe {

    @SerializedName("rtc_room_id")
    public String LIZ;

    @SerializedName("rtc_user_id")
    public String LIZIZ;

    @SerializedName("need_mix_stream")
    public boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C647770PMe)) {
            return false;
        }
        C647770PMe c647770PMe = (C647770PMe) obj;
        return Intrinsics.areEqual(this.LIZ, c647770PMe.LIZ) && Intrinsics.areEqual(this.LIZIZ, c647770PMe.LIZIZ) && this.LIZJ == c647770PMe.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OrderSingAvatarCloudGameRtcInfo(rtcRoomId=");
        sb.append(this.LIZ);
        sb.append(", rtcUserId=");
        sb.append(this.LIZIZ);
        sb.append(", needMixStream=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C647770PMe() {
        this(null, null, false);
    }

    public final void LIZJ(boolean z) {
        this.LIZJ = z;
    }

    public final void LIZLLL(String str) {
        this.LIZ = str;
    }

    public final void LJ(String str) {
        this.LIZIZ = str;
    }

    public C647770PMe(String str, String str2, boolean z) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = z;
    }
}
