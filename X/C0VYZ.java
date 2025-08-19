package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VYZ, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VYZ {

    @SerializedName("bind_type")
    public final int LIZ;

    @SerializedName("frequency_day")
    public final long LIZIZ;

    @SerializedName("frequency_times")
    public final long LIZJ;

    @SerializedName("frequency_minutes")
    public final long LIZLLL;

    @SerializedName("request_gap_time")
    public final long LJ;

    @SerializedName("title_text")
    public final String LJFF;

    @SerializedName("bind_phone_http_interceptor_path")
    public final Map<String, String> LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0VYZ)) {
            return false;
        }
        C0VYZ c0vyz = (C0VYZ) obj;
        return this.LIZ == c0vyz.LIZ && this.LIZIZ == c0vyz.LIZIZ && this.LIZJ == c0vyz.LIZJ && this.LIZLLL == c0vyz.LIZLLL && this.LJ == c0vyz.LJ && Intrinsics.areEqual(this.LJFF, c0vyz.LJFF) && Intrinsics.areEqual(this.LJI, c0vyz.LJI);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        long j = this.LIZIZ;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZJ;
        int i3 = (i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LIZLLL;
        int i4 = (i3 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.LJ;
        int i5 = (i4 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        String str = this.LJFF;
        int iHashCode = (i5 + (str == null ? 0 : str.hashCode())) * 31;
        Map<String, String> map = this.LJI;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuideBindPhoneSettings(bindType=");
        sb.append(this.LIZ);
        sb.append(", frequencyDay=");
        sb.append(this.LIZIZ);
        sb.append(", frequencyTimes=");
        sb.append(this.LIZJ);
        sb.append(", frequencyMinutes=");
        sb.append(this.LIZLLL);
        sb.append(", requestGapTime=");
        sb.append(this.LJ);
        sb.append(", titleText=");
        sb.append(this.LJFF);
        sb.append(", interceptorPath=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final long LIZIZ() {
        return this.LIZIZ;
    }

    public final long LIZJ() {
        return this.LIZLLL;
    }

    public final long LIZLLL() {
        return this.LIZJ;
    }

    public final long LJ() {
        return this.LJ;
    }

    public final String LJFF() {
        return this.LJFF;
    }

    public C0VYZ() {
        this(-1, 30L, 5L, 30L, 5L, "根据相关法律法规要求，为防止账号和内容丢失，请绑定手机号码后再使用", MapsKt__MapsKt.mapOf(TuplesKt.to("/aweme/v1/comment/publish/", UGCMonitor.EVENT_COMMENT), TuplesKt.to("/webcast/room/chat/", "livecomment"), TuplesKt.to("/aweme/v1/create/aweme/", "contribute"), TuplesKt.to("/aweme/v2/douplus/order/create/", "dou+")));
    }

    public C0VYZ(int i, long j, long j2, long j3, long j4, String str, Map<String, String> map) {
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = j3;
        this.LJ = j4;
        this.LJFF = str;
        this.LJI = map;
    }
}
