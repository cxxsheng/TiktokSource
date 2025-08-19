package X;

import com.bytedance.android.livesdk.interactivity.service.messagelist.IMessageListManager;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r6I, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1579670r6I {
    public final IMessageListManager.MessageChangeType LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final InterfaceC1579640r6F LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1579670r6I)) {
            return false;
        }
        C1579670r6I c1579670r6I = (C1579670r6I) obj;
        return this.LIZ == c1579670r6I.LIZ && this.LIZIZ == c1579670r6I.LIZIZ && this.LIZJ == c1579670r6I.LIZJ && this.LIZLLL == c1579670r6I.LIZLLL && Intrinsics.areEqual(this.LJ, c1579670r6I.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        InterfaceC1579640r6F interfaceC1579640r6F = this.LJ;
        return iHashCode + (interfaceC1579640r6F == null ? 0 : interfaceC1579640r6F.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MessageChangeEvent(type=");
        sb.append(this.LIZ);
        sb.append(", position=");
        sb.append(this.LIZIZ);
        sb.append(", rangeStart=");
        sb.append(this.LIZJ);
        sb.append(", rangeEnd=");
        sb.append(this.LIZLLL);
        sb.append(", message=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1579670r6I(IMessageListManager.MessageChangeType type, int i, int i2, int i3, InterfaceC1579640r6F interfaceC1579640r6F, int i4) {
        i = (i4 & 2) != 0 ? 0 : i;
        i2 = (i4 & 4) != 0 ? 0 : i2;
        i3 = (i4 & 8) != 0 ? 0 : i3;
        interfaceC1579640r6F = (i4 & 16) != 0 ? null : interfaceC1579640r6F;
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = interfaceC1579640r6F;
    }
}
