package X;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.image.AVFrescoHelper;
import java.io.File;
import t.TimonTransmit;

/* renamed from: X.0RZw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C702290RZw implements C0RVH {
    public TextView a;
    public SimpleDraweeView b;
    public View c;
    public FrameLayout d;
    public final Effect e;
    public View f;
    public final ShortVideoContext g;
    public boolean h;
    public final RunnableC702310RZy i = new RunnableC702310RZy(this);

    @Override // X.C0RVH
    public final boolean isShowing() {
        return this.h;
    }

    @Override // X.C0RVH
    public final void hide(boolean z) {
        Effect effect = this.e;
        if (effect != null && !TextUtils.isEmpty(effect.getHint())) {
            TimonTransmit.android_view_View_removeCallbacks(this.a, this.i);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.d, this.c);
            this.h = false;
        }
    }

    @Override // X.C0RVH
    public final void LIZ(FrameLayout frameLayout) throws Throwable {
        boolean z;
        this.d = frameLayout;
        Effect effect = this.e;
        if (effect != null && !TextUtils.isEmpty(effect.getHint())) {
            int i = 0;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(frameLayout.getContext()), R.layout.__res_0x7f0d210d, frameLayout, false);
            this.c = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            this.d.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            this.f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.iuq);
            this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.y41);
            String hint = this.e.getHint();
            if (this.g.LJLLLL()) {
                return;
            }
            String musicPath = this.g.b.j.getMusicPath();
            if (musicPath != null && !musicPath.startsWith(C1FEY.LJIIZILJ)) {
                CreativeStyleToastFactory.LIZJ(frameLayout.getContext(), frameLayout.getContext().getString(R.string.__res_0x7f1107e2));
                return;
            }
            String strLJFF = C2268221DjV.LIZ().LJLJLLL().LJFF(this.g.b.D);
            AVMusic aVMusic = C701690RXo.LJ().LIZ;
            if (aVMusic != null && aVMusic.getStrongBeatUrl() != null && !TextUtils.isEmpty(strLJFF) && !new File(strLJFF).exists()) {
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1107e1, frameLayout.getContext());
                return;
            }
            if (musicPath != null) {
                return;
            }
            this.a.setText(hint);
            this.b = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.c, R.id.y42);
            if (this.e.getHintIcon() != null && !C676810QZw.LIZ(this.e.getHintIcon().getUrlList())) {
                z = true;
            } else {
                z = false;
            }
            SimpleDraweeView simpleDraweeView = this.b;
            if (!z) {
                i = 8;
            }
            C702360Ra3.LIZJ(simpleDraweeView, i);
            if (z) {
                AVFrescoHelper.bindImage(this.b, C0RV1.LIZ(this.e.getHintIcon()));
            }
            this.f.startAnimation(C702340Ra1.LIZ(0.0f, 1.0f, 300L));
            TimonTransmit.android_view_View_postDelayed(this.f, this.i, 5000L);
            this.h = true;
        }
    }

    public C702290RZw(ShortVideoContext shortVideoContext, Effect effect) {
        this.e = effect;
        this.g = shortVideoContext;
    }
}
