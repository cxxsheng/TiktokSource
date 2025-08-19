package X;

import com.bytedance.android.atm.impl.datastore.BusinessDataStore;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;

/* renamed from: X.0MI2, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MI2 implements ReadOnlyProperty<Object, InterfaceC21427518mc> {
    public BusinessDataStore a;
    public final String b;
    public final CoroutineScope c;

    public C0MI2(String eventName, CoroutineScope scope) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.b = eventName;
        this.c = scope;
    }

    @Override // kotlin.properties.ReadOnlyProperty
    public final InterfaceC21427518mc getValue(Object obj, KProperty property) {
        Intrinsics.checkNotNullParameter(property, "property");
        BusinessDataStore businessDataStore = this.a;
        if (businessDataStore == null) {
            BusinessDataStore businessDataStore2 = new BusinessDataStore(this.b, this.c);
            this.a = businessDataStore2;
            Intrinsics.checkNotNull(businessDataStore2);
            return businessDataStore2;
        }
        return businessDataStore;
    }
}
