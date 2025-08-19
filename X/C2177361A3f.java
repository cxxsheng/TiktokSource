package X;

import com.bytedance.android.ec.core.cps.CyberProtectionConfig;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1A3f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2177361A3f {
    public final int LIZ;
    public final int LIZIZ;
    public final CyberProtectionConfig.ConfigError LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2177361A3f)) {
            return false;
        }
        C2177361A3f c2177361A3f = (C2177361A3f) obj;
        return this.LIZ == c2177361A3f.LIZ && this.LIZIZ == c2177361A3f.LIZIZ && this.LIZJ == c2177361A3f.LIZJ;
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        CyberProtectionConfig.ConfigError configError = this.LIZJ;
        return i + (configError == null ? 0 : configError.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConfigAttribution(r=");
        sb.append(this.LIZ);
        sb.append(", c=");
        sb.append(this.LIZIZ);
        sb.append(", configError=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2177361A3f(int i, int i2, CyberProtectionConfig.ConfigError configError) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = configError;
    }
}
