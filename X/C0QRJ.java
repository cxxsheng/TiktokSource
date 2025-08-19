package X;

import android.content.res.Resources;
import com.bytedance.als.LogicComponent;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.teen.creation.edit.EditRootScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QRJ, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QRJ extends LogicComponent<C0QRH> implements C0QRH, InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final AbstractC2274651Dts b;
    public final int c;
    public final C0QRJ d;
    public final Lazy e;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this.d;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.C0QRH
    /* renamed from: s0, reason: merged with bridge method [inline-methods] */
    public final C692300Qyv<Boolean> Ig() {
        return (C692300Qyv) this.e.getValue();
    }

    @Override // com.bytedance.als.LogicComponent
    public final void onCreate() throws Resources.NotFoundException {
        super.onCreate();
        this.b.add(this.c, new C0QRG(this.a), "MaskScene");
    }

    @Override // X.C0QRH
    public final void l5(boolean z) {
        Ig().LJ(Boolean.valueOf(z));
    }

    public C0QRJ(ObjectContainer diContainer, EditRootScene parent) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.a = diContainer;
        this.b = parent;
        this.c = R.id.hhs;
        this.d = this;
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(741));
    }
}
