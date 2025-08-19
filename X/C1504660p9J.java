package X;

import com.bytedance.ies.android.rifle.initializer.bridge.BaseBridgeMethod;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0p9J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1504660p9J {
    public final int LIZ;
    public final BaseBridgeMethod.IReturn LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1504660p9J)) {
            return false;
        }
        C1504660p9J c1504660p9J = (C1504660p9J) obj;
        return this.LIZ == c1504660p9J.LIZ && Intrinsics.areEqual(this.LIZIZ, c1504660p9J.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        BaseBridgeMethod.IReturn iReturn = this.LIZIZ;
        return i + (iReturn == null ? 0 : iReturn.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetStatusEvent(webViewHash=");
        sb.append(this.LIZ);
        sb.append(", iReturn=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1504660p9J(int i, BaseBridgeMethod.IReturn iReturn) {
        this.LIZ = i;
        this.LIZIZ = iReturn;
    }
}
