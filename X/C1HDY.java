package X;

import Y.ACListenerS7S0101000_2;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;

/* renamed from: X.1HDY, reason: invalid class name */
/* loaded from: classes48.dex */
public class C1HDY implements InterfaceC2358421HDp {
    public final /* synthetic */ C2358381HDl LIZ;
    public final /* synthetic */ int LIZIZ;
    public final /* synthetic */ C2358461HDt LIZJ;
    public final /* synthetic */ C1HDW LIZLLL;
    public final /* synthetic */ C1HDV LJ;

    public final void LIZ(int i) {
        if (i != 0) {
            if (i == 1) {
                C2358381HDl c2358381HDl = this.LIZ;
                View view = c2358381HDl.LIZ.get(this.LIZIZ);
                if (view != null) {
                    view.setVisibility(8);
                    ViewGroup viewGroup = (ViewGroup) view.getParent();
                    if (viewGroup != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
                    }
                }
                C2358461HDt c2358461HDt = this.LIZJ;
                c2358461HDt.r = true;
                C1HDQ c1hdq = this.LJ.LIZ;
                int i2 = this.LIZIZ;
                c1hdq.getClass();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2358461HDt, new ACListenerS7S0101000_2(i2, c1hdq, 2));
                return;
            }
            return;
        }
        this.LIZJ.setImageDrawable(this.LIZLLL.LIZIZ());
    }

    public C1HDY(int i, C2358381HDl c2358381HDl, C1HDV c1hdv, C1HDW c1hdw, C2358461HDt c2358461HDt) {
        this.LJ = c1hdv;
        this.LIZ = c2358381HDl;
        this.LIZIZ = i;
        this.LIZJ = c2358461HDt;
        this.LIZLLL = c1hdw;
    }
}
