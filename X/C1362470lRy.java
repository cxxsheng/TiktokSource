package X;

import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0lRy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class C1362470lRy {
    public final int LIZ;
    public final int LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final int LJ;
    public final float LJFF;
    public final float LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public final int LJIIIZ;
    public int LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public int LJIILIIL;
    public final boolean LJIILJJIL;

    public int LJFF() {
        return 0;
    }

    public int LIZ() {
        return this.LJIILIIL;
    }

    public boolean LIZIZ() {
        return this.LJIILJJIL;
    }

    public int LIZJ() {
        return this.LIZIZ;
    }

    public int LIZLLL() {
        return this.LJIIJ;
    }

    public int LJ() {
        return this.LJIIJJI;
    }

    public int LJI() {
        return this.LJIIIZ;
    }

    public float LJII() {
        return this.LIZJ;
    }

    public float LJIIIIZZ() {
        return this.LIZLLL;
    }

    public int LJIIIZ() {
        return this.LJIIL;
    }

    public int LJIIJ() {
        return this.LIZ;
    }

    public C1362470lRy() {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        this.LIZ = (int) (UIUtils.getScreenWidth(appContextManager.getApplicationContext()) * 0.8d);
        this.LIZIZ = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), 82.0f);
        this.LIZJ = 17.0f;
        this.LIZLLL = 17.0f;
        this.LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(appContextManager.getApplicationContext().getResources(), R.color.__res_0x7f06010e);
        this.LJFF = UIUtils.dip2Px(appContextManager.getApplicationContext(), 1.0f);
        this.LJI = UIUtils.dip2Px(appContextManager.getApplicationContext(), 1.0f);
        this.LJII = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(appContextManager.getApplicationContext().getResources(), R.color.__res_0x7f060747);
        this.LJIIIIZZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(appContextManager.getApplicationContext().getResources(), R.color.__res_0x7f060095);
        this.LJIIIZ = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), 4.0f);
        this.LJIIJ = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), 28.0f);
        this.LJIIJJI = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), 36.0f);
        this.LJIIL = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), 36.0f);
        this.LJIILIIL = (int) UIUtils.dip2Px(appContextManager.getApplicationContext(), 36.0f);
        this.LJIILJJIL = true;
    }
}
