package X;

import android.widget.ViewSwitcher;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xh6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C859610Xh6 {
    public final C859660XhB LIZ;
    public final C276970Ama LIZIZ;
    public final int LIZJ;
    public final C859600Xh5 LIZLLL;
    public final C859620Xh7 LJ;
    public final ViewSwitcher.ViewFactory LJFF;
    public final boolean LJI;
    public final int LJII;
    public final Function0<Unit> LJIIIIZZ;

    public C859610Xh6() {
        this(null, null, null, null, false, 0, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C859610Xh6)) {
            return false;
        }
        C859610Xh6 c859610Xh6 = (C859610Xh6) obj;
        return Intrinsics.areEqual(this.LIZ, c859610Xh6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c859610Xh6.LIZIZ) && this.LIZJ == c859610Xh6.LIZJ && Intrinsics.areEqual(this.LIZLLL, c859610Xh6.LIZLLL) && Intrinsics.areEqual(this.LJ, c859610Xh6.LJ) && Intrinsics.areEqual(this.LJFF, c859610Xh6.LJFF) && this.LJI == c859610Xh6.LJI && this.LJII == c859610Xh6.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c859610Xh6.LJIIIIZZ);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31) + this.LIZLLL.hashCode()) * 31;
        C859620Xh7 c859620Xh7 = this.LJ;
        int iHashCode2 = (iHashCode + (c859620Xh7 == null ? 0 : c859620Xh7.hashCode())) * 31;
        ViewSwitcher.ViewFactory viewFactory = this.LJFF;
        int iHashCode3 = (((((iHashCode2 + (viewFactory == null ? 0 : viewFactory.hashCode())) * 31) + (this.LJI ? 1231 : 1237)) * 31) + this.LJII) * 31;
        Function0<Unit> function0 = this.LJIIIIZZ;
        return iHashCode3 + (function0 != null ? function0.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextSwitcherSpec(textSpec=");
        sb.append(this.LIZ);
        sb.append(", animationSpec=");
        sb.append(this.LIZIZ);
        sb.append(", horizontalRepeatTimes=");
        sb.append(this.LIZJ);
        sb.append(", triggerSpec=");
        sb.append(this.LIZLLL);
        sb.append(", dataSpec=");
        sb.append(this.LJ);
        sb.append(", viewFactory=");
        sb.append(this.LJFF);
        sb.append(", isSupportMarquee=");
        sb.append(this.LJI);
        sb.append(", verticalSwitcherCount=");
        sb.append(this.LJII);
        sb.append(", finishCallback=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C859610Xh6(C859660XhB textSpec, C859600Xh5 triggerSpec, C859620Xh7 c859620Xh7, C859670XhC c859670XhC, boolean z, int i, Function0 function0, int i2) {
        C276970Ama animationSpec;
        int i3;
        textSpec = (i2 & 1) != 0 ? new C859660XhB(null, null, null, 15) : textSpec;
        if ((i2 & 2) != 0) {
            animationSpec = new C276970Ama(0);
        } else {
            animationSpec = null;
        }
        if ((i2 & 4) != 0) {
            i3 = -1;
        } else {
            i3 = 0;
        }
        triggerSpec = (i2 & 8) != 0 ? new C859600Xh5(0L, 7) : triggerSpec;
        c859620Xh7 = (i2 & 16) != 0 ? null : c859620Xh7;
        c859670XhC = (i2 & 32) != 0 ? null : c859670XhC;
        boolean z2 = (i2 & 64) == 0 ? z : false;
        int i4 = (i2 & 128) == 0 ? i : -1;
        Function0 function02 = (i2 & 256) == 0 ? function0 : null;
        Intrinsics.checkNotNullParameter(textSpec, "textSpec");
        Intrinsics.checkNotNullParameter(animationSpec, "animationSpec");
        Intrinsics.checkNotNullParameter(triggerSpec, "triggerSpec");
        this.LIZ = textSpec;
        this.LIZIZ = animationSpec;
        this.LIZJ = i3;
        this.LIZLLL = triggerSpec;
        this.LJ = c859620Xh7;
        this.LJFF = c859670XhC;
        this.LJI = z2;
        this.LJII = i4;
        this.LJIIIIZZ = function02;
    }
}
