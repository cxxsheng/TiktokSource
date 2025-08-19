package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import com.GlobalProxyLancet;
import com.minigame.merge.miniapp.video.core.VideoGestureSupportViewGroup;

/* renamed from: X.1CC1, reason: invalid class name */
/* loaded from: classes43.dex */
public abstract class C1CC1 {
    public View a;
    public boolean b;

    public abstract int LIZIZ();

    public abstract int LIZJ();

    public final void LJ(boolean z) {
        int i;
        this.b = z;
        View view = this.a;
        if (z) {
            i = 0;
        } else {
            i = 4;
        }
        C496360JRv.LJIJJ(view, i);
    }

    public void LIZLLL(Context context, VideoGestureSupportViewGroup videoGestureSupportViewGroup) {
        if (context != null && videoGestureSupportViewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), LIZIZ(), videoGestureSupportViewGroup, true);
            this.a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(videoGestureSupportViewGroup, LIZJ());
        }
    }
}
