package Y;

import X.C0HDD;
import X.C1621630sBy;
import X.C1761050voq;
import X.C1785000wRT;
import X.C1BM7;
import X.C20613015eX;
import android.widget.FrameLayout;
import androidx.lifecycle.Observer;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2recommend.helper.LeftSlideStatus;
import com.ss.android.ugc.aweme.c2recommend.helper.RightSlideStatus;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public class AObserverS265S0100000_35 implements Observer {
    public final int $t;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
        }
    }

    public AObserverS265S0100000_35(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$2(AObserverS265S0100000_35 aObserverS265S0100000_35, Object obj) {
        ((Number) obj).intValue();
        if (C0HDD.LIZJ(AppContextManager.INSTANCE.getApplicationContext())) {
            ((C20613015eX) aObserverS265S0100000_35.l0).V("open");
        }
    }

    public static final void onChanged$1(AObserverS265S0100000_35 aObserverS265S0100000_35, Object obj) {
        RightSlideStatus isRightSlide = (RightSlideStatus) obj;
        Intrinsics.checkNotNullParameter(isRightSlide, "isRightSlide");
        if (C1761050voq.LIZ[isRightSlide.ordinal()] == 1) {
            C1BM7 c1bm7 = (C1BM7) aObserverS265S0100000_35.l0;
            String strLJJJJLI = c1bm7.LJJJJLI();
            DuxTextView duxTextView = c1bm7.f4602t;
            if (duxTextView != null) {
                duxTextView.setText(strLJJJJLI);
            }
        }
    }

    public static final void onChanged$0(AObserverS265S0100000_35 aObserverS265S0100000_35, Object obj) {
        LeftSlideStatus isLeftSlide = (LeftSlideStatus) obj;
        Intrinsics.checkNotNullParameter(isLeftSlide, "isLeftSlide");
        int i = C1785000wRT.LIZ[isLeftSlide.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    C1BM7 c1bm7 = (C1BM7) aObserverS265S0100000_35.l0;
                    String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1119e3);
                    Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                    DuxTextView duxTextView = c1bm7.f4602t;
                    if (duxTextView != null) {
                        duxTextView.setText(strLJJIII);
                    }
                    FrameLayout frameLayout = ((C1BM7) aObserverS265S0100000_35.l0).q;
                    if (frameLayout != null) {
                        frameLayout.performHapticFeedback(0, 1);
                        return;
                    }
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            C1BM7 c1bm72 = (C1BM7) aObserverS265S0100000_35.l0;
            String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f1119e2);
            Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
            DuxTextView duxTextView2 = c1bm72.f4602t;
            if (duxTextView2 == null) {
                return;
            }
            duxTextView2.setText(strLJJIII2);
            return;
        }
        C1BM7 c1bm73 = (C1BM7) aObserverS265S0100000_35.l0;
        String strLJJJJLI = c1bm73.LJJJJLI();
        DuxTextView duxTextView3 = c1bm73.f4602t;
        if (duxTextView3 == null) {
            return;
        }
        duxTextView3.setText(strLJJJJLI);
    }
}
