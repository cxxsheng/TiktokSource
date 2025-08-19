package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.closefriends.experiment.CloseFriendsSettings;
import com.ss.android.ugc.aweme.closefriends.widget.CloseFriendsWidgetManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0f8Y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1119790f8Y extends Fragment implements SceneInterface {
    public static final int h = Math.max(1, CloseFriendsSettings.LIZ().getMaxCheckInstallCount());
    public static final long j = Math.max(1L, CloseFriendsSettings.LIZ().getCheckTimeInterval());
    public long c;
    public int d;
    public final TransmitHandler e;
    public InterfaceC443290HJs f;
    public final RunnableC1119780f8X g;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/closefriends/widget/guide/CheckWidgetInstallEmptyFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "CheckWidgetInstallEmptyFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        QmiHandler.removeCallbacksAndMessages2(this.e, null);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        QmiHandler.removeCallbacksAndMessages2(this.e, null);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0f8X] */
    public C1119790f8Y() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CheckWidgetInstallEmptyFragment_<init>_handler");
        this.e = transmitHandler;
        this.g = new Runnable() { // from class: X.0f8X
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FragmentActivity activity = this.a.getActivity();
                if (activity == null) {
                    return;
                }
                CloseFriendsWidgetManager.LIZ.getClass();
                if (CloseFriendsWidgetManager.LIZLLL(activity)) {
                    Fragment fragment = this.a;
                    FragmentActivity activity2 = fragment.getActivity();
                    if (activity2 != null) {
                        FragmentTransaction fragmentTransactionBeginTransaction = activity2.getSupportFragmentManager().beginTransaction();
                        fragmentTransactionBeginTransaction.remove(fragment);
                        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                        return;
                    }
                    return;
                }
                C1119790f8Y c1119790f8Y = this.a;
                int i = c1119790f8Y.d;
                c1119790f8Y.d = i + 1;
                if (i < C1119790f8Y.h) {
                    c1119790f8Y.e.postDelayed(this, C1119790f8Y.j);
                    return;
                }
                InterfaceC443290HJs interfaceC443290HJs = c1119790f8Y.f;
                if (interfaceC443290HJs != null) {
                    interfaceC443290HJs.LIZJ();
                }
                Fragment fragment2 = this.a;
                FragmentActivity activity3 = fragment2.getActivity();
                if (activity3 == null) {
                    return;
                }
                FragmentTransaction fragmentTransactionBeginTransaction2 = activity3.getSupportFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction2.remove(fragment2);
                fragmentTransactionBeginTransaction2.commitNowAllowingStateLoss();
            }
        };
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        if (System.currentTimeMillis() - this.c < 300) {
            this.e.postDelayed(this.g, 1000L);
        } else {
            this.d = 0;
            this.e.postDelayed(this.g, 300L);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.c = System.currentTimeMillis();
    }
}
