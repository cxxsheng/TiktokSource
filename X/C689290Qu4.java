package X;

import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0Qu4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C689290Qu4 implements ReadOnlyProperty<Object, C0R23> {
    public C0R23 a;
    public final /* synthetic */ ObjectContainer b;

    public C689290Qu4(ObjectContainer objectContainer) {
        this.b = objectContainer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0R23] */
    @Override // kotlin.properties.ReadOnlyProperty
    public final C0R23 getValue(Object thisRef, KProperty property) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        C0R23 c0r23 = this.a;
        if (c0r23 == null) {
            Object objLJII = this.b.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            InterfaceC383470Ety interfaceC383470EtyB41 = ((InterfaceC419010GOi) objLJII).B41(C0R23.class);
            ?? r0 = interfaceC383470EtyB41;
            if (interfaceC383470EtyB41 == null) {
                InterfaceC383470Ety interfaceC383470Ety = (InterfaceC383470Ety) this.b.LJIILIIL(null, C0R23.class);
                r0 = interfaceC383470Ety;
                if (interfaceC383470Ety == null) {
                    return null;
                }
            }
            this.a = r0;
            return r0;
        }
        return c0r23;
    }
}
