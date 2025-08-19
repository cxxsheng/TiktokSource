package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r4S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1578530r4S {
    public final boolean LIZ;
    public final String LIZIZ;
    public final InterfaceC1579180r5V LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1578530r4S)) {
            return false;
        }
        C1578530r4S c1578530r4S = (C1578530r4S) obj;
        return this.LIZ == c1578530r4S.LIZ && Intrinsics.areEqual(this.LIZIZ, c1578530r4S.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1578530r4S.LIZJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        return ((i + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChatChannelShowInviteEvent(isAuto=");
        sb.append(this.LIZ);
        sb.append(", toast=");
        sb.append(this.LIZIZ);
        sb.append(", chatChannel=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1578530r4S(boolean z, String str, InterfaceC1579180r5V chatChannel) {
        Intrinsics.checkNotNullParameter(chatChannel, "chatChannel");
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = chatChannel;
    }
}
