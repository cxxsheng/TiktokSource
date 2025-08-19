package X;

import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QR7, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QR7 extends LogicComponent<InterfaceC688340QsX> implements InterfaceC688340QsX, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final C694510R5y<C01XG> b;
    public final C694510R5y<Boolean> c;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC688340QsX
    public final void hideLoading() {
    }

    @Override // X.InterfaceC688340QsX
    public final C694510R5y TC0() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC688340QsX
    public final void l90(boolean z) {
        this.c.LJI(Boolean.valueOf(z));
    }

    public C0QR7(AbstractC2274651Dts parent, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = new C694510R5y<>();
        new C694510R5y();
        new C694510R5y();
        this.c = new C694510R5y<>();
        diContainer.LJII(null, ShortVideoContext.class);
        new C692300Qyv(Boolean.FALSE);
        new C694510R5y();
    }
}
