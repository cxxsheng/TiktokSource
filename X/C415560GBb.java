package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectAbility;
import com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectHandler;
import com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectHandler$LifeObserver$onPauseUrl$1;
import com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectHandler$LifeObserver$onRemoveUrl$1;
import com.ss.android.ugc.aweme.commerce.sdk.preconnect.PreConnectServiceKt;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GBb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C415560GBb implements InterfaceC415790GBy, ByteXGenericLifecycleObserver {
    public final InterfaceC415590GBe a;
    public final int b;
    public final /* synthetic */ PreConnectHandler c;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            dropLifecycleModel();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void dropLifecycleModel() {
        Lazy lazy = PreConnectServiceKt.LIZ;
        C415800GBz.LIZ(C415800GBz.b, null, new PreConnectHandler$LifeObserver$onRemoveUrl$1(this.c, this, null), 3);
    }

    @Override // X.InterfaceC415790GBy
    public final void onStart() {
        Lazy lazy = PreConnectServiceKt.LIZ;
        PreConnectAbility.LIZ.getClass();
        PreConnectAbility.LIZIZ("恢复", "LifeObserver");
        this.c.LIZLLL(this.a);
    }

    @Override // X.InterfaceC415790GBy
    public final void onPause() {
        Lazy lazy = PreConnectServiceKt.LIZ;
        PreConnectAbility.LIZ.getClass();
        PreConnectAbility.LIZIZ("暂停", "LifeObserver");
        if (this.a.getOwner().getCurrentState() != Lifecycle.State.DESTROYED) {
            C415800GBz.LIZ(C415800GBz.b, null, new PreConnectHandler$LifeObserver$onPauseUrl$1(this.c, this, null), 3);
        }
    }

    public C415560GBb(PreConnectHandler preConnectHandler, InterfaceC415590GBe model, int i) {
        C415630GBi c415630GBi;
        InterfaceC415580GBd interfaceC415580GBd;
        Intrinsics.checkNotNullParameter(model, "model");
        this.c = preConnectHandler;
        this.a = model;
        this.b = i;
        if ((model instanceof C415630GBi) && (c415630GBi = (C415630GBi) model) != null && (interfaceC415580GBd = c415630GBi.LIZLLL) != null) {
            interfaceC415580GBd.LIZ(this);
        }
    }
}
