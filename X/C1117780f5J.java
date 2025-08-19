package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.widget.experiment.TaskPageWidgetSettings;
import com.bytedance.android.ug.expore.widget.guide.TaskPageWidgetGuideManage;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0f5J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1117780f5J extends Fragment implements SceneInterface {
    public static final int g = Math.max(1, TaskPageWidgetSettings.LIZ().getMaxCheckInstallCount());
    public static final long h = Math.max(1L, TaskPageWidgetSettings.LIZ().getCheckTimeInterval());
    public long c;
    public int d;
    public final TransmitHandler e;
    public final RunnableC1117790f5K f;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/ug/expore/widget/guide/CheckTaskPageWidgetInstallEmptyFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "CheckTaskPageWidgetInstallEmptyFragment";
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

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0f5K] */
    public C1117780f5J() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CheckTaskPageWidgetInstallEmptyFragment_<init>_handler");
        this.e = transmitHandler;
        this.f = new Runnable() { // from class: X.0f5K
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FragmentActivity activity = this.a.getActivity();
                if (activity == null) {
                    return;
                }
                if (TaskPageWidgetGuideManage.LIZLLL(activity)) {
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
                C1117780f5J c1117780f5J = this.a;
                int i = c1117780f5J.d;
                c1117780f5J.d = i + 1;
                if (i < C1117780f5J.g) {
                    c1117780f5J.e.postDelayed(this, C1117780f5J.h);
                    return;
                }
                FragmentActivity activity3 = c1117780f5J.getActivity();
                if (activity3 == null) {
                    return;
                }
                FragmentTransaction fragmentTransactionBeginTransaction2 = activity3.getSupportFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction2.remove(c1117780f5J);
                fragmentTransactionBeginTransaction2.commitNowAllowingStateLoss();
            }
        };
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        if (System.currentTimeMillis() - this.c < 300) {
            this.e.postDelayed(this.f, 1000L);
        } else {
            this.d = 0;
            this.e.postDelayed(this.f, 300L);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.c = System.currentTimeMillis();
    }
}
