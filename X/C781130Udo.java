package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Udo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C781130Udo {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("timer_upload_interval")
    public final long LIZIZ;

    @SerializedName("upload_types")
    public final List<Integer> LIZJ;

    @SerializedName("enable_timer")
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C781130Udo)) {
            return false;
        }
        C781130Udo c781130Udo = (C781130Udo) obj;
        return this.LIZ == c781130Udo.LIZ && this.LIZIZ == c781130Udo.LIZIZ && Intrinsics.areEqual(this.LIZJ, c781130Udo.LIZJ) && this.LIZLLL == c781130Udo.LIZLLL;
    }

    public final int hashCode() {
        int i = this.LIZ ? 1231 : 1237;
        long j = this.LIZIZ;
        int i2 = ((i * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        List<Integer> list = this.LIZJ;
        return ((i2 + (list == null ? 0 : list.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyC2FeedMemoryDetailUploadConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", timerUploadInterval=");
        sb.append(this.LIZIZ);
        sb.append(", uploadTypes=");
        sb.append(this.LIZJ);
        sb.append(", enableTimer=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZLLL;
    }

    public final long LIZJ() {
        return this.LIZIZ;
    }

    public final List<Integer> LIZLLL() {
        return this.LIZJ;
    }

    public C781130Udo() {
        this(false, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 13, 14, 15, 16, 17, 18}), false);
    }

    public C781130Udo(boolean z, long j, List<Integer> list, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = list;
        this.LIZLLL = z2;
    }
}
