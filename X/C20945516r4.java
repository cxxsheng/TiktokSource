package X;

import com.bytedance.android.livesdk.link.model.ILinkerMessage;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16r4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20945516r4 {
    public final ILinkerMessage LIZ;
    public final C20944116qq LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20945516r4)) {
            return false;
        }
        C20945516r4 c20945516r4 = (C20945516r4) obj;
        return Intrinsics.areEqual(this.LIZ, c20945516r4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20945516r4.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C20944116qq c20944116qq = this.LIZIZ;
        return iHashCode + (c20944116qq == null ? 0 : c20944116qq.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReplyEvent(linkerMessage=");
        sb.append(this.LIZ);
        sb.append(", connectProcess=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20945516r4(ILinkerMessage linkerMessage, C20944116qq c20944116qq) {
        Intrinsics.checkNotNullParameter(linkerMessage, "linkerMessage");
        this.LIZ = linkerMessage;
        this.LIZIZ = c20944116qq;
    }
}
