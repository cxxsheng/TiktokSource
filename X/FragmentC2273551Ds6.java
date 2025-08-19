package X;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.SceneContextTracker;

/* renamed from: X.1Ds6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class FragmentC2273551Ds6 extends Fragment implements InterfaceC2273601DsB {
    public final C2273611DsC a = C2273611DsC.LJI.OU();

    @Override // X.InterfaceC2273601DsB
    public final C2273611DsC OU() {
        return this.a;
    }

    @Override // android.app.Fragment
    public final void onCreate(Bundle bundle) {
        boolean zPush = SceneContextTracker.push(this, "onCreate", "fragment");
        super.onCreate(bundle);
        setRetainInstance(true);
        SceneContextTracker.pop(zPush);
    }

    public static FragmentC2273551Ds6 LIZ(Activity activity, String str, boolean z, boolean z2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_");
        sb.append("ScopeHolderFragment");
        String strRelease = StringBuilderCache.release(sb);
        FragmentManager fragmentManager = activity.getFragmentManager();
        FragmentC2273551Ds6 fragmentC2273551Ds6 = (FragmentC2273551Ds6) fragmentManager.findFragmentByTag(strRelease);
        if (fragmentC2273551Ds6 != null) {
            if (z) {
                FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
                fragmentTransactionBeginTransaction.remove(fragmentC2273551Ds6);
                C2273811DsW.LIZ(fragmentManager, fragmentTransactionBeginTransaction, z2);
            } else {
                return fragmentC2273551Ds6;
            }
        }
        FragmentC2273551Ds6 fragmentC2273551Ds62 = new FragmentC2273551Ds6();
        FragmentTransaction fragmentTransactionBeginTransaction2 = fragmentManager.beginTransaction();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$FragmentLancet_add(fragmentTransactionBeginTransaction2, fragmentC2273551Ds62, strRelease);
        C2273811DsW.LIZ(fragmentManager, fragmentTransactionBeginTransaction2, z2);
        return fragmentC2273551Ds62;
    }
}
