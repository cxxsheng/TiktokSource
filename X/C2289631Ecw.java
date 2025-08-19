package X;

import android.view.View;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.layout.flex.FlexItem;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.1Ecw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2289631Ecw {
    public int LJ;
    public int LJFF;
    public int LJI;
    public int LJII;
    public int LJIIIIZZ;
    public float LJIIIZ;
    public float LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public int LJIILJJIL;
    public int LJIILL;
    public boolean LJIILLIIL;
    public boolean LJIIZILJ;
    public int LIZ = UserPublishActiveness.INVALID_VALUE;
    public int LIZIZ = UserPublishActiveness.INVALID_VALUE;
    public int LIZJ = Integer.MIN_VALUE;
    public int LIZLLL = Integer.MIN_VALUE;
    public final List<Integer> LJIILIIL = new ArrayList();

    public final void LIZ(View view, int i, int i2, int i3, int i4) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        this.LIZ = Math.min(this.LIZ, (view.getLeft() - flexItem.getMarginLeft()) - i);
        this.LIZIZ = Math.min(this.LIZIZ, (view.getTop() - flexItem.getMarginTop()) - i2);
        this.LIZJ = Math.max(this.LIZJ, view.getRight() + flexItem.getMarginRight() + i3);
        this.LIZLLL = Math.max(this.LIZLLL, view.getBottom() + flexItem.getMarginBottom() + i4);
    }
}
