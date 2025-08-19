package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AaO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C269410AaO {
    public final C269390AaM LIZ;
    public final C269420AaP LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C269410AaO)) {
            return false;
        }
        C269410AaO c269410AaO = (C269410AaO) obj;
        return Intrinsics.areEqual(this.LIZ, c269410AaO.LIZ) && Intrinsics.areEqual(this.LIZIZ, c269410AaO.LIZIZ);
    }

    public final int hashCode() {
        C269390AaM c269390AaM = this.LIZ;
        return ((c269390AaM == null ? 0 : c269390AaM.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiteInteractionEvent(messageData=");
        sb.append(this.LIZ);
        sb.append(", liteInteractionData=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C269410AaO(C269390AaM c269390AaM, C269420AaP serverData) {
        Intrinsics.checkNotNullParameter(serverData, "serverData");
        this.LIZ = c269390AaM;
        this.LIZIZ = serverData;
    }
}
