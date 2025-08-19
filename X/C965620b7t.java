package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.0b7t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C965620b7t {

    @SerializedName("interval")
    public final int LIZ;

    @SerializedName("delay")
    public final int LIZIZ;

    @SerializedName("enable_anim")
    public final boolean LIZJ;

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZ;
    }

    public C965620b7t() {
        this(0, 0, true);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameIconAnimationConfig(interval=");
        sb.append(this.LIZ);
        sb.append(", delay=");
        sb.append(this.LIZIZ);
        sb.append(", enableAnim=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C965620b7t(int i, int i2, boolean z) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = z;
    }
}
