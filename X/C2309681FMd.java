package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FMd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2309681FMd {
    public final View LIZ;
    public C2309741FMj LIZIZ;
    public final C2309741FMj LIZJ;
    public final C2309741FMj LIZLLL;
    public C2301021EvJ LJ;
    public C2301021EvJ LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2309681FMd)) {
            return false;
        }
        C2309681FMd c2309681FMd = (C2309681FMd) obj;
        return Intrinsics.areEqual(this.LIZ, c2309681FMd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2309681FMd.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2309681FMd.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2309681FMd.LIZLLL) && Intrinsics.areEqual(this.LJ, c2309681FMd.LJ) && Intrinsics.areEqual(this.LJFF, c2309681FMd.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31;
        C2301021EvJ c2301021EvJ = this.LJ;
        int iHashCode2 = (iHashCode + (c2301021EvJ == null ? 0 : c2301021EvJ.hashCode())) * 31;
        C2301021EvJ c2301021EvJ2 = this.LJFF;
        return iHashCode2 + (c2301021EvJ2 != null ? c2301021EvJ2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PileContext(rootView=");
        sb.append(this.LIZ);
        sb.append(", textArea=");
        sb.append(this.LIZIZ);
        sb.append(", scaledTextArea=");
        sb.append(this.LIZJ);
        sb.append(", playerArea=");
        sb.append(this.LIZLLL);
        sb.append(", viewArea=");
        sb.append(this.LJ);
        sb.append(", pileArea=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2309681FMd(View rootView, C2309741FMj textArea, C2309741FMj scaledTextArea, C2309741FMj playerArea) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(textArea, "textArea");
        Intrinsics.checkNotNullParameter(scaledTextArea, "scaledTextArea");
        Intrinsics.checkNotNullParameter(playerArea, "playerArea");
        this.LIZ = rootView;
        this.LIZIZ = textArea;
        this.LIZJ = scaledTextArea;
        this.LIZLLL = playerArea;
        this.LJ = null;
        this.LJFF = null;
    }
}
