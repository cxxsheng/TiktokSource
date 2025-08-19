package X;

import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0QkL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C683260QkL implements ReadOnlyProperty<Object, RecordRatioApiComponent> {
    public RecordRatioApiComponent a;
    public final /* synthetic */ ObjectContainer b;

    public C683260QkL(ObjectContainer objectContainer) {
        this.b = objectContainer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.ss.android.ugc.aweme.shortvideo.record.RecordRatioApiComponent] */
    @Override // kotlin.properties.ReadOnlyProperty
    public final RecordRatioApiComponent getValue(Object thisRef, KProperty property) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        RecordRatioApiComponent recordRatioApiComponent = this.a;
        if (recordRatioApiComponent == null) {
            Object objLJII = this.b.LJII(null, InterfaceC419010GOi.class);
            Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
            InterfaceC383470Ety interfaceC383470EtyB41 = ((InterfaceC419010GOi) objLJII).B41(RecordRatioApiComponent.class);
            ?? r0 = interfaceC383470EtyB41;
            if (interfaceC383470EtyB41 == null) {
                InterfaceC383470Ety interfaceC383470Ety = (InterfaceC383470Ety) this.b.LJIILIIL(null, RecordRatioApiComponent.class);
                r0 = interfaceC383470Ety;
                if (interfaceC383470Ety == null) {
                    return null;
                }
            }
            this.a = r0;
            return r0;
        }
        return recordRatioApiComponent;
    }
}
