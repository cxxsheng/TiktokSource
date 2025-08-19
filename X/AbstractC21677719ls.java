package X;

import android.app.Activity;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.lang.ref.WeakReference;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: X.19ls, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public abstract class AbstractC21677719ls {
    public WeakReference<Activity> LIZ;
    public final Set<Integer> LIZIZ = new LinkedHashSet();
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;

    public void LJFF() {
    }

    public abstract boolean LJII();

    public abstract boolean LJIIIIZZ();

    public abstract boolean LJIIIZ(Activity activity);

    public final void LIZ() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Activity activity;
        Window window;
        if (this.LIZJ) {
            return;
        }
        GlobalGrayManager globalGrayManager = GlobalGrayManager.INSTANCE;
        WeakReference<Activity> weakReference = this.LIZ;
        if (weakReference != null && (activity = weakReference.get()) != null && (window = activity.getWindow()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        }
        globalGrayManager.getClass();
        GlobalGrayManager.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
        this.LIZJ = true;
        ALog.i("GlobalGrayManager", "do applyToMainActivity");
    }

    public final void LJI() {
        if (LIZJ()) {
            ALog.i("GlobalGrayManager", "enterMainTab, applyToMainActivity");
            LIZ();
        }
        if (LIZLLL() && LJIIIIZZ()) {
            ALog.i("GlobalGrayManager", "enterMainTab and current is in recommend, applyToMainActivity");
            LIZ();
        }
    }

    public final void LJIIJ() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Activity activity;
        Window window;
        GlobalGrayManager globalGrayManager = GlobalGrayManager.INSTANCE;
        WeakReference<Activity> weakReference = this.LIZ;
        if (weakReference != null && (activity = weakReference.get()) != null && (window = activity.getWindow()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        }
        globalGrayManager.getClass();
        if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setLayerType(0, null);
        }
        this.LIZJ = false;
    }

    public final boolean LIZIZ() {
        GlobalGrayManager.INSTANCE.getClass();
        if (!GlobalGrayManager.LJIIIIZZ() || !GlobalGrayManager.LJI().LJIIJ) {
            return false;
        }
        if ((!GlobalGrayManager.LJI().LJIIIZ && GlobalGrayManager.LIZIZ.isTeenMode()) || this.LJ) {
            return false;
        }
        if (LIZJ() && LJIIIZ(ActivityStack.getTopActivity()) && LJII()) {
            return true;
        }
        if (!LIZLLL() || !LJIIIZ(ActivityStack.getTopActivity()) || !LJII() || !LJIIIIZZ()) {
            return false;
        }
        return true;
    }

    public final boolean LIZJ() {
        GlobalGrayManager.INSTANCE.getClass();
        if (!GlobalGrayManager.LJIIIIZZ() || !GlobalGrayManager.LJI().LIZIZ() || GlobalGrayManager.LIZLLL < GlobalGrayManager.LJI().LIZIZ || GlobalGrayManager.LIZLLL > GlobalGrayManager.LJI().LIZJ || this.LIZLLL) {
            return false;
        }
        if (!GlobalGrayManager.LJI().LJIIIZ && GlobalGrayManager.LIZIZ.isTeenMode()) {
            return false;
        }
        return true;
    }

    public final boolean LIZLLL() {
        GlobalGrayManager.INSTANCE.getClass();
        if (!GlobalGrayManager.LJIIIIZZ() || !GlobalGrayManager.LJI().LIZJ() || GlobalGrayManager.LIZLLL < GlobalGrayManager.LJI().LIZIZ || GlobalGrayManager.LIZLLL > GlobalGrayManager.LJI().LIZJ || this.LIZLLL) {
            return false;
        }
        if (!GlobalGrayManager.LJI().LJIIIZ && GlobalGrayManager.LIZIZ.isTeenMode()) {
            return false;
        }
        return true;
    }

    public final void LJ(int i) {
        this.LIZIZ.add(Integer.valueOf(i));
        GlobalGrayManager.INSTANCE.getClass();
        int i2 = GlobalGrayManager.LJI().LJIIIIZZ;
        if (i2 > 0 && this.LIZIZ.size() > i2) {
            this.LIZLLL = true;
            LJIIJ();
            ALog.i("GlobalGrayManager", "hasExceedConsumeCount, resetMainActivity");
        }
    }
}
