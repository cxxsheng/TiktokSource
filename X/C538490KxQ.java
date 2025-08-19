package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0KxQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C538490KxQ {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [T, X.0L0s, androidx.fragment.app.Fragment] */
    public static C540270L0s LIZ(final FragmentManager fragmentManager, boolean z) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("EzResultFragment");
        boolean z2 = fragmentFindFragmentByTag instanceof C540270L0s;
        T t2 = fragmentFindFragmentByTag;
        if (!z2) {
            t2 = 0;
        }
        objectRef.element = t2;
        if (t2 == 0) {
            ?? c540270L0s = new C540270L0s();
            Bundle bundle = new Bundle();
            bundle.putBoolean("empty_permission_callback", z);
            c540270L0s.setArguments(bundle);
            objectRef.element = c540270L0s;
            try {
                FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
                fragmentTransactionBeginTransaction.add((Fragment) objectRef.element, "EzResultFragment");
                fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
            } catch (IllegalStateException e) {
                CatcherTrace.reportThrowable(e, "c.b.tim.res.TimonResultFragment$Companion", "gorins2", "java/lang/IllegalStateException", ProfileManager.VERSION);
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "TimonResultFragment$Companion_getOrInstall");
                transmitHandler.post(new Runnable() { // from class: X.0KxR
                    public CallbackRunnable _d_p;

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // java.lang.Runnable
                    public final void run() {
                        FragmentTransaction fragmentTransactionBeginTransaction2 = fragmentManager.beginTransaction();
                        fragmentTransactionBeginTransaction2.add((Fragment) objectRef.element, "EzResultFragment");
                        fragmentTransactionBeginTransaction2.commitNowAllowingStateLoss();
                    }
                });
            }
        }
        return (C540270L0s) objectRef.element;
    }
}
