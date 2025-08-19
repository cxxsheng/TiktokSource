package X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.dito.Dito;
import com.bytedance.ies.ugc.aweme.dito.base.AwemeDitoBaseActivity;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.ies.ugc.aweme.dito.plugin.VirtualRefreshPageTask;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.1ICe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2383531ICe implements C1ICX, InterfaceC2405311Iz8, InterfaceC790590Ut4, InterfaceC1297760jlb {
    public final VirtualRefreshPageTask a;
    public String b;
    public WeakReference<AwemeDitoBaseActivity> c;

    @Override // X.InterfaceC2405311Iz8
    public final void LIZ() {
    }

    @Override // X.InterfaceC2405311Iz8
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC2405311Iz8
    public final void onSuccess() {
    }

    @Override // X.C1ICX
    public final void LIZJ() {
        AwemeDitoBaseActivity awemeDitoBaseActivity;
        WeakReference<AwemeDitoBaseActivity> weakReference = this.c;
        if (weakReference != null && (awemeDitoBaseActivity = weakReference.get()) != null) {
            awemeDitoBaseActivity.finish();
        }
        EventBusWrapper.unregister(this);
    }

    @Override // X.InterfaceC1297760jlb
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

    public C2383531ICe(VirtualRefreshPageTask virtualRefreshPageTask) {
        Intrinsics.checkNotNullParameter(virtualRefreshPageTask, "virtualRefreshPageTask");
        this.a = virtualRefreshPageTask;
    }

    @Override // X.C1ICX
    public final ViewGroup LJ(DitoFragment currentFra) {
        Intrinsics.checkNotNullParameter(currentFra, "currentFra");
        return currentFra.gW();
    }

    @Override // X.InterfaceC1297760jlb
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        VirtualRefreshPageTask virtualRefreshPageTask = this.a;
        if (virtualRefreshPageTask.b.LJI) {
            virtualRefreshPageTask.LIZ();
        }
        return this.a.b.LJI;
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

    @Override // X.InterfaceC2405311Iz8
    public final void onActionResult(Object obj) {
        String simpleName;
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
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onDitoActCreate(C1229020hyj event) {
        Bundle extras;
        Intent intent;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!this.a.LIZIZ(event.LIZ.get())) {
            C1916670zrq c1916670zrq = C1916670zrq.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDitoActCreate but not refresh target,");
            AwemeDitoBaseActivity awemeDitoBaseActivity = event.LIZ.get();
            if (awemeDitoBaseActivity != null && (intent = awemeDitoBaseActivity.getIntent()) != null) {
                extras = intent.getExtras();
            } else {
                extras = null;
            }
            sb.append(extras);
            c1916670zrq.d("VirtualRefreshPage", StringBuilderCache.release(sb));
            return;
        }
        WeakReference<AwemeDitoBaseActivity> weakReference = event.LIZ;
        this.c = weakReference;
        AwemeDitoBaseActivity awemeDitoBaseActivity2 = weakReference.get();
        if (awemeDitoBaseActivity2 != null) {
            EventBusWrapper.unregister(this);
            awemeDitoBaseActivity2.M0();
            awemeDitoBaseActivity2.getSupportFragmentManager().addFragmentOnAttachListener(this);
            awemeDitoBaseActivity2.b = this;
        }
    }

    @Override // X.C1ICX
    public final void LIZLLL(DitoFragment oldFra, DitoFragment newFra) {
        AwemeDitoBaseActivity awemeDitoBaseActivity;
        Intrinsics.checkNotNullParameter(oldFra, "oldFra");
        Intrinsics.checkNotNullParameter(newFra, "newFra");
        FragmentActivity activity = newFra.getActivity();
        if ((activity instanceof AwemeDitoBaseActivity) && (awemeDitoBaseActivity = (AwemeDitoBaseActivity) activity) != null) {
            awemeDitoBaseActivity.X3(oldFra, newFra);
            awemeDitoBaseActivity.a = true;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(awemeDitoBaseActivity.getWindow()).setAlpha(1.0f);
            awemeDitoBaseActivity.b = null;
            return;
        }
        throw new IllegalArgumentException("target fragment  not attach to activity");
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

    @Override // X.InterfaceC790590Ut4
    public final void LJI(Fragment fragment, FragmentManager fragmentManager) {
        DitoFragment ditoFragment;
        AwemeDitoBaseActivity awemeDitoBaseActivity;
        FragmentManager supportFragmentManager;
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if ((fragment instanceof DitoFragment) && (ditoFragment = (DitoFragment) fragment) != null) {
            C1916670zrq c1916670zrq = C1916670zrq.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onAttachFragment:");
            sb.append(this.b);
            sb.append(",result:");
            sb.append(ditoFragment.getClass().getSimpleName());
            c1916670zrq.d("VirtualRefreshPage", StringBuilderCache.release(sb));
            WeakReference<AwemeDitoBaseActivity> weakReference = this.c;
            if (weakReference != null && (awemeDitoBaseActivity = weakReference.get()) != null && (supportFragmentManager = awemeDitoBaseActivity.getSupportFragmentManager()) != null) {
                supportFragmentManager.removeFragmentOnAttachListener(this);
            }
            this.a.LJFF(ditoFragment, false);
        }
    }

    @Override // X.C1ICX
    public final void LJFF(Context context, String url, C16JI routerConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(routerConfig, "routerConfig");
        this.b = url;
        EventBusWrapper.register(this);
        Dito dito = Dito.LIZ;
        C16JK c16jk = (C16JK) Dito.LIZ().LIZ(C16JK.class);
        if (c16jk != null) {
            c16jk.LIZ(context, url, routerConfig, this);
            return;
        }
        throw new IllegalArgumentException("app not impl IDitoRouter");
    }
}
