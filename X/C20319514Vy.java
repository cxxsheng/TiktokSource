package X;

import com.bytedance.news.common.service.manager.IService;
import com.bytedance.news.common.service.manager.ServiceManager;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.14Vy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20319514Vy<T extends IService> implements ReadOnlyProperty<Object, T> {
    public final Class<T> a;

    public C20319514Vy(Class<T> cls) {
        this.a = cls;
    }

    @Override // kotlin.properties.ReadOnlyProperty
    public final Object getValue(Object obj, KProperty kProperty) {
        return ServiceManager.getService(this.a);
    }
}
