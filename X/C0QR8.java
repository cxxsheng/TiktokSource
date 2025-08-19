package X;

import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QR8, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QR8 extends LogicComponent<InterfaceC688650Qt2> implements InterfaceC688650Qt2, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final C694510R5y<Pair<Effect, Integer>> b;

    @Override // X.InterfaceC688650Qt2
    public final void B50() {
    }

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC688650Qt2
    public final C694510R5y eg0() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() {
        super.onCreate();
    }

    public C0QR8(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = new C694510R5y<>();
        new C692300Qyv(Boolean.FALSE);
    }

    @Override // X.InterfaceC688650Qt2
    public final void Xc0(int i, Effect effect) {
        this.b.LJI(new Pair<>(effect, Integer.valueOf(i)));
    }
}
