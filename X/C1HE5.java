package X;

import Y.ACListenerS7S0101000_2;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;

/* renamed from: X.1HE5, reason: invalid class name */
/* loaded from: classes48.dex */
public class C1HE5 implements C1HEI {
    public final /* synthetic */ C1041780d6j LIZ;
    public final /* synthetic */ int LIZIZ;
    public final /* synthetic */ C2358511HDy LIZJ;
    public final /* synthetic */ C1025700cgn LIZLLL;
    public final /* synthetic */ C2358521HDz LJ;

    public final void LIZ(int i) {
        if (i != 0) {
            if (i == 1) {
                C1041780d6j c1041780d6j = this.LIZ;
                View view = c1041780d6j.LIZ.get(this.LIZIZ);
                if (view != null) {
                    view.setVisibility(8);
                    ViewGroup viewGroup = (ViewGroup) view.getParent();
                    if (viewGroup != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
                    }
                }
                C2358511HDy c2358511HDy = this.LIZJ;
                c2358511HDy.r = true;
                C1HE2 c1he2 = this.LJ.LIZ;
                int i2 = this.LIZIZ;
                c1he2.getClass();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2358511HDy, new ACListenerS7S0101000_2(i2, c1he2, 14));
                return;
            }
            return;
        }
        this.LIZJ.setImageDrawable(this.LIZLLL.LIZIZ(this.LJ.LIZIZ));
    }

    public C1HE5(int i, C1041780d6j c1041780d6j, C2358521HDz c2358521HDz, C1025700cgn c1025700cgn, C2358511HDy c2358511HDy) {
        this.LJ = c2358521HDz;
        this.LIZ = c1041780d6j;
        this.LIZIZ = i;
        this.LIZJ = c2358511HDy;
        this.LIZLLL = c1025700cgn;
    }
}
