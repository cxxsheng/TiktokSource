package X;

import com.ss.android.ugc.aweme.im.picker.params.PickerTheme;
import com.ss.android.ugc.aweme.im.service.model.SheetAnimate;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xuC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1841250xuC {
    public final PickerTheme LIZ;
    public final SheetAnimate LIZIZ;
    public final Integer LIZJ;
    public Integer LIZLLL;
    public final Integer LJ;
    public final int LJFF;
    public final C1841570xui LJI;
    public final Integer LJII;
    public final C572430MQk LJIIIIZZ;

    public C1841250xuC(PickerTheme theme, Integer num, C1841570xui backgroundParams, C572430MQk c572430MQk, int i) {
        SheetAnimate animateStyle;
        int i2;
        theme = (i & 1) != 0 ? PickerTheme.AUTO : theme;
        if ((i & 2) != 0) {
            animateStyle = SheetAnimate.BottomInOut;
        } else {
            animateStyle = null;
        }
        num = (i & 8) != 0 ? Integer.valueOf(C1841540xuf.LIZIZ) : num;
        if ((i & 32) != 0) {
            i2 = C1840650xtE.LIZIZ;
        } else {
            i2 = 0;
        }
        backgroundParams = (i & 64) != 0 ? new C1841570xui(null, null, 15) : backgroundParams;
        c572430MQk = (i & 512) != 0 ? null : c572430MQk;
        Intrinsics.checkNotNullParameter(theme, "theme");
        Intrinsics.checkNotNullParameter(animateStyle, "animateStyle");
        Intrinsics.checkNotNullParameter(backgroundParams, "backgroundParams");
        this.LIZ = theme;
        this.LIZIZ = animateStyle;
        this.LIZJ = null;
        this.LIZLLL = num;
        this.LJ = null;
        this.LJFF = i2;
        this.LJI = backgroundParams;
        this.LJII = null;
        this.LJIIIIZZ = c572430MQk;
    }
}
