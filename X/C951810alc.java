package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0alc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C951810alc {
    public final String LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C951810alc)) {
            return false;
        }
        C951810alc c951810alc = (C951810alc) obj;
        return Intrinsics.areEqual(this.LIZ, c951810alc.LIZ) && this.LIZIZ == c951810alc.LIZIZ && this.LIZJ == c951810alc.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdPlayerComplete(aid=");
        sb.append(this.LIZ);
        sb.append(", playCount=");
        sb.append(this.LIZIZ);
        sb.append(", adHasClickRefresh=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C951810alc(String str, int i, boolean z) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = z;
    }
}
