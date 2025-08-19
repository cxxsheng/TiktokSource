package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yuq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C893610Yuq {
    public final int LIZ;
    public final String LIZIZ;
    public final C893570Yum LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C893610Yuq)) {
            return false;
        }
        C893610Yuq c893610Yuq = (C893610Yuq) obj;
        return this.LIZ == c893610Yuq.LIZ && Intrinsics.areEqual(this.LIZIZ, c893610Yuq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c893610Yuq.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c893610Yuq.LIZLLL) && Intrinsics.areEqual(this.LJ, c893610Yuq.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        String str = this.LIZLLL;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CardInfo(position=");
        sb.append(this.LIZ);
        sb.append(", scene='");
        sb.append(this.LIZIZ);
        sb.append("', threadName='");
        sb.append(this.LJ);
        sb.append("', renderOption=");
        sb.append(this.LIZJ);
        sb.append(", schema=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C893610Yuq(int i, String scene, C893570Yum renderOption, String str, String threadName) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(renderOption, "renderOption");
        Intrinsics.checkNotNullParameter(threadName, "threadName");
        this.LIZ = i;
        this.LIZIZ = scene;
        this.LIZJ = renderOption;
        this.LIZLLL = str;
        this.LJ = threadName;
    }
}
