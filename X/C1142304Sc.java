package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.04Sc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1142304Sc extends Fragment implements SceneInterface {
    public long c;
    public final TransmitHandler d;
    public final RunnableC1142104Sa e;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/widget/guide/CheckAppWidgetInstallEmptyFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "CheckAppWidgetInstallEmptyFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        QmiHandler.removeCallbacksAndMessages2(this.d, null);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        QmiHandler.removeCallbacksAndMessages2(this.d, null);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.04Sa] */
    public C1142304Sc() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CheckAppWidgetInstallEmptyFragment_<init>_handler");
        this.d = transmitHandler;
        this.e = new Runnable() { // from class: X.04Sa
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.getClass();
                Fragment fragment = this.a;
                FragmentActivity activity = fragment.getActivity();
                if (activity != null) {
                    FragmentTransaction fragmentTransactionBeginTransaction = activity.getSupportFragmentManager().beginTransaction();
                    fragmentTransactionBeginTransaction.remove(fragment);
                    fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                }
            }
        };
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        if (System.currentTimeMillis() - this.c < 300) {
            this.d.postDelayed(this.e, 500L);
        } else {
            this.d.postDelayed(this.e, 300L);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.c = System.currentTimeMillis();
    }
}
