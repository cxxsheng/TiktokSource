package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FwK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C410410FwK {
    public final String LIZ;
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C410410FwK)) {
            return false;
        }
        C410410FwK c410410FwK = (C410410FwK) obj;
        return Intrinsics.areEqual(this.LIZ, c410410FwK.LIZ) && this.LIZIZ == c410410FwK.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TryChapterOptPanelShowEvent(awemeId=");
        sb.append(this.LIZ);
        sb.append(", onlyRefresh=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C410410FwK(String str, boolean z) {
        this.LIZ = str;
        this.LIZIZ = z;
    }
}
