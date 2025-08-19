package X;

import android.app.Activity;
import android.view.KeyEvent;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.minigame.merge.miniapp.ad.context.AdContextService;

/* renamed from: X.1CD2, reason: invalid class name */
/* loaded from: classes43.dex */
public abstract class C1CD2 {
    public final C1CD6 a;
    public final C1CDR b;

    public final BdpAppContext LIZLLL() {
        return this.b.getAppContext();
    }

    public final Activity LIZIZ() {
        return LIZLLL().getCurrentActivity();
    }

    public final AdContextService LIZJ() {
        return (AdContextService) LIZLLL().getService(AdContextService.class);
    }

    public final ViewGroup LJ() {
        KeyEvent.Callback videoAdContainer = this.b.getVideoAdContainer();
        if (videoAdContainer == null && LIZIZ() != null) {
            videoAdContainer = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(LIZIZ().getWindow());
        }
        if (videoAdContainer instanceof ViewGroup) {
            return (ViewGroup) videoAdContainer;
        }
        return null;
    }

    public C1CD2(C1CD6 c1cd6, C1CDR c1cdr) {
        this.a = c1cd6;
        this.b = c1cdr;
    }
}
