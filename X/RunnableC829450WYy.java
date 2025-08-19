package X;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldActivity;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WYy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class RunnableC829450WYy implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ WorldActivity a;

    public RunnableC829450WYy(WorldActivity worldActivity) {
        this.a = worldActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LogUtil.LIZ("WorldActivity", "dismissAllDialog");
        try {
            List<Fragment> fragments = this.a.getSupportFragmentManager().getFragments();
            Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
            for (Fragment fragment : fragments) {
                if (fragment instanceof DialogFragment) {
                    if (((DialogFragment) fragment).isAdded()) {
                        Lazy lazy = LogUtil.LIZ;
                        LogUtil.LIZ("WorldActivity", "dismiss dialog fragment:" + fragment);
                        ((DialogFragment) fragment).dismiss();
                    } else {
                        Lazy lazy2 = LogUtil.LIZ;
                        LogUtil.LJI("WorldActivity", "try dismiss dialog fragment:" + fragment + ", but is not added");
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.world.WorldActivity$dismissAllDialog$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
            LogUtil.LIZJ("WorldActivity", "dismiss DialogFragment error", th);
        }
    }
}
