package X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.Dito;
import com.bytedance.ies.ugc.aweme.dito.base.AwemeDitoBaseActivity;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.ies.ugc.aweme.dito.plugin.VirtualRefreshPageTask;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.1ICf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2383541ICf implements C1ICX, InterfaceC2405311Iz8 {
    public final VirtualRefreshPageTask a;
    public String b;
    public DitoFragment c;
    public boolean d;
    public boolean e;

    @Override // X.InterfaceC2405311Iz8
    public final void LIZ() {
    }

    @Override // X.InterfaceC2405311Iz8
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC2405311Iz8
    public final void onSuccess() {
        if (!this.d) {
            this.e = true;
            onFail(this.b, "check url is match container,no page target create");
        }
    }

    @Override // X.C1ICX
    public final void LIZJ() {
        FragmentManager fragmentManagerLIZ;
        FragmentTransaction fragmentTransactionBeginTransaction;
        DitoFragment ditoFragment = this.c;
        if (ditoFragment != null && ditoFragment.isAdded() && (fragmentManagerLIZ = C2219601BnH.LIZ(ditoFragment)) != null && (fragmentTransactionBeginTransaction = fragmentManagerLIZ.beginTransaction()) != null) {
            DitoFragment ditoFragment2 = this.c;
            Intrinsics.checkNotNull(ditoFragment2);
            fragmentTransactionBeginTransaction.remove(ditoFragment2);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    public C2383541ICf(VirtualRefreshPageTask virtualRefreshPageTask) {
        Intrinsics.checkNotNullParameter(virtualRefreshPageTask, "virtualRefreshPageTask");
        this.a = virtualRefreshPageTask;
    }

    @Override // X.C1ICX
    public final ViewGroup LJ(DitoFragment currentFra) {
        FrameLayout frameLayout;
        Intrinsics.checkNotNullParameter(currentFra, "currentFra");
        if (currentFra.B == null) {
            View view = currentFra.getView();
            if (view != null) {
                frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f93);
            } else {
                frameLayout = null;
            }
            currentFra.B = frameLayout;
        }
        return currentFra.B;
    }

    @Override // X.InterfaceC2405311Iz8
    public final void onMissed(String str) {
        VirtualRefreshPageTask virtualRefreshPageTask = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("route url:");
        sb.append(str);
        sb.append(",target schema is missed");
        VirtualRefreshPageTask.LIZLLL(virtualRefreshPageTask, StringBuilderCache.release(sb), null, 0, 6);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDitoActCreate2(C1229020hyj event) {
        Bundle extras;
        Intent intent;
        Intent intent2;
        Intrinsics.checkNotNullParameter(event, "event");
        C1916670zrq c1916670zrq = C1916670zrq.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDitoActCreate====>,");
        AwemeDitoBaseActivity awemeDitoBaseActivity = event.LIZ.get();
        Bundle extras2 = null;
        if (awemeDitoBaseActivity != null && (intent2 = awemeDitoBaseActivity.getIntent()) != null) {
            extras = intent2.getExtras();
        } else {
            extras = null;
        }
        sb.append(extras);
        c1916670zrq.d("VirtualRefreshPage", StringBuilderCache.release(sb));
        if (!this.a.LIZIZ(event.LIZ.get())) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onDitoActCreate but not refresh target,");
            AwemeDitoBaseActivity awemeDitoBaseActivity2 = event.LIZ.get();
            if (awemeDitoBaseActivity2 != null && (intent = awemeDitoBaseActivity2.getIntent()) != null) {
                extras2 = intent.getExtras();
            }
            sb2.append(extras2);
            c1916670zrq.d("VirtualRefreshPage", StringBuilderCache.release(sb2));
            return;
        }
        AwemeDitoBaseActivity awemeDitoBaseActivity3 = event.LIZ.get();
        if (awemeDitoBaseActivity3 != null) {
            awemeDitoBaseActivity3.finish();
        }
        EventBusWrapper.unregister(this);
    }

    @Override // X.InterfaceC2405311Iz8
    public final void onActionResult(Object obj) {
        String simpleName;
        Object objCreateFailure;
        String simpleName2;
        DitoFragment ditoFragment;
        C1916670zrq c1916670zrq = C1916670zrq.LIZ;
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
        c1916670zrq.d("VirtualRefreshPage", StringBuilderCache.release(sb));
        try {
            if ((obj instanceof DitoFragment) && (ditoFragment = (DitoFragment) obj) != null) {
                this.c = ditoFragment;
                this.d = true;
                LJI(this.a.a, ditoFragment);
                this.a.LJFF(ditoFragment, true);
            } else {
                VirtualRefreshPageTask virtualRefreshPageTask = this.a;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("create result error,result target is:");
                if (obj == null) {
                    simpleName2 = null;
                } else {
                    simpleName2 = obj.getClass().getSimpleName();
                }
                sb2.append(simpleName2);
                VirtualRefreshPageTask.LIZLLL(virtualRefreshPageTask, StringBuilderCache.release(sb2), null, 0, 6);
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.dit.plu.dia21", "oactres", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            VirtualRefreshPageTask virtualRefreshPageTask2 = this.a;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("onActionResult error:");
            sb3.append(thM1869exceptionOrNullimpl.getMessage());
            VirtualRefreshPageTask.LIZLLL(virtualRefreshPageTask2, StringBuilderCache.release(sb3), thM1869exceptionOrNullimpl, 0, 4);
        }
    }

    public static void LJI(DitoFragment ditoFragment, DitoFragment ditoFragment2) {
        FragmentTransaction fragmentTransactionBeginTransaction;
        Object parent;
        FragmentManager fragmentManagerLIZ = C2219601BnH.LIZ(ditoFragment);
        if (fragmentManagerLIZ != null && (fragmentTransactionBeginTransaction = fragmentManagerLIZ.beginTransaction()) != null) {
            View view = ditoFragment.getView();
            if (view != null) {
                parent = view.getParent();
            } else {
                parent = null;
            }
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
            fragmentTransactionBeginTransaction.add(((View) parent).getId(), ditoFragment2);
            fragmentTransactionBeginTransaction.hide(ditoFragment2);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            return;
        }
        throw new IllegalArgumentException("fragment not attached");
    }

    @Override // X.C1ICX
    public final void LIZLLL(DitoFragment oldFra, DitoFragment newFra) {
        FragmentManager fragmentManagerLIZ;
        FragmentTransaction fragmentTransactionBeginTransaction;
        Intrinsics.checkNotNullParameter(oldFra, "oldFra");
        Intrinsics.checkNotNullParameter(newFra, "newFra");
        if (this.e) {
            EventBusWrapper.unregister(this);
        }
        if (newFra.isAdded() && (fragmentManagerLIZ = C2219601BnH.LIZ(newFra)) != null && (fragmentTransactionBeginTransaction = fragmentManagerLIZ.beginTransaction()) != null) {
            if (!newFra.isVisible()) {
                fragmentTransactionBeginTransaction.show(newFra);
            }
            fragmentTransactionBeginTransaction.remove(oldFra);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            return;
        }
        throw new IllegalArgumentException("fragment not attached");
    }

    @Override // X.InterfaceC2405311Iz8
    public final void onFail(String str, String str2) {
        VirtualRefreshPageTask virtualRefreshPageTask = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("route url:");
        sb.append(str);
        sb.append(",error:");
        sb.append(str2);
        VirtualRefreshPageTask.LIZLLL(virtualRefreshPageTask, StringBuilderCache.release(sb), null, 0, 6);
    }

    @Override // X.C1ICX
    public final void LJFF(Context context, String url, C16JI routerConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(routerConfig, "routerConfig");
        EventBusWrapper.register(this);
        this.b = url;
        Dito dito = Dito.LIZ;
        C16JK c16jk = (C16JK) Dito.LIZ().LIZ(C16JK.class);
        if (c16jk != null) {
            c16jk.LIZ(context, url, routerConfig, this);
            return;
        }
        throw new IllegalArgumentException("app not impl IDitoRouter");
    }
}
