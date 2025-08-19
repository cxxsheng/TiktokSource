package X;

import android.app.Activity;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import java.lang.ref.WeakReference;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19lw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public abstract class AbstractC21678119lw {
    public WeakReference<Activity> LIZ;
    public final Set<Integer> LIZIZ = new LinkedHashSet();
    public boolean LIZJ;
    public boolean LIZLLL;

    public void LIZJ() {
    }

    public abstract boolean LIZLLL(Activity activity);

    public final void LIZ() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Activity activity;
        Window window;
        GlobalGrayManagerOp globalGrayManagerOp = GlobalGrayManagerOp.INSTANCE;
        WeakReference<Activity> weakReference = this.LIZ;
        if (weakReference != null && (activity = weakReference.get()) != null && (window = activity.getWindow()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        }
        globalGrayManagerOp.getClass();
        GlobalGrayManagerOp.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
        this.LIZJ = true;
        GlobalGrayManagerOp.LIZ.log("do applyToMainActivity", null);
    }

    public final boolean LIZIZ() {
        GlobalGrayManagerOp.INSTANCE.getClass();
        if (!GlobalGrayManagerOp.LJII() || !Intrinsics.areEqual(GlobalGrayManagerOp.LJ().LIZIZ(), "recommend") || this.LIZLLL) {
            return false;
        }
        return true;
    }

    public final void LJ() {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Activity activity;
        Window window;
        GlobalGrayManagerOp globalGrayManagerOp = GlobalGrayManagerOp.INSTANCE;
        WeakReference<Activity> weakReference = this.LIZ;
        if (weakReference != null && (activity = weakReference.get()) != null && (window = activity.getWindow()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        }
        globalGrayManagerOp.getClass();
        GlobalGrayManagerOp.LJIIJJI(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
        this.LIZJ = false;
        GlobalGrayManagerOp.LIZ.log("do resetMainActivity", null);
    }
}
