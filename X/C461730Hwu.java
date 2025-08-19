package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0Hwu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C461730Hwu {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("predictUsingStrategy")
    public int LIZIZ;

    @SerializedName("prelaunch_interval_ms")
    public long LIZJ;

    @SerializedName("fake_dau_fix_config")
    public C461740Hwv LIZLLL = new C461740Hwv();

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final C461740Hwv LIZIZ() {
        return this.LIZLLL;
    }

    public final long LIZJ() {
        return this.LIZJ;
    }

    public final boolean LIZLLL() {
        if (this.LIZIZ == 0) {
            return true;
        }
        return false;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enable = ");
        sb.append(this.LIZ);
        sb.append(", prelaunchIntervalMs = ");
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
    }
}
