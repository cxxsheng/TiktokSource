package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ad.container.api.IAdContainerDependProvider;
import com.ss.android.ugc.aweme.commercialize.depend.AdContainerDependProviderImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0qRF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1554220qRF<T> implements ReadWriteProperty<Object, T> {
    public T a;
    public volatile boolean b;

    @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
    public final T getValue(Object thisRef, KProperty<?> property) {
        IAdContainerDependProvider adContainerDependProviderImpl;
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        if (!this.b && this.a == null) {
            synchronized (this) {
                if (!this.b && this.a == null) {
                    Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdContainerDependProvider.class, false);
                    if (serviceFromMap != null) {
                        adContainerDependProviderImpl = (IAdContainerDependProvider) serviceFromMap;
                    } else {
                        adContainerDependProviderImpl = new AdContainerDependProviderImpl();
                    }
                    this.a = (T) adContainerDependProviderImpl.LIZ();
                    this.b = true;
                    return this.a;
                }
                return this.a;
            }
        }
        return this.a;
    }

    @Override // kotlin.properties.ReadWriteProperty
    public final void setValue(Object thisRef, KProperty<?> property, T t2) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        synchronized (this) {
            this.a = t2;
            this.b = true;
        }
    }
}
