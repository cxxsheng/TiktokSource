package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZM8, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZM8 {

    @SerializedName("current_scene")
    public final String LIZ;

    @SerializedName("from_scene")
    public final List<String> LIZIZ;

    @SerializedName("video_limit_time")
    public final long LIZJ;

    @SerializedName("video_limit_tip")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0ZM8)) {
            return false;
        }
        C0ZM8 c0zm8 = (C0ZM8) obj;
        return Intrinsics.areEqual(this.LIZ, c0zm8.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0zm8.LIZIZ) && this.LIZJ == c0zm8.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0zm8.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        int iHashCode2 = list == null ? 0 : list.hashCode();
        long j = this.LIZJ;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.LIZLLL;
        return i + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoCoinTimeLimitData(currentScene=");
        sb.append(this.LIZ);
        sb.append(", fromScene=");
        sb.append(this.LIZIZ);
        sb.append(", videoLimitTime=");
        sb.append(this.LIZJ);
        sb.append(", videoLimitTips=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public final long LIZJ() {
        return this.LIZJ;
    }

    public C0ZM8() {
        this("", new ArrayList(), 0L, "");
    }

    public C0ZM8(String str, List<String> list, long j, String str2) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = j;
        this.LIZLLL = str2;
    }
}
