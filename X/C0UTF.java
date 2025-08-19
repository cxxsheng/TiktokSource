package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.closefriends.doublecamera.refactor.module.config.AbstractDualCameraConfigAcquirer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UTF, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UTF {
    public final AbstractDualCameraConfigAcquirer.DualCameraConfigType LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UTF)) {
            return false;
        }
        C0UTF c0utf = (C0UTF) obj;
        return this.LIZ == c0utf.LIZ && Intrinsics.areEqual(this.LIZIZ, c0utf.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConfigPredictParams(configType=");
        sb.append(this.LIZ);
        sb.append(", id=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0UTF(AbstractDualCameraConfigAcquirer.DualCameraConfigType configType, String str) {
        Intrinsics.checkNotNullParameter(configType, "configType");
        this.LIZ = configType;
        this.LIZIZ = str;
    }
}
