package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Tw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21588119Tw {
    public final int LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final Function1<? super Integer, Unit> LIZLLL;
    public final Function2<? super Integer, ? super Integer, Unit> LJ;
    public final int LJFF;
    public final boolean LJI;
    public final String LJII;
    public final Function1<? super C1075280dyl, Unit> LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;

    public C21588119Tw() {
        this(0, null, null, 0, false, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21588119Tw)) {
            return false;
        }
        C21588119Tw c21588119Tw = (C21588119Tw) obj;
        return this.LIZ == c21588119Tw.LIZ && this.LIZIZ == c21588119Tw.LIZIZ && this.LIZJ == c21588119Tw.LIZJ && Intrinsics.areEqual(this.LIZLLL, c21588119Tw.LIZLLL) && Intrinsics.areEqual(this.LJ, c21588119Tw.LJ) && this.LJFF == c21588119Tw.LJFF && this.LJI == c21588119Tw.LJI && Intrinsics.areEqual(this.LJII, c21588119Tw.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c21588119Tw.LJIIIIZZ);
    }

    public final int hashCode() {
        int i = ((((this.LIZ * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        Function1<? super Integer, Unit> function1 = this.LIZLLL;
        int iHashCode = (i + (function1 == null ? 0 : function1.hashCode())) * 31;
        Function2<? super Integer, ? super Integer, Unit> function2 = this.LJ;
        int iHashCode2 = (((((((iHashCode + (function2 == null ? 0 : function2.hashCode())) * 31) + this.LJFF) * 31) + (this.LJI ? 1231 : 1237)) * 31) + this.LJII.hashCode()) * 31;
        Function1<? super C1075280dyl, Unit> function12 = this.LJIIIIZZ;
        return iHashCode2 + (function12 != null ? function12.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChapterListDialogParams(chapterPanelHeight=");
        sb.append(this.LIZ);
        sb.append(", showBottomBar=");
        sb.append(this.LIZIZ);
        sb.append(", showOutSeekBarSwitch=");
        sb.append(this.LIZJ);
        sb.append(", chapterItemClickCallback=");
        sb.append(this.LIZLLL);
        sb.append(", chapterHeightPanelCallback=");
        sb.append(this.LJ);
        sb.append(", enterFrom=");
        sb.append(this.LJFF);
        sb.append(", fromFullScreen=");
        sb.append(this.LJI);
        sb.append(", enterMethod=");
        sb.append(this.LJII);
        sb.append(", dismissCallback=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C21588119Tw(int i, Function1 function1, Function2 function2, int i2, boolean z, String enterMethod, Function1 function12, int i3) {
        boolean z2;
        boolean z3;
        i = (i3 & 1) != 0 ? 0 : i;
        if ((i3 & 2) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((i3 & 4) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        function1 = (i3 & 8) != 0 ? null : function1;
        function2 = (i3 & 16) != 0 ? null : function2;
        i2 = (i3 & 32) != 0 ? 0 : i2;
        z = (i3 & 64) != 0 ? false : z;
        enterMethod = (i3 & 128) != 0 ? "" : enterMethod;
        function12 = (i3 & 256) != 0 ? null : function12;
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.LIZ = i;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = function1;
        this.LJ = function2;
        this.LJFF = i2;
        this.LJI = z;
        this.LJII = enterMethod;
        this.LJIIIIZZ = function12;
        this.LJIIIZ = true;
    }
}
