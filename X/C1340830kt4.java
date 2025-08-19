package X;

import X.InterfaceC1340780ksz;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.dux.tools.ContextExtKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.favorites.model.CollectsResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.IProfileOutService;
import com.ss.android.ugc.aweme.profile.ProfileOutServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kt4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1340830kt4<V extends InterfaceC1340780ksz> extends AbstractC1340820kt3<C1341050ktQ, V, CollectsResponse> implements ByteXGenericLifecycleObserver {
    public final int d = R.string.__res_0x7f1115b2;
    public final int e = R.string.__res_0x7f1115bb;
    public final int f = R.string.__res_0x7f1115ae;
    public DmtToast g;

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

    @Override // X.AbstractC1340820kt3, X.InterfaceC1340810kt2
    public final void unBind() {
        super.unBind();
        DmtToast dmtToast = this.g;
        if (dmtToast != null) {
            dmtToast.cancel();
        }
        this.g = null;
    }

    @Override // X.InterfaceC1340810kt2
    public final void LIZJ(boolean z) {
        DmtToast dmtToast = this.g;
        if (dmtToast != null) {
            dmtToast.cancel();
        }
        this.g = null;
    }

    @Override // X.InterfaceC1340810kt2
    public final void LIZLLL(boolean z) {
        int i;
        if (z) {
            i = this.e;
        } else {
            i = this.d;
        }
        V v = this.c;
        if (v != null) {
            DmtToast dmtToastMakePositiveToast = DmtToast.makePositiveToast(v.context(), i);
            dmtToastMakePositiveToast.show();
            this.g = dmtToastMakePositiveToast;
        }
    }

    @Override // X.InterfaceC1340810kt2
    public final void LIZ(Object obj, boolean z) {
        Aweme aweme;
        InterfaceC1340110kru interfaceC1340110kru;
        String strLJI;
        CollectsResponse response = (CollectsResponse) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        if (!z) {
            V v = this.c;
            if (v != null) {
                DmtToast dmtToastMakePositiveToast = DmtToast.makePositiveToast(v.context(), this.f);
                dmtToastMakePositiveToast.show();
                this.g = dmtToastMakePositiveToast;
                return;
            }
            return;
        }
        C1341050ktQ c1341050ktQ = (C1341050ktQ) this.b;
        if (c1341050ktQ == null || (aweme = c1341050ktQ.LIZ) == null || (interfaceC1340110kru = this.a) == null || (strLJI = interfaceC1340110kru.LJI()) == null) {
            return;
        }
        IProfileOutService iProfileOutServiceLIZ = ProfileOutServiceImpl.LIZ();
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        iProfileOutServiceLIZ.LJJJ(1, 2, aweme, aid, strLJI, response.LJJLIIJ(), response.LJJLIIIJLJLI(), this.c, null);
    }

    @Override // X.AbstractC1340820kt3, X.InterfaceC1340810kt2
    public final void LIZIZ(InterfaceC1340780ksz collectView, InterfaceC1340790kt0 collectData, InterfaceC1340110kru client) {
        Context context;
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        Intrinsics.checkNotNullParameter(collectView, "collectView");
        Intrinsics.checkNotNullParameter(collectData, "collectData");
        Intrinsics.checkNotNullParameter(client, "client");
        super.LIZIZ(collectView, collectData, client);
        V v = this.c;
        if (v != null && (context = v.context()) != null && (lifecycleOwner = ContextExtKt.getLifecycleOwner(context)) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
    }
}
