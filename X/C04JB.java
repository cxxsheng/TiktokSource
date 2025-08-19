package X;

import android.content.res.Configuration;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04JB, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04JB extends C1128804Mx {
    public final Configuration LIZ;
    public final Boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C04JB)) {
            return false;
        }
        C04JB c04jb = (C04JB) obj;
        return Intrinsics.areEqual(this.LIZ, c04jb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c04jb.LIZIZ);
    }

    public final int hashCode() {
        Configuration configuration = this.LIZ;
        int iHashCode = (configuration == null ? 0 : configuration.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OnConfigurationChangedData(newConfig=");
        sb.append(this.LIZ);
        sb.append(", isInPictureInPictureMode=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C04JB() {
        this(null, Boolean.FALSE);
    }

    public C04JB(Configuration configuration, Boolean bool) {
        this.LIZ = configuration;
        this.LIZIZ = bool;
    }
}
