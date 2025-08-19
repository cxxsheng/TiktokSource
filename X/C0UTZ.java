package X;

import com.aweme.im.platform.host.business.push.Scene;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UTZ, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UTZ {
    public final Scene LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UTZ)) {
            return false;
        }
        C0UTZ c0utz = (C0UTZ) obj;
        return this.LIZ == c0utz.LIZ && Intrinsics.areEqual(this.LIZIZ, c0utz.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ToPitayaParams(scene=");
        sb.append(this.LIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0UTZ(Scene scene, String str) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
        this.LIZIZ = str;
    }
}
