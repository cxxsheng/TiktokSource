package X;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.1DXk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2261651DXk {
    public C1DYG LIZ;
    public ImageView LIZIZ;
    public C1693150u3K LIZJ;
    public ImageView LIZLLL;
    public C1693150u3K LJ;
    public TextView LJFF;
    public boolean LJI = true;
    public C1693150u3K LJII;
    public View LJIIIIZZ;
    public TextView LJIIIZ;
    public C1693150u3K LJIIJ;
    public ViewGroup LJIIJJI;

    public final void LIZIZ() {
        if (this.LIZIZ == null) {
            this.LIZIZ = (ImageView) this.LIZJ.LIZ(R.id.lkw);
        }
    }

    public static boolean LIZJ(View view) {
        if (view != null && view.getVisibility() != 8) {
            return false;
        }
        return true;
    }

    public final void LIZ(Aweme aweme) {
        if (aweme.getVideoDiaryInfo() != null && LIZJ(this.LIZIZ) && LIZJ(this.LIZLLL) && LIZJ(this.LJFF) && LIZJ(this.LJIIIIZZ)) {
            ViewUtils.LJIILIIL(this.LJIIJJI, 0);
        } else {
            ViewUtils.LJIILIIL(this.LJIIJJI, 8);
        }
    }
}
