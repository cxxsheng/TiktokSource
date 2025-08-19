package X;

import android.content.Context;
import android.view.View;
import android.widget.ProgressBar;
import com.GlobalProxyLancet;
import com.minigame.merge.miniapp.video.core.VideoGestureSupportViewGroup;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.1CC2, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CC2 extends C1CC1 {
    public ProgressBar c;
    public int d;

    @Override // X.C1CC1
    public final int LIZIZ() {
        return R.layout.__res_0x7f0d259e;
    }

    @Override // X.C1CC1
    public final int LIZJ() {
        return R.id.nrq;
    }

    @Override // X.C1CC1
    public final void LIZLLL(Context context, VideoGestureSupportViewGroup videoGestureSupportViewGroup) {
        super.LIZLLL(context, videoGestureSupportViewGroup);
        View view = this.a;
        if (view == null) {
            return;
        }
        this.c = (ProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nrq);
    }
}
