package X;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.discover.absettings.SearchMixVideoCardUiStyleExperiment;

/* renamed from: X.0XoV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public abstract class AbstractC864200XoV extends SearchBasePresenter {
    public final void c0(ViewGroup viewGroup, ViewGroup viewGroup2, TextView textView, ImageView imageView, TextView textView2, ImageView imageView2) {
        Context context;
        if (viewGroup != null) {
            SearchCardParams searchCardParams = this.h;
            boolean z = false;
            if (searchCardParams != null && searchCardParams.F) {
                z = true;
            }
            if (z) {
                if (SearchMixVideoCardUiStyleExperiment.LIZIZ) {
                    float f = C864440Xot.LIZ;
                    C1044620dBJ.LJJJLL(viewGroup, (int) C864440Xot.LJIJJ);
                    if (textView != null) {
                        textView.setTextSize(15.0f);
                    }
                    if (textView2 != null) {
                        textView2.setTextSize(15.0f);
                        C870700Xyz.LIZ(4.0f, 0.0f, textView2);
                    }
                    if (imageView != null) {
                        float f2 = C864440Xot.LJIIJJI;
                        C1044620dBJ.LJJJLL(imageView, (int) f2);
                        C1044620dBJ.LJJJZ(imageView, (int) f2);
                        C870700Xyz.LIZIZ(0.0f, imageView);
                    }
                    if (imageView2 != null) {
                        C870700Xyz.LIZ(0.0f, 10.0f, imageView2);
                        return;
                    }
                    return;
                }
                if (!SearchMixVideoCardUiStyleExperiment.LIZJ) {
                    return;
                }
                float f3 = C864440Xot.LIZ;
                C1044620dBJ.LJJJLL(viewGroup, (int) C864440Xot.LJIILL);
                if (viewGroup2 != null) {
                    C870700Xyz.LIZ(6.0f, 0.0f, viewGroup2);
                }
                if (textView != null) {
                    textView.setTextSize(13.0f);
                }
                if (textView2 != null) {
                    textView2.setTextSize(13.0f);
                    C870700Xyz.LIZ(6.0f, 0.0f, textView2);
                }
                if (imageView != null) {
                    float f4 = C864440Xot.LJIIJ;
                    C1044620dBJ.LJJJLL(imageView, (int) f4);
                    C1044620dBJ.LJJJZ(imageView, (int) f4);
                    C870700Xyz.LIZIZ(0.0f, imageView);
                }
                if (imageView2 == null) {
                    return;
                }
                C870700Xyz.LIZ(0.0f, 6.0f, imageView2);
                return;
            }
            float f5 = C864440Xot.LIZ;
            C1044620dBJ.LJJJLL(viewGroup, (int) C864440Xot.LJIIZILJ);
            if (viewGroup2 != null) {
                C870700Xyz.LIZ(10.0f, 0.0f, viewGroup2);
            }
            if (textView != null && (context = textView.getContext()) != null) {
                textView.setTextAppearance(context, R.style.__res_0x7f120602);
            }
            if (textView2 != null) {
                Context context2 = textView2.getContext();
                if (context2 != null) {
                    textView2.setTextAppearance(context2, R.style.__res_0x7f120602);
                }
                C870700Xyz.LIZ(2.0f, 0.0f, textView2);
            }
            if (imageView != null) {
                float f6 = C864440Xot.LJII;
                C1044620dBJ.LJJJLL(imageView, (int) f6);
                C1044620dBJ.LJJJZ(imageView, (int) f6);
                C870700Xyz.LIZIZ(1.0f, imageView);
            }
            if (imageView2 == null) {
                return;
            }
            C870700Xyz.LIZ(0.0f, 16.0f, imageView2);
        }
    }
}
