package X;

import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.liveinteract.radio.RadioDarkMaskView;
import com.bytedance.android.live.ui.IVideoThemeView;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IAnimatedBgInfo;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IVoiceLiveTheme;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0QAB, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QAB extends RecyclerView.ViewHolder {
    public final HSImageView a;
    public final RadioDarkMaskView b;
    public final View c;
    public final ImageView d;
    public final View e;
    public final TextView f;
    public final TextView g;
    public final IVideoThemeView h;
    public final ConstraintLayout i;
    public final ProgressBar j;
    public IVoiceLiveTheme k;
    public final C0QAE l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v29, types: [X.0QAE] */
    public C0QAB(final View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0gf_res_0x7f0aac68);
        this.b = (RadioDarkMaskView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0gg_res_0x7f0aac69);
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.xoi);
        this.d = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.cg8);
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.osv);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0f7_res_0x7f0aac5c);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0f__res_0x7f0aac61);
        this.h = (IVideoThemeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0gh_res_0x7f0aac6a);
        this.i = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._6p_res_0x7f0a0570);
        this.j = (ProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4gh_res_0x7f0ac5b0);
        this.l = new InterfaceC670120QAd() { // from class: X.0QAE
            @Override // X.InterfaceC670120QAd
            public final void LIZ() {
            }

            @Override // X.InterfaceC670120QAd
            public final void LIZIZ(final String path) {
                Intrinsics.checkNotNullParameter(path, "path");
                View view = itemView;
                final C0QAB c0qab = this;
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0QAC
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        IImageModel animatedBg;
                        ProgressBar progressBar = c0qab.j;
                        if (progressBar != null) {
                            progressBar.setVisibility(8);
                        }
                        C0QAB c0qab2 = c0qab;
                        IVideoThemeView iVideoThemeView = c0qab2.h;
                        String str = path;
                        IVoiceLiveTheme iVoiceLiveTheme = c0qab2.k;
                        String uri = null;
                        if (iVoiceLiveTheme == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("theme");
                            iVoiceLiveTheme = null;
                        }
                        IAnimatedBgInfo animatedBgInfo = iVoiceLiveTheme.getAnimatedBgInfo();
                        if (animatedBgInfo != null && (animatedBg = animatedBgInfo.getAnimatedBg()) != null) {
                            uri = animatedBg.getUri();
                        }
                        IVideoThemeView.DefaultImpls.startPlay$default(iVideoThemeView, str, uri, null, 4, null);
                    }
                });
            }
        };
    }
}
