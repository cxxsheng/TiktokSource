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
import com.bytedance.locallife.activity.AwemeDefaultDitoActivity;
import com.bytedance.locallife.dito.Dito;
import com.bytedance.locallife.dito.common.plugin.VirtualRefreshPageTask;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.1ICg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2383551ICg implements C1ICZ, InterfaceC2405371IzE {
    public final VirtualRefreshPageTask a;
    public String b;
    public DitoFragment c;
    public boolean d;
    public boolean e;

    @Override // X.InterfaceC2405371IzE
    public final void LIZ() {
    }

    @Override // X.InterfaceC2405371IzE
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC2405371IzE
    public final void onSuccess() {
        if (!this.d) {
            this.e = true;
            onFail(this.b, "check url is match container,no page target create");
        }
    }

    @Override // X.C1ICZ
    public final void LIZJ() {
        FragmentManager fragmentManagerLIZ;
        FragmentTransaction fragmentTransactionBeginTransaction;
        DitoFragment ditoFragment = this.c;
        if (ditoFragment != null && ditoFragment.isAdded() && (fragmentManagerLIZ = C2219611BnI.LIZ(ditoFragment)) != null && (fragmentTransactionBeginTransaction = fragmentManagerLIZ.beginTransaction()) != null) {
            DitoFragment ditoFragment2 = this.c;
            Intrinsics.checkNotNull(ditoFragment2);
            fragmentTransactionBeginTransaction.remove(ditoFragment2);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    public C2383551ICg(VirtualRefreshPageTask virtualRefreshPageTask) {
        Intrinsics.checkNotNullParameter(virtualRefreshPageTask, "virtualRefreshPageTask");
        this.a = virtualRefreshPageTask;
    }

    @Override // X.C1ICZ
    public final ViewGroup LJ(DitoFragment currentFra) {
        FrameLayout frameLayout;
        Intrinsics.checkNotNullParameter(currentFra, "currentFra");
        if (currentFra.A == null) {
            View view = currentFra.getView();
            if (view != null) {
                frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f93);
            } else {
                frameLayout = null;
            }
            currentFra.A = frameLayout;
        }
        return currentFra.A;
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

    /* JADX WARN: Removed duplicated region for block: B:13:0x004e A[Catch: all -> 0x0077, TryCatch #0 {all -> 0x0077, blocks: (B:7:0x0030, B:9:0x0034, B:11:0x0039, B:19:0x0071, B:13:0x004e, B:17:0x005e, B:18:0x0066), top: B:26:0x0030 }] */
    @Override // X.InterfaceC2405371IzE
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onActionResult(java.lang.Object r7) {
        /*
            r6 = this;
            X.0zrO r2 = X.C1916390zrO.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onActionResult:"
            r1.append(r0)
            java.lang.String r0 = r6.b
            r1.append(r0)
            java.lang.String r0 = ",result:"
            r1.append(r0)
            r3 = 0
            if (r7 == 0) goto L2e
            java.lang.Class r0 = r7.getClass()
            java.lang.String r0 = r0.getSimpleName()
        L20:
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "VirtualRefreshPage"
            r2.d(r0, r1)
            r5 = 0
            goto L30
        L2e:
            r0 = r3
            goto L20
        L30:
            boolean r0 = r7 instanceof com.bytedance.locallife.dito.core.DitoFragment     // Catch: java.lang.Throwable -> L77
            if (r0 == 0) goto L4e
            r2 = r7
            com.bytedance.locallife.dito.core.DitoFragment r2 = (com.bytedance.locallife.dito.core.DitoFragment) r2     // Catch: java.lang.Throwable -> L77
            if (r2 == 0) goto L4e
            r6.c = r2     // Catch: java.lang.Throwable -> L77
            r1 = 1
            r6.d = r1     // Catch: java.lang.Throwable -> L77
            com.bytedance.locallife.dito.common.plugin.VirtualRefreshPageTask r0 = r6.a     // Catch: java.lang.Throwable -> L77
            com.bytedance.locallife.dito.core.DitoFragment r0 = r0.a     // Catch: java.lang.Throwable -> L77
            LJI(r0, r2)     // Catch: java.lang.Throwable -> L77
            com.bytedance.locallife.dito.common.plugin.VirtualRefreshPageTask r0 = r6.a     // Catch: java.lang.Throwable -> L77
            r0.LJFF(r2, r1)     // Catch: java.lang.Throwable -> L77
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L77
            if (r0 != 0) goto L71
        L4e:
            com.bytedance.locallife.dito.common.plugin.VirtualRefreshPageTask r2 = r6.a     // Catch: java.lang.Throwable -> L77
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L77
            java.lang.String r0 = "create result error,result target is:"
            r1.append(r0)     // Catch: java.lang.Throwable -> L77
            if (r7 == 0) goto L5c
            goto L5e
        L5c:
            r0 = r3
            goto L66
        L5e:
            java.lang.Class r0 = r7.getClass()     // Catch: java.lang.Throwable -> L77
            java.lang.String r0 = r0.getSimpleName()     // Catch: java.lang.Throwable -> L77
        L66:
            r1.append(r0)     // Catch: java.lang.Throwable -> L77
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L77
            r0 = 6
            com.bytedance.locallife.dito.common.plugin.VirtualRefreshPageTask.LIZLLL(r2, r1, r3, r5, r0)     // Catch: java.lang.Throwable -> L77
        L71:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L77
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L77
            goto L8a
        L77:
            r4 = move-exception
            java.lang.String r3 = "c.b.lo.dit.com.plu.dia21"
            java.lang.String r2 = "oactres"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L8a:
            java.lang.Throwable r3 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r3 == 0) goto Laa
            com.bytedance.locallife.dito.common.plugin.VirtualRefreshPageTask r2 = r6.a
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onActionResult error:"
            r1.append(r0)
            java.lang.String r0 = r3.getMessage()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = 4
            com.bytedance.locallife.dito.common.plugin.VirtualRefreshPageTask.LIZLLL(r2, r1, r3, r5, r0)
        Laa:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2383551ICg.onActionResult(java.lang.Object):void");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDitoActCreate2(C1229010hyi event) {
        Bundle extras;
        AwemeDefaultDitoActivity awemeDefaultDitoActivityL1;
        AwemeDefaultDitoActivity awemeDefaultDitoActivityL12;
        AwemeDefaultDitoActivity awemeDefaultDitoActivityL13;
        Intent intent;
        AwemeDefaultDitoActivity awemeDefaultDitoActivityL14;
        Intent intent2;
        Intrinsics.checkNotNullParameter(event, "event");
        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDitoActCreate====>,");
        InterfaceC2383571ICi interfaceC2383571ICi = event.LIZ.get();
        Bundle extras2 = null;
        if (interfaceC2383571ICi != null && (awemeDefaultDitoActivityL14 = interfaceC2383571ICi.L1()) != null && (intent2 = awemeDefaultDitoActivityL14.getIntent()) != null) {
            extras = intent2.getExtras();
        } else {
            extras = null;
        }
        sb.append(extras);
        c1916390zrO.d("VirtualRefreshPage", StringBuilderCache.release(sb));
        VirtualRefreshPageTask virtualRefreshPageTask = this.a;
        InterfaceC2383571ICi interfaceC2383571ICi2 = event.LIZ.get();
        if (interfaceC2383571ICi2 != null) {
            awemeDefaultDitoActivityL1 = interfaceC2383571ICi2.L1();
        } else {
            awemeDefaultDitoActivityL1 = null;
        }
        if (!virtualRefreshPageTask.LIZIZ(awemeDefaultDitoActivityL1)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onDitoActCreate but not refresh target,");
            InterfaceC2383571ICi interfaceC2383571ICi3 = event.LIZ.get();
            if (interfaceC2383571ICi3 != null && (awemeDefaultDitoActivityL13 = interfaceC2383571ICi3.L1()) != null && (intent = awemeDefaultDitoActivityL13.getIntent()) != null) {
                extras2 = intent.getExtras();
            }
            sb2.append(extras2);
            c1916390zrO.d("VirtualRefreshPage", StringBuilderCache.release(sb2));
            return;
        }
        InterfaceC2383571ICi interfaceC2383571ICi4 = event.LIZ.get();
        if (interfaceC2383571ICi4 != null && (awemeDefaultDitoActivityL12 = interfaceC2383571ICi4.L1()) != null) {
            awemeDefaultDitoActivityL12.finish();
        }
        C207612165v.LIZIZ(this);
    }

    public static void LJI(DitoFragment ditoFragment, DitoFragment ditoFragment2) {
        FragmentTransaction fragmentTransactionBeginTransaction;
        Object parent;
        FragmentManager fragmentManagerLIZ = C2219611BnI.LIZ(ditoFragment);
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

    @Override // X.C1ICZ
    public final void LJFF(DitoFragment oldFra, DitoFragment newFra) {
        FragmentManager fragmentManagerLIZ;
        FragmentTransaction fragmentTransactionBeginTransaction;
        Intrinsics.checkNotNullParameter(oldFra, "oldFra");
        Intrinsics.checkNotNullParameter(newFra, "newFra");
        if (this.e) {
            C207612165v.LIZIZ(this);
        }
        if (newFra.isAdded() && (fragmentManagerLIZ = C2219611BnI.LIZ(newFra)) != null && (fragmentTransactionBeginTransaction = fragmentManagerLIZ.beginTransaction()) != null) {
            if (!newFra.isVisible()) {
                fragmentTransactionBeginTransaction.show(newFra);
            }
            fragmentTransactionBeginTransaction.remove(oldFra);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            return;
        }
        throw new IllegalArgumentException("fragment not attached");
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

    @Override // X.C1ICZ
    public final void LIZLLL(Context context, String url, C16JH routerConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(routerConfig, "routerConfig");
        C207612165v.LIZ(this);
        this.b = url;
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
