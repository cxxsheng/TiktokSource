package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.depend.CommerceEggDependProviderImpl;
import com.ss.android.ugc.aweme.commercialize.egg.ICommerceEggDependProvider;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.199W, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C199W implements ReadWriteProperty<Object, InterfaceC215339199a> {
    public InterfaceC215339199a a;
    public volatile boolean b;

    @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final InterfaceC215339199a getValue(Object thisRef, KProperty<?> property) {
        ICommerceEggDependProvider commerceEggDependProviderImpl;
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        if (!this.b && this.a == null) {
            synchronized (this) {
                if (!this.b && this.a == null) {
                    Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICommerceEggDependProvider.class, false);
                    if (serviceFromMap != null) {
                        commerceEggDependProviderImpl = (ICommerceEggDependProvider) serviceFromMap;
                    } else {
                        commerceEggDependProviderImpl = new CommerceEggDependProviderImpl();
                    }
                    this.a = commerceEggDependProviderImpl.LIZ();
                    this.b = true;
                    InterfaceC215339199a interfaceC215339199a = this.a;
                    Intrinsics.checkNotNull(interfaceC215339199a);
                    return interfaceC215339199a;
                }
                InterfaceC215339199a interfaceC215339199a2 = this.a;
                Intrinsics.checkNotNull(interfaceC215339199a2);
                return interfaceC215339199a2;
            }
        }
        InterfaceC215339199a interfaceC215339199a3 = this.a;
        Intrinsics.checkNotNull(interfaceC215339199a3);
        return interfaceC215339199a3;
    }

    @Override // kotlin.properties.ReadWriteProperty
    public final void setValue(Object thisRef, KProperty property, InterfaceC215339199a interfaceC215339199a) {
        InterfaceC215339199a value = interfaceC215339199a;
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(value, "value");
        synchronized (this) {
            this.a = value;
            this.b = true;
        }
    }
}
