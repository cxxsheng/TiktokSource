package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Udp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C781140Udp {

    @SerializedName("jx_clean_model_enable")
    public final boolean LIZ;

    @SerializedName("jx_clean_model_dismiss_time")
    public final long LIZIZ;

    @SerializedName("jx_clean_model_enter_from_list")
    public final List<String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C781140Udp)) {
            return false;
        }
        C781140Udp c781140Udp = (C781140Udp) obj;
        return this.LIZ == c781140Udp.LIZ && this.LIZIZ == c781140Udp.LIZIZ && Intrinsics.areEqual(this.LIZJ, c781140Udp.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ ? 1231 : 1237;
        long j = this.LIZIZ;
        int i2 = ((i * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        List<String> list = this.LIZJ;
        return i2 + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JXCleanModeConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", dismissTime=");
        sb.append(this.LIZIZ);
        sb.append(", eventTypeList=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZJ;
    }

    public C781140Udp() {
        this(false, PageSessionHandleDelay.DEFAULT, null);
    }

    public C781140Udp(boolean z, long j, List<String> list) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = list;
    }
}
