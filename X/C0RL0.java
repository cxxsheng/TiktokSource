package X;

import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.shortvideo.ui.RecordPageUIComponent;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0RL0, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RL0 implements ReadOnlyProperty<Object, InterfaceC681950QiE> {
    public final RecordPageUIComponent a;
    public InterfaceC681950QiE b;

    public C0RL0(RecordPageUIComponent recordPageUIComponent) {
        this.a = recordPageUIComponent;
    }

    @Override // kotlin.properties.ReadOnlyProperty
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final InterfaceC681950QiE getValue(Object thisRef, KProperty<?> property) {
        ObjectContainer objectContainer;
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        InterfaceC681950QiE interfaceC681950QiE = this.b;
        if (interfaceC681950QiE == null) {
            RecordPageUIComponent recordPageUIComponent = this.a;
            if (recordPageUIComponent == null || recordPageUIComponent.getObjectContainer() == null || (objectContainer = this.a.getObjectContainer()) == null || (interfaceC681950QiE = (InterfaceC681950QiE) objectContainer.LJIILIIL(null, InterfaceC681950QiE.class)) == null) {
                return null;
            }
            this.b = interfaceC681950QiE;
        }
        return interfaceC681950QiE;
    }
}
