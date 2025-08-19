package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.edu.onetex.latex.icon.LaTeXIcon;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.101v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192220101v {
    public final LaTeXIcon LIZ;
    public final Triple<Integer, Integer, Float> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C192220101v)) {
            return false;
        }
        C192220101v c192220101v = (C192220101v) obj;
        return Intrinsics.areEqual(this.LIZ, c192220101v.LIZ) && Intrinsics.areEqual(this.LIZIZ, c192220101v.LIZIZ);
    }

    public final int hashCode() {
        LaTeXIcon laTeXIcon = this.LIZ;
        int iHashCode = (laTeXIcon == null ? 0 : laTeXIcon.hashCode()) * 31;
        Triple<Integer, Integer, Float> triple = this.LIZIZ;
        return iHashCode + (triple != null ? triple.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchLatexBundle(texIcon=");
        sb.append(this.LIZ);
        sb.append(", scaleSize=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C192220101v(LaTeXIcon laTeXIcon, Triple<Integer, Integer, Float> triple) {
        this.LIZ = laTeXIcon;
        this.LIZIZ = triple;
    }
}
