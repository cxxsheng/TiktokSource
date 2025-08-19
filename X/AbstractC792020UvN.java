package X;

import com.ss.android.ugc.aweme.flux.component.lifecycle.FluxComponentLifecycleRegistry;
import com.ss.android.ugc.aweme.kiwi.flux.FluxComponentLifecycle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UvN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public abstract class AbstractC792020UvN implements InterfaceC792070UvS {
    public InterfaceC818090VwK a;
    public final FluxComponentLifecycleRegistry b;

    @Override // X.InterfaceC792060UvR
    public void A() {
    }

    @Override // X.InterfaceC792060UvR
    public final void LJLLLL() {
    }

    @Override // X.InterfaceC792060UvR
    public void LLILZIL() {
    }

    @Override // X.InterfaceC792060UvR
    public void LLLILZ() {
    }

    @Override // X.InterfaceC792060UvR
    public void LLLILZLLLI() {
    }

    public AbstractC792020UvN() {
        FluxComponentLifecycleRegistry fluxComponentLifecycleRegistry = new FluxComponentLifecycleRegistry();
        this.b = fluxComponentLifecycleRegistry;
        fluxComponentLifecycleRegistry.LIZ(this);
    }

    @Override // X.InterfaceC792060UvR
    public final void LLZZJLIL() {
        FluxComponentLifecycleRegistry fluxComponentLifecycleRegistry = this.b;
        fluxComponentLifecycleRegistry.getClass();
        if (fluxComponentLifecycleRegistry.a) {
            C792010UvM c792010UvM = fluxComponentLifecycleRegistry.c;
            c792010UvM.getClass();
            c792010UvM.e.remove(Integer.valueOf(hashCode()));
            return;
        }
        fluxComponentLifecycleRegistry.f.remove(this);
    }

    @Override // X.InterfaceC792070UvS, X.InterfaceC792060UvR, X.InterfaceC791880Uv9
    public void onLifecycleEvent(FluxComponentLifecycle.Event event) {
        C792040UvP.onLifecycleEvent(this, event);
    }

    @Override // X.InterfaceC791860Uv7
    public final void initializeContext(InterfaceC818090VwK context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
    }
}
