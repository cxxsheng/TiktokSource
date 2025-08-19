package X;

import android.app.FragmentManager;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;

/* renamed from: X.0wg5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1794060wg5 {
    public final FragmentC1794040wg3 LIZ;

    public C1794060wg5(FragmentActivity fragmentActivity) {
        FragmentC1794040wg3 fragmentC1794040wg3 = (FragmentC1794040wg3) fragmentActivity.getFragmentManager().findFragmentByTag("AvoidOnActivityResult");
        if (fragmentC1794040wg3 == null) {
            fragmentC1794040wg3 = new FragmentC1794040wg3();
            FragmentManager fragmentManager = fragmentActivity.getFragmentManager();
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$FragmentLancet_add(fragmentManager.beginTransaction(), fragmentC1794040wg3, "AvoidOnActivityResult").commitAllowingStateLoss();
            fragmentManager.executePendingTransactions();
        }
        this.LIZ = fragmentC1794040wg3;
    }
}
