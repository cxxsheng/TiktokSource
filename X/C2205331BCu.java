package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BCu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2205331BCu implements InterfaceC534800KrT {
    public final Aweme LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2205331BCu)) {
            return false;
        }
        C2205331BCu c2205331BCu = (C2205331BCu) obj;
        return Intrinsics.areEqual(this.LIZ, c2205331BCu.LIZ) && this.LIZIZ == c2205331BCu.LIZIZ && this.LIZJ == c2205331BCu.LIZJ;
    }

    public final int hashCode() {
        Aweme aweme = this.LIZ;
        return ((((aweme == null ? 0 : aweme.hashCode()) * 31) + this.LIZIZ) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CardDurationEvent(aweme=");
        sb.append(this.LIZ);
        sb.append(", position=");
        sb.append(this.LIZIZ);
        sb.append(", visible=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2205331BCu(int i, Aweme aweme, boolean z) {
        this.LIZ = aweme;
        this.LIZIZ = i;
        this.LIZJ = z;
    }
}
