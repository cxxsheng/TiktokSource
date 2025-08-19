package X;

import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0Qia, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C682170Qia implements ReadOnlyProperty<Object, C682260Qij> {
    public C682260Qij a;
    public final /* synthetic */ ObjectContainer b;

    public C682170Qia(ObjectContainer objectContainer) {
        this.b = objectContainer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.properties.ReadOnlyProperty
    public final C682260Qij getValue(Object thisRef, KProperty property) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        C682260Qij c682260Qij = this.a;
        if (c682260Qij == null) {
            Object objLJII = this.b.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            InterfaceC383470Ety interfaceC383470EtyB41 = ((InterfaceC419010GOi) objLJII).B41(C682260Qij.class);
            C682260Qij c682260Qij2 = interfaceC383470EtyB41;
            if (interfaceC383470EtyB41 == null) {
                InterfaceC383470Ety interfaceC383470Ety = (InterfaceC383470Ety) this.b.LJIILIIL(null, C682260Qij.class);
                c682260Qij2 = interfaceC383470Ety;
                if (interfaceC383470Ety == null) {
                    return null;
                }
            }
            this.a = c682260Qij2;
            return c682260Qij2;
        }
        return c682260Qij;
    }
}
