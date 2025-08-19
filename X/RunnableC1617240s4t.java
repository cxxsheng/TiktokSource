package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;

/* renamed from: X.0s4t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class RunnableC1617240s4t implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ View a;
    public final /* synthetic */ CompositeDisposable b;

    public RunnableC1617240s4t(View view, CompositeDisposable compositeDisposable) {
        this.a = view;
        this.b = compositeDisposable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.a;
        CompositeDisposable compositeDisposable = this.b;
        int measuredWidth = view.getMeasuredWidth();
        String str = "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/live_pc_play_guide_img_second.png";
        String str2 = "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/live_pc_play_guide_img_first.png";
        if (measuredWidth <= 0) {
            HSImageView hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mhp);
            int i = C1617230s4s.LIZ;
            C1617270s4w c1617270s4w = C1617270s4w.LIZ;
            String strLIZJ = c1617270s4w.getValue().LIZJ();
            if (strLIZJ != null) {
                str2 = strLIZJ;
            }
            if (hSImageView != null) {
                ImageLoader.LJIIJ(hSImageView, str2);
            }
            HSImageView hSImageView2 = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mhq);
            String strLIZLLL = c1617270s4w.getValue().LIZLLL();
            if (strLIZLLL != null) {
                str = strLIZLLL;
            }
            if (hSImageView2 != null) {
                ImageLoader.LJIIJ(hSImageView2, str);
                return;
            }
            return;
        }
        HSImageView hSImageView3 = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mhp);
        int i2 = C1617230s4s.LIZIZ;
        C1617270s4w c1617270s4w2 = C1617270s4w.LIZ;
        String strLIZJ2 = c1617270s4w2.getValue().LIZJ();
        if (strLIZJ2 != null) {
            str2 = strLIZJ2;
        }
        RxUtilKt.LIZIZ(C1617230s4s.LIZ(measuredWidth, i2, hSImageView3, str2), compositeDisposable);
        HSImageView hSImageView4 = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mhq);
        int i3 = C1617230s4s.LIZJ;
        String strLIZLLL2 = c1617270s4w2.getValue().LIZLLL();
        if (strLIZLLL2 != null) {
            str = strLIZLLL2;
        }
        RxUtilKt.LIZIZ(C1617230s4s.LIZ(measuredWidth, i3, hSImageView4, str), compositeDisposable);
    }
}
