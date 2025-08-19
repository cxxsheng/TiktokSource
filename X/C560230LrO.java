package X;

import android.content.Context;
import com.ss.android.ugc.aweme.tools.infini.selectframe.tracker.view.FrameHorizontalScrollView;
import com.ss.android.ugc.tools.utils.UIUtils;

/* renamed from: X.0LrO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C560230LrO {
    public final /* synthetic */ FrameHorizontalScrollView LIZ;
    public final /* synthetic */ Context LIZIZ;

    public final int LIZJ() {
        return UIUtils.getScreenWidth(this.LIZIZ);
    }

    public final int LIZLLL() {
        return this.LIZ.getScrollX();
    }

    public final int LIZ() {
        C769210Tzg c769210Tzg = this.LIZ.b;
        if (c769210Tzg != null) {
            return c769210Tzg.getFrameWidth();
        }
        return 0;
    }

    public final float LIZIZ() {
        C769210Tzg c769210Tzg = this.LIZ.b;
        if (c769210Tzg != null) {
            return c769210Tzg.getPxPerMs();
        }
        return 1.0f;
    }

    public C560230LrO(FrameHorizontalScrollView frameHorizontalScrollView, Context context) {
        this.LIZ = frameHorizontalScrollView;
        this.LIZIZ = context;
    }
}
