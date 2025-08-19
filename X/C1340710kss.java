package X;

import X.InterfaceC1340780ksz;
import X.InterfaceC1340790kt0;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kss, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1340710kss<T extends InterfaceC1340790kt0, V extends InterfaceC1340780ksz, RS> implements InterfaceC1340810kt2<T, V, RS>, ByteXGenericLifecycleObserver {
    public final Integer a;
    public final Integer b;
    public final Integer c;
    public final Integer d;
    public V e;
    public DmtToast f;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private final void onDestroy() {
        unBind();
    }

    @Override // X.InterfaceC1340810kt2
    public final void unBind() {
        this.e = null;
        DmtToast dmtToast = this.f;
        if (dmtToast != null) {
            dmtToast.cancel();
        }
        this.f = null;
    }

    public C1340710kss() {
        Integer numValueOf = Integer.valueOf(R.string.__res_0x7f1115b2);
        Integer numValueOf2 = Integer.valueOf(R.string.__res_0x7f1115bb);
        Integer numValueOf3 = Integer.valueOf(R.string.__res_0x7f1115ae);
        this.a = numValueOf;
        this.b = numValueOf2;
        this.c = null;
        this.d = numValueOf3;
    }

    @Override // X.InterfaceC1340810kt2
    public final void LIZJ(boolean z) {
        DmtToast dmtToast = this.f;
        if (dmtToast != null) {
            dmtToast.cancel();
        }
        this.f = null;
    }

    @Override // X.InterfaceC1340810kt2
    public final void LIZLLL(boolean z) {
        Integer num;
        if (z) {
            num = this.b;
        } else {
            num = this.a;
        }
        if (num != null) {
            int iIntValue = num.intValue();
            V v = this.e;
            if (v != null) {
                DmtToast dmtToastMakePositiveToast = DmtToast.makePositiveToast(v.context(), iIntValue);
                dmtToastMakePositiveToast.show();
                this.f = dmtToastMakePositiveToast;
            }
        }
    }

    @Override // X.InterfaceC1340810kt2
    public final void LIZ(Object obj, boolean z) {
        Integer num;
        if (z) {
            num = this.c;
        } else {
            num = this.d;
        }
        if (num != null) {
            int iIntValue = num.intValue();
            V v = this.e;
            if (v != null) {
                DmtToast dmtToastMakePositiveToast = DmtToast.makePositiveToast(v.context(), iIntValue);
                dmtToastMakePositiveToast.show();
                this.f = dmtToastMakePositiveToast;
            }
        }
    }

    @Override // X.InterfaceC1340810kt2
    public final void LIZIZ(V collectView, T collectData, InterfaceC1340110kru client) {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(collectView, "collectView");
        Intrinsics.checkNotNullParameter(collectData, "collectData");
        Intrinsics.checkNotNullParameter(client, "client");
        this.e = collectView;
        Context context = collectView.context();
        if (context != null && (lifecycleOwner = ContextExtKt.getLifecycleOwner(context)) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
    }
}
