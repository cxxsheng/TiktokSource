package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ad.bridge.api.IAdBridgeDependProvider;
import com.ss.android.ugc.aweme.commercialize.depend.dependprovider.AdBridgeDependProviderImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0qPx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1553420qPx implements ReadWriteProperty<Object, InterfaceC1553390qPu> {
    public InterfaceC1553390qPu a;
    public volatile boolean b;

    @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final InterfaceC1553390qPu getValue(Object thisRef, KProperty<?> property) {
        IAdBridgeDependProvider iAdBridgeDependProviderLIZIZ;
        C1566670qlK c1566670qlKLIZ;
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        if (!this.b && this.a == null) {
            synchronized (this) {
                if (!this.b && this.a == null) {
                    Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdBridgeDependProvider.class, false);
                    if (serviceFromMap != null) {
                        iAdBridgeDependProviderLIZIZ = (IAdBridgeDependProvider) serviceFromMap;
                    } else {
                        iAdBridgeDependProviderLIZIZ = AdBridgeDependProviderImpl.LIZIZ();
                    }
                    if (iAdBridgeDependProviderLIZIZ == null) {
                        c1566670qlKLIZ = null;
                    } else {
                        c1566670qlKLIZ = iAdBridgeDependProviderLIZIZ.LIZ();
                    }
                    this.a = c1566670qlKLIZ;
                    this.b = true;
                    return this.a;
                }
                return this.a;
            }
        }
        return this.a;
    }

    @Override // kotlin.properties.ReadWriteProperty
    public final void setValue(Object thisRef, KProperty property, InterfaceC1553390qPu interfaceC1553390qPu) {
        InterfaceC1553390qPu interfaceC1553390qPu2 = interfaceC1553390qPu;
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        synchronized (this) {
            this.a = interfaceC1553390qPu2;
            this.b = true;
        }
    }
}
