package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commerce_challenge_api.depend.ICommerceChallengeDependProvider;
import com.ss.android.ugc.aweme.launcher.config.impl.CommerceChallengeDependProviderImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0ijB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1257820ijB implements ReadWriteProperty<Object, InterfaceC1323240kQh> {
    public InterfaceC1323240kQh a;
    public volatile boolean b;

    @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final InterfaceC1323240kQh getValue(Object thisRef, KProperty<?> property) {
        ICommerceChallengeDependProvider commerceChallengeDependProviderImpl;
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        if (!this.b && this.a == null) {
            synchronized (this) {
                if (!this.b && this.a == null) {
                    Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICommerceChallengeDependProvider.class, false);
                    if (serviceFromMap != null) {
                        commerceChallengeDependProviderImpl = (ICommerceChallengeDependProvider) serviceFromMap;
                    } else {
                        commerceChallengeDependProviderImpl = new CommerceChallengeDependProviderImpl();
                    }
                    this.a = commerceChallengeDependProviderImpl.LIZJ();
                    this.b = true;
                    InterfaceC1323240kQh interfaceC1323240kQh = this.a;
                    Intrinsics.checkNotNull(interfaceC1323240kQh);
                    return interfaceC1323240kQh;
                }
                InterfaceC1323240kQh interfaceC1323240kQh2 = this.a;
                Intrinsics.checkNotNull(interfaceC1323240kQh2);
                return interfaceC1323240kQh2;
            }
        }
        InterfaceC1323240kQh interfaceC1323240kQh3 = this.a;
        Intrinsics.checkNotNull(interfaceC1323240kQh3);
        return interfaceC1323240kQh3;
    }

    @Override // kotlin.properties.ReadWriteProperty
    public final void setValue(Object thisRef, KProperty property, InterfaceC1323240kQh interfaceC1323240kQh) {
        InterfaceC1323240kQh value = interfaceC1323240kQh;
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(value, "value");
        synchronized (this) {
            this.a = value;
            this.b = true;
        }
    }
}
