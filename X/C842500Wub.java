package X;

import com.bytedance.classroom.hostapi.dependency.video.IEPVideoResolution;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Wub, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C842500Wub {
    public final IEPVideoResolution LIZ;
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C842500Wub)) {
            return false;
        }
        C842500Wub c842500Wub = (C842500Wub) obj;
        return this.LIZ == c842500Wub.LIZ && this.LIZIZ == c842500Wub.LIZIZ;
    }

    public final int hashCode() {
        IEPVideoResolution iEPVideoResolution = this.LIZ;
        return ((iEPVideoResolution == null ? 0 : iEPVideoResolution.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ResolutionChangeEvent(resolution=");
        sb.append(this.LIZ);
        sb.append(", reduceResolutionTips=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C842500Wub() {
        this(null, false);
    }

    public C842500Wub(IEPVideoResolution iEPVideoResolution, boolean z) {
        this.LIZ = iEPVideoResolution;
        this.LIZIZ = z;
    }
}
