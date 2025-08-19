package X;

import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0QkQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C683310QkQ implements ReadOnlyProperty<Object, C683380QkX> {
    public C683380QkX a;
    public final /* synthetic */ ObjectContainer b;

    public C683310QkQ(ObjectContainer objectContainer) {
        this.b = objectContainer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.properties.ReadOnlyProperty
    public final C683380QkX getValue(Object thisRef, KProperty property) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        C683380QkX c683380QkX = this.a;
        if (c683380QkX == null) {
            Object objLJII = this.b.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            InterfaceC383470Ety interfaceC383470EtyB41 = ((InterfaceC419010GOi) objLJII).B41(C683380QkX.class);
            C683380QkX c683380QkX2 = interfaceC383470EtyB41;
            if (interfaceC383470EtyB41 == null) {
                InterfaceC383470Ety interfaceC383470Ety = (InterfaceC383470Ety) this.b.LJIILIIL(null, C683380QkX.class);
                c683380QkX2 = interfaceC383470Ety;
                if (interfaceC383470Ety == null) {
                    return null;
                }
            }
            this.a = c683380QkX2;
            return c683380QkX2;
        }
        return c683380QkX;
    }
}
