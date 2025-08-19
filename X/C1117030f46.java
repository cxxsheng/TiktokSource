package X;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import com.example.ug.explore.api.widget.utils.RomStatusUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f46, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1117030f46 extends Fragment {
    public static final /* synthetic */ int j = 0;
    public long c;
    public int d;
    public final TransmitHandler e;
    public InterfaceC1117050f48 f;
    public C1113350eyA g;
    public final RunnableC1117020f45 h;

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

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0f45] */
    public C1117030f46() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CheckAppWidgetInstallEmptyFragment_<init>_handler");
        this.e = transmitHandler;
        this.h = new Runnable() { // from class: X.0f45
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int length;
                InterfaceC1117050f48 interfaceC1117050f48;
                C1117030f46 c1117030f46 = this.a;
                if (c1117030f46.g == null) {
                    c1117030f46.clear();
                    return;
                }
                AppWidgetUtils appWidgetUtils = AppWidgetUtils.LIZ;
                appWidgetUtils.getClass();
                InstallStatusUtil installStatusUtilLIZIZ = AppWidgetUtils.LIZIZ();
                Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                C1113350eyA c1113350eyA = c1117030f46.g;
                C1113350eyA c1113350eyA2 = null;
                if (c1113350eyA == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("systemGuideConfig");
                    c1113350eyA = null;
                }
                AppWidgetKey appWidgetKey = c1113350eyA.LIZ;
                installStatusUtilLIZIZ.getClass();
                int length2 = InstallStatusUtil.LJ(applicationContext, appWidgetKey).length;
                int[] iArr = C1117000f43.LIZJ;
                if (iArr != null) {
                    length = iArr.length;
                } else {
                    length = 0;
                }
                if (length2 != length) {
                    RomStatusUtil romStatus = appWidgetUtils.getRomStatus();
                    C1113350eyA c1113350eyA3 = this.a.g;
                    if (c1113350eyA3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("systemGuideConfig");
                        c1113350eyA3 = null;
                    }
                    AppWidgetKey appWidgetKey2 = c1113350eyA3.LIZ;
                    romStatus.getClass();
                    if (RomStatusUtil.LIZLLL(appWidgetKey2) && (interfaceC1117050f48 = this.a.f) != null) {
                        interfaceC1117050f48.LIZJ(null);
                    }
                    this.a.clear();
                    return;
                }
                C1117030f46 c1117030f462 = this.a;
                int i = c1117030f462.d;
                c1117030f462.d = i + 1;
                C1113350eyA c1113350eyA4 = c1117030f462.g;
                if (c1113350eyA4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("systemGuideConfig");
                    c1113350eyA4 = null;
                }
                if (i < c1113350eyA4.LIZIZ) {
                    C1117030f46 c1117030f463 = this.a;
                    TransmitHandler transmitHandler2 = c1117030f463.e;
                    C1113350eyA c1113350eyA5 = c1117030f463.g;
                    if (c1113350eyA5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("systemGuideConfig");
                    } else {
                        c1113350eyA2 = c1113350eyA5;
                    }
                    transmitHandler2.postDelayed(this, c1113350eyA2.LIZJ);
                    return;
                }
                InterfaceC1117050f48 interfaceC1117050f482 = this.a.f;
                if (interfaceC1117050f482 != null) {
                    interfaceC1117050f482.LIZ(null);
                }
                this.a.clear();
            }
        };
    }

    public final void clear() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = activity.getSupportFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.remove(this);
        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        if (System.currentTimeMillis() - this.c < 300) {
            this.e.postDelayed(this.h, 500L);
        } else {
            this.d = 0;
            this.e.postDelayed(this.h, 300L);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.c = System.currentTimeMillis();
    }
}
