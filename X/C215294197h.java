package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AnimationImageView;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.197h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C215294197h {
    public final ViewGroup LIZ;
    public final Context LIZIZ;
    public final AwemeRawAd LIZJ;
    public TransmitHandler LIZLLL;
    public final RunnableC215302197p LJ;
    public final View LJFF;
    public View LJI;
    public final AnimationImageView LJII;

    public final void LIZ() {
        ViewGroup viewGroup;
        AnimationImageView animationImageView = this.LJII;
        if (animationImageView != null) {
            animationImageView.cancelAnimation();
        }
        TransmitHandler transmitHandler = this.LIZLLL;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacks2(transmitHandler, this.LJ);
        }
        this.LIZLLL = null;
        View view = this.LJI;
        if (view != null && (viewGroup = this.LIZ) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
        }
        this.LJI = null;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.197p] */
    public C215294197h(ViewGroup viewGroup, Context context, AwemeRawAd awemeRawAd) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = viewGroup;
        this.LIZIZ = context;
        this.LIZJ = awemeRawAd;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AdFeedbackLongPressGuide_<init>_mHandler");
        this.LIZLLL = transmitHandler;
        this.LJ = new Runnable() { // from class: X.197p
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View view = this.a.LJI;
                if (view != null) {
                    view.setVisibility(8);
                }
                this.a.LIZ();
            }
        };
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d07c6, viewGroup);
        this.LJFF = viewInflate;
        if (viewInflate != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0r_res_0x7f0a0482);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.LJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LJII = viewInflate != null ? (AnimationImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.p9c) : null;
    }
}
