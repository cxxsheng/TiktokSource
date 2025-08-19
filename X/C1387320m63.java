package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.Memento;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m63, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1387320m63 {
    public final Memento LIZ;
    public final String LIZIZ;
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1387320m63)) {
            return false;
        }
        C1387320m63 c1387320m63 = (C1387320m63) obj;
        return Intrinsics.areEqual(this.LIZ, c1387320m63.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1387320m63.LIZIZ) && this.LIZJ == c1387320m63.LIZJ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MementoDownloadInfo(memento=");
        sb.append(this.LIZ);
        sb.append(", path=");
        sb.append(this.LIZIZ);
        sb.append(", type=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1387320m63(Memento memento, String str, int i) {
        Intrinsics.checkNotNullParameter(memento, "memento");
        this.LIZ = memento;
        this.LIZIZ = str;
        this.LIZJ = i;
    }
}
