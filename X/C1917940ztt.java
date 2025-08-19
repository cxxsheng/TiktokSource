package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ztt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1917940ztt {

    @SerializedName("strategy")
    public final int LIZ;

    @SerializedName("max_delay_time_config")
    public final C1917950ztu LIZIZ;

    @SerializedName("extra_delay_time_config")
    public final C1917950ztu LIZJ;

    @SerializedName("interval_timeout_config")
    public final C1917950ztu LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1917940ztt)) {
            return false;
        }
        C1917940ztt c1917940ztt = (C1917940ztt) obj;
        return this.LIZ == c1917940ztt.LIZ && Intrinsics.areEqual(this.LIZIZ, c1917940ztt.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1917940ztt.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1917940ztt.LIZLLL);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        C1917950ztu c1917950ztu = this.LIZIZ;
        int iHashCode = (i + (c1917950ztu == null ? 0 : c1917950ztu.hashCode())) * 31;
        C1917950ztu c1917950ztu2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (c1917950ztu2 == null ? 0 : c1917950ztu2.hashCode())) * 31;
        C1917950ztu c1917950ztu3 = this.LIZLLL;
        return iHashCode2 + (c1917950ztu3 != null ? c1917950ztu3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DelayStrategyConfig(strategy=");
        sb.append(this.LIZ);
        sb.append(", maxDelayTimeConfig=");
        sb.append(this.LIZIZ);
        sb.append(", extraDelayTimeConfig=");
        sb.append(this.LIZJ);
        sb.append(", intervalUpdateTimeOutConfig=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1917940ztt() {
        this(0, null, null, null);
    }

    public final long LIZ(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return PageSessionHandleDelay.DEFAULT;
                    }
                    C1917950ztu c1917950ztu = this.LIZIZ;
                    if (c1917950ztu != null) {
                        return c1917950ztu.LIZ();
                    }
                    return 1500L;
                }
                C1917950ztu c1917950ztu2 = this.LIZIZ;
                if (c1917950ztu2 != null) {
                    return c1917950ztu2.LIZIZ();
                }
                return 2000L;
            }
            C1917950ztu c1917950ztu3 = this.LIZIZ;
            if (c1917950ztu3 == null) {
                return PageSessionHandleDelay.DEFAULT;
            }
            return c1917950ztu3.LIZLLL();
        }
        C1917950ztu c1917950ztu4 = this.LIZIZ;
        if (c1917950ztu4 == null) {
            return PageSessionHandleDelay.DEFAULT;
        }
        return c1917950ztu4.LJ();
    }

    public final long LIZIZ(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return 0L;
                    }
                    C1917950ztu c1917950ztu = this.LIZLLL;
                    if (c1917950ztu != null) {
                        return c1917950ztu.LIZ();
                    }
                    return 500L;
                }
                C1917950ztu c1917950ztu2 = this.LIZLLL;
                if (c1917950ztu2 != null) {
                    return c1917950ztu2.LIZIZ();
                }
                return 600L;
            }
            C1917950ztu c1917950ztu3 = this.LIZLLL;
            if (c1917950ztu3 == null) {
                return 800L;
            }
            return c1917950ztu3.LIZLLL();
        }
        C1917950ztu c1917950ztu4 = this.LIZLLL;
        if (c1917950ztu4 == null) {
            return 800L;
        }
        return c1917950ztu4.LJ();
    }

    public C1917940ztt(int i, C1917950ztu c1917950ztu, C1917950ztu c1917950ztu2, C1917950ztu c1917950ztu3) {
        this.LIZ = i;
        this.LIZIZ = c1917950ztu;
        this.LIZJ = c1917950ztu2;
        this.LIZLLL = c1917950ztu3;
    }
}
