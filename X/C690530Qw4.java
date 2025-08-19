package X;

import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0Qw4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C690530Qw4 implements ReadOnlyProperty<Object, InterfaceC692550QzK> {
    public InterfaceC692550QzK a;
    public final /* synthetic */ ObjectContainer b;

    public C690530Qw4(ObjectContainer objectContainer) {
        this.b = objectContainer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.properties.ReadOnlyProperty
    public final InterfaceC692550QzK getValue(Object thisRef, KProperty property) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        InterfaceC692550QzK interfaceC692550QzK = this.a;
        if (interfaceC692550QzK == null) {
            Object objLJII = this.b.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            InterfaceC383470Ety interfaceC383470EtyB41 = ((InterfaceC419010GOi) objLJII).B41(InterfaceC692550QzK.class);
            InterfaceC692550QzK interfaceC692550QzK2 = interfaceC383470EtyB41;
            if (interfaceC383470EtyB41 == null) {
                InterfaceC383470Ety interfaceC383470Ety = (InterfaceC383470Ety) this.b.LJIILIIL(null, InterfaceC692550QzK.class);
                interfaceC692550QzK2 = interfaceC383470Ety;
                if (interfaceC383470Ety == null) {
                    return null;
                }
            }
            this.a = interfaceC692550QzK2;
            return interfaceC692550QzK2;
        }
        return interfaceC692550QzK;
    }
}
