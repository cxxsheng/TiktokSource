package X;

import com.bytedance.contactsKit.IContactsConfigProvider;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.contact.ContactsConfigProviderImpl;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.115k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public abstract class AbstractC194861115k<T> implements ReadWriteProperty<Object, T> {
    public T a;
    public volatile boolean b;

    @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
    public final T getValue(Object obj, KProperty<?> kProperty) {
        IContactsConfigProvider iContactsConfigProviderLIZIZ;
        T t2;
        if (!this.b && this.a == null) {
            synchronized (this) {
                if (!this.b && this.a == null) {
                    Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IContactsConfigProvider.class, false);
                    if (serviceFromMap != null) {
                        iContactsConfigProviderLIZIZ = (IContactsConfigProvider) serviceFromMap;
                    } else {
                        iContactsConfigProviderLIZIZ = ContactsConfigProviderImpl.LIZIZ();
                    }
                    if (iContactsConfigProviderLIZIZ == null) {
                        t2 = null;
                    } else {
                        t2 = (T) iContactsConfigProviderLIZIZ.LIZ();
                    }
                    this.a = t2;
                    this.b = true;
                    return this.a;
                }
                return this.a;
            }
        }
        return this.a;
    }

    @Override // kotlin.properties.ReadWriteProperty
    public final void setValue(Object obj, KProperty<?> kProperty, T t2) {
        synchronized (this) {
            this.a = t2;
            this.b = true;
        }
    }
}
