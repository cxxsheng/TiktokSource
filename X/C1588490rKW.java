package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.android.livesdk.interactivity.api.PublicScreenContext;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.PublicScreenConfig$InterceptorType;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.PublicScreenConfig$ViewBinderType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rKW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1588490rKW extends ViewModel implements InterfaceC1588250rK8 {
    public final PublicScreenContext a;
    public final Map<Object, AbstractC1588240rK7> b;
    public boolean c;

    @Override // X.InterfaceC1588250rK8
    public final InterfaceC1585630rFu Qf() {
        return this.a;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        this.c = true;
        for (AbstractC1588240rK7 abstractC1588240rK7 : ((LinkedHashMap) this.b).values()) {
            abstractC1588240rK7.LJIILLIIL();
            abstractC1588240rK7.a = null;
        }
        ((LinkedHashMap) this.b).clear();
    }

    public C1588490rKW(PublicScreenContext publicScreenContext) {
        Intrinsics.checkNotNullParameter(publicScreenContext, "publicScreenContext");
        this.a = publicScreenContext;
        this.b = new LinkedHashMap();
    }

    @Override // X.InterfaceC1588250rK8
    public final void tb0(InterfaceC1588520rKZ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.al1().getValue().remove(listener);
    }

    @Override // X.InterfaceC1588250rK8
    public final void zh0(InterfaceC1588520rKZ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.al1().getValue().add(listener);
    }

    @Override // X.InterfaceC1588250rK8
    public final void Sa1(C1588410rKO factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        PublicScreenContext publicScreenContext = this.a;
        ((C1588710rKs) ((InterfaceC1702506eq) publicScreenContext.i.LIZ(publicScreenContext, PublicScreenContext.x[7])).getValue()).Yk1("WebcastPublicAreaHoverMessage", factory);
        this.a.cl1().getValue().Xd0();
    }

    @Override // X.InterfaceC1588250rK8
    public final void Xn0(PublicScreenConfig$InterceptorType type, C1588350rKI interceptor) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        PublicScreenContext publicScreenContext = this.a;
        ((C1588710rKs) ((InterfaceC1702506eq) publicScreenContext.f6571m.LIZ(publicScreenContext, PublicScreenContext.x[11])).getValue()).Yk1(type, interceptor);
    }

    @Override // X.InterfaceC1588250rK8
    public final void ob1(PublicScreenConfig$ViewBinderType type, InterfaceC1588820rL3<? extends AbstractC1588420rKP, ? extends AbstractC1589150rLa> viewBinder) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(viewBinder, "viewBinder");
        PublicScreenContext publicScreenContext = this.a;
        ((C1588710rKs) ((InterfaceC1702506eq) publicScreenContext.k.LIZ(publicScreenContext, PublicScreenContext.x[9])).getValue()).Yk1(type, viewBinder);
    }
}
