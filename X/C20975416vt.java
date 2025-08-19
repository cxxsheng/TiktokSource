package X;

import com.bytedance.android.live.revlink.link.core.service.AnchorUILayoutManager;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16vt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20975416vt implements InterfaceC20900416jn {
    public final AnchorUILayoutManager a;
    public final InterfaceC1641590siA b;
    public final InterfaceC20900716jq c;
    public final CompositeDisposable d;
    public boolean e;

    public final void onSwitchSceneEvent() {
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20901616jz getContext() {
        return this.c;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.c;
    }

    @Override // X.InterfaceC20900416jn, X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20900716jq getContext() {
        return this.c;
    }

    public C20975416vt(AnchorUILayoutManager uiLayoutManager, InterfaceC1641590siA messageService, InterfaceC20900716jq context) {
        Intrinsics.checkNotNullParameter(uiLayoutManager, "uiLayoutManager");
        Intrinsics.checkNotNullParameter(messageService, "messageService");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = uiLayoutManager;
        this.b = messageService;
        this.c = context;
        this.d = new CompositeDisposable();
    }
}
