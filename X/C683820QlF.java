package X;

import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0QlF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C683820QlF implements ReadOnlyProperty<Object, InterfaceC685810QoS> {
    public InterfaceC685810QoS a;
    public final /* synthetic */ ObjectContainer b;

    public C683820QlF(ObjectContainer objectContainer) {
        this.b = objectContainer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0QoS] */
    @Override // kotlin.properties.ReadOnlyProperty
    public final InterfaceC685810QoS getValue(Object thisRef, KProperty property) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        InterfaceC685810QoS interfaceC685810QoS = this.a;
        if (interfaceC685810QoS == null) {
            Object objLJII = this.b.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            InterfaceC383470Ety interfaceC383470EtyB41 = ((InterfaceC419010GOi) objLJII).B41(InterfaceC685810QoS.class);
            ?? r0 = interfaceC383470EtyB41;
            if (interfaceC383470EtyB41 == null) {
                InterfaceC383470Ety interfaceC383470Ety = (InterfaceC383470Ety) this.b.LJIILIIL(null, InterfaceC685810QoS.class);
                r0 = interfaceC383470Ety;
                if (interfaceC383470Ety == null) {
                    return null;
                }
            }
            this.a = r0;
            return r0;
        }
        return interfaceC685810QoS;
    }
}
