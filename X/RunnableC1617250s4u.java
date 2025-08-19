package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.CompositeDisposable;

/* renamed from: X.0s4u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class RunnableC1617250s4u implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ View a;
    public final /* synthetic */ CompositeDisposable b;

    public RunnableC1617250s4u(View view, CompositeDisposable compositeDisposable) {
        this.a = view;
        this.b = compositeDisposable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.a;
        CompositeDisposable compositeDisposable = this.b;
        int measuredWidth = view.getMeasuredWidth();
        String str = "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/live_img_pad_play_guide_second.png";
        String str2 = "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/live_img_pad_play_guide_first.png";
        if (measuredWidth <= 0) {
            HSImageView hSImageView = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mhl);
            int i = C1617230s4s.LIZ;
            C1617270s4w c1617270s4w = C1617270s4w.LIZ;
            String strLIZ = c1617270s4w.getValue().LIZ();
            if (strLIZ != null) {
                str2 = strLIZ;
            }
            if (hSImageView != null) {
                ImageLoader.LJIIJ(hSImageView, str2);
            }
            HSImageView hSImageView2 = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mhm);
            String strLIZIZ = c1617270s4w.getValue().LIZIZ();
            if (strLIZIZ != null) {
                str = strLIZIZ;
            }
            if (hSImageView2 != null) {
                ImageLoader.LJIIJ(hSImageView2, str);
                return;
            }
            return;
        }
        HSImageView hSImageView3 = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mhl);
        int i2 = C1617230s4s.LIZ;
        C1617270s4w c1617270s4w2 = C1617270s4w.LIZ;
        String strLIZ2 = c1617270s4w2.getValue().LIZ();
        if (strLIZ2 != null) {
            str2 = strLIZ2;
        }
        RxUtilKt.LIZIZ(C1617230s4s.LIZ(measuredWidth, i2, hSImageView3, str2), compositeDisposable);
        HSImageView hSImageView4 = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mhm);
        String strLIZIZ2 = c1617270s4w2.getValue().LIZIZ();
        if (strLIZIZ2 != null) {
            str = strLIZIZ2;
        }
        RxUtilKt.LIZIZ(C1617230s4s.LIZ(measuredWidth, i2, hSImageView4, str), compositeDisposable);
    }
}
