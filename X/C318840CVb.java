package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CVb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C318840CVb {
    public final String LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C318840CVb) && Intrinsics.areEqual(this.LIZ, ((C318840CVb) obj).LIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyC2LynxCardRenderCompleteEvent(cardId=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C318840CVb(String str) {
        this.LIZ = str;
    }
}
