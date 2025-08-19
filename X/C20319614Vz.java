package X;

import com.bytedance.news.common.service.manager.IService;
import com.bytedance.news.common.service.manager.ServiceManager;
import com.bytedance.sdk.account.service.manager.ServiceNotFoundException;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.14Vz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20319614Vz<T extends IService> implements ReadOnlyProperty<Object, T> {
    public final Class<T> a;

    public C20319614Vz(Class<T> cls) {
        this.a = cls;
    }

    @Override // kotlin.properties.ReadOnlyProperty
    public final Object getValue(Object obj, KProperty kProperty) {
        Class<T> cls = this.a;
        Object service = ServiceManager.getService(cls);
        if (service != null) {
            return service;
        }
        throw new ServiceNotFoundException(cls);
    }
}
