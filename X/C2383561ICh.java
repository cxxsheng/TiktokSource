package X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.ViewGroup;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.locallife.activity.AwemeDefaultDitoActivity;
import com.bytedance.locallife.dito.Dito;
import com.bytedance.locallife.dito.common.plugin.VirtualRefreshPageTask;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.1ICh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2383561ICh implements C1ICZ, InterfaceC2405371IzE, InterfaceC790590Ut4, InterfaceC1228990hyg {
    public final VirtualRefreshPageTask a;
    public String b;
    public WeakReference<InterfaceC2383571ICi> c;

    @Override // X.InterfaceC2405371IzE
    public final void LIZ() {
    }

    @Override // X.InterfaceC2405371IzE
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC2405371IzE
    public final void onSuccess() {
    }

    @Override // X.C1ICZ
    public final void LIZJ() {
        InterfaceC2383571ICi interfaceC2383571ICi;
        AwemeDefaultDitoActivity awemeDefaultDitoActivityL1;
        WeakReference<InterfaceC2383571ICi> weakReference = this.c;
        if (weakReference != null && (interfaceC2383571ICi = weakReference.get()) != null && (awemeDefaultDitoActivityL1 = interfaceC2383571ICi.L1()) != null) {
            awemeDefaultDitoActivityL1.finish();
        }
        C207612165v.LIZIZ(this);
    }

    @Override // X.InterfaceC1228990hyg
    public final boolean onBackPressed() {
        FragmentActivity activity;
        VirtualRefreshPageTask virtualRefreshPageTask = this.a;
        if (virtualRefreshPageTask.b.LJFF) {
            virtualRefreshPageTask.LIZ();
        }
        VirtualRefreshPageTask virtualRefreshPageTask2 = this.a;
        if (virtualRefreshPageTask2.b.LJ && (activity = virtualRefreshPageTask2.a.getActivity()) != null) {
            activity.finish();
            return false;
        }
        return false;
    }

    public C2383561ICh(VirtualRefreshPageTask virtualRefreshPageTask) {
        Intrinsics.checkNotNullParameter(virtualRefreshPageTask, "virtualRefreshPageTask");
        this.a = virtualRefreshPageTask;
    }

    @Override // X.C1ICZ
    public final ViewGroup LJ(DitoFragment currentFra) {
        Intrinsics.checkNotNullParameter(currentFra, "currentFra");
        return currentFra.kW();
    }

    @Override // X.InterfaceC1228990hyg
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        VirtualRefreshPageTask virtualRefreshPageTask = this.a;
        if (virtualRefreshPageTask.b.LJI) {
            virtualRefreshPageTask.LIZ();
        }
        return this.a.b.LJI;
    }

    @Override // X.InterfaceC2405371IzE
    public final void onMissed(String str) {
        VirtualRefreshPageTask virtualRefreshPageTask = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("route url:");
        sb.append(str);
        sb.append(",target schema is missed");
        VirtualRefreshPageTask.LIZLLL(virtualRefreshPageTask, StringBuilderCache.release(sb), null, 0, 6);
    }

    @Override // X.InterfaceC2405371IzE
    public final void onActionResult(Object obj) {
        String simpleName;
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onActionResult:");
        sb.append(this.b);
        sb.append(",result:");
        if (obj != null) {
            simpleName = obj.getClass().getSimpleName();
        } else {
            simpleName = null;
        }
        sb.append(simpleName);
        c1916390zrO.d("VirtualRefreshPage", StringBuilderCache.release(sb));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDitoActCreate(C1229010hyi event) {
        AwemeDefaultDitoActivity awemeDefaultDitoActivityL1;
        AwemeDefaultDitoActivity awemeDefaultDitoActivityL12;
        Intent intent;
        Intrinsics.checkNotNullParameter(event, "event");
        VirtualRefreshPageTask virtualRefreshPageTask = this.a;
        InterfaceC2383571ICi interfaceC2383571ICi = event.LIZ.get();
        Bundle extras = null;
        if (interfaceC2383571ICi != null) {
            awemeDefaultDitoActivityL1 = interfaceC2383571ICi.L1();
        } else {
            awemeDefaultDitoActivityL1 = null;
        }
        if (!virtualRefreshPageTask.LIZIZ(awemeDefaultDitoActivityL1)) {
            C1916390zrO c1916390zrO = C1916390zrO.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDitoActCreate but not refresh target,");
            InterfaceC2383571ICi interfaceC2383571ICi2 = event.LIZ.get();
            if (interfaceC2383571ICi2 != null && (awemeDefaultDitoActivityL12 = interfaceC2383571ICi2.L1()) != null && (intent = awemeDefaultDitoActivityL12.getIntent()) != null) {
                extras = intent.getExtras();
            }
            sb.append(extras);
            c1916390zrO.d("VirtualRefreshPage", StringBuilderCache.release(sb));
            return;
        }
        WeakReference<InterfaceC2383571ICi> weakReference = event.LIZ;
        this.c = weakReference;
        InterfaceC2383571ICi interfaceC2383571ICi3 = weakReference.get();
        if (interfaceC2383571ICi3 != null) {
            C207612165v.LIZIZ(this);
            interfaceC2383571ICi3.M0();
            interfaceC2383571ICi3.L1().getSupportFragmentManager().addFragmentOnAttachListener(this);
            interfaceC2383571ICi3.l2(this);
        }
    }

    @Override // X.C1ICZ
    public final void LJFF(DitoFragment oldFra, DitoFragment newFra) {
        InterfaceC2383571ICi interfaceC2383571ICi;
        Intrinsics.checkNotNullParameter(oldFra, "oldFra");
        Intrinsics.checkNotNullParameter(newFra, "newFra");
        KeyEventDispatcher.Component activity = newFra.getActivity();
        if ((activity instanceof InterfaceC2383571ICi) && (interfaceC2383571ICi = (InterfaceC2383571ICi) activity) != null) {
            interfaceC2383571ICi.LLLJ(oldFra, newFra);
            interfaceC2383571ICi.LLIIIZ();
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        throw new IllegalArgumentException("target fragment  not attach to activity");
    }

    @Override // X.InterfaceC2405371IzE
    public final void onFail(String str, String str2) {
        VirtualRefreshPageTask virtualRefreshPageTask = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("route url:");
        sb.append(str);
        sb.append(",error:");
        sb.append(str2);
        VirtualRefreshPageTask.LIZLLL(virtualRefreshPageTask, StringBuilderCache.release(sb), null, 0, 6);
    }

    @Override // X.InterfaceC790590Ut4
    public final void LJI(Fragment fragment, FragmentManager fragmentManager) {
        DitoFragment ditoFragment;
        InterfaceC2383571ICi interfaceC2383571ICi;
        AwemeDefaultDitoActivity awemeDefaultDitoActivityL1;
        FragmentManager supportFragmentManager;
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if ((fragment instanceof DitoFragment) && (ditoFragment = (DitoFragment) fragment) != null) {
            C1916390zrO c1916390zrO = C1916390zrO.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onAttachFragment:");
            sb.append(this.b);
            sb.append(",result:");
            sb.append(ditoFragment.getClass().getSimpleName());
            c1916390zrO.d("VirtualRefreshPage", StringBuilderCache.release(sb));
            WeakReference<InterfaceC2383571ICi> weakReference = this.c;
            if (weakReference != null && (interfaceC2383571ICi = weakReference.get()) != null && (awemeDefaultDitoActivityL1 = interfaceC2383571ICi.L1()) != null && (supportFragmentManager = awemeDefaultDitoActivityL1.getSupportFragmentManager()) != null) {
                supportFragmentManager.removeFragmentOnAttachListener(this);
            }
            this.a.LJFF(ditoFragment, false);
        }
    }

    @Override // X.C1ICZ
    public final void LIZLLL(Context context, String url, C16JH routerConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(routerConfig, "routerConfig");
        this.b = url;
        C207612165v.LIZ(this);
        Dito dito = Dito.LIZ;
        InterfaceC1912210zke interfaceC1912210zkeLJIIIZ = C1912680zlP.LJIIIZ();
        if (interfaceC1912210zkeLJIIIZ != null) {
            ((C16JG) interfaceC1912210zkeLJIIIZ).LIZIZ(context, url, routerConfig, this);
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        throw new IllegalArgumentException("app not impl IDitoRouter");
    }
}
