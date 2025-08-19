package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ad.feed.IDependProvider;
import com.ss.android.ugc.aweme.commercialize.depend.AdInteractiveMaskDependProviderImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.18iA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21399918iA implements ReadWriteProperty<Object, C03OK> {
    public C03OK a;
    public volatile boolean b;

    @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final C03OK getValue(Object thisRef, KProperty<?> property) {
        IDependProvider adInteractiveMaskDependProviderImpl;
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        if (!this.b && this.a == null) {
            synchronized (this) {
                if (!this.b && this.a == null) {
                    Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IDependProvider.class, false);
                    if (serviceFromMap != null) {
                        adInteractiveMaskDependProviderImpl = (IDependProvider) serviceFromMap;
                    } else {
                        adInteractiveMaskDependProviderImpl = new AdInteractiveMaskDependProviderImpl();
                    }
                    this.a = adInteractiveMaskDependProviderImpl.LIZ();
                    this.b = true;
                    return this.a;
                }
                return this.a;
            }
        }
        return this.a;
    }

    @Override // kotlin.properties.ReadWriteProperty
    public final void setValue(Object thisRef, KProperty property, C03OK c03ok) {
        C03OK c03ok2 = c03ok;
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        synchronized (this) {
            this.a = c03ok2;
            this.b = true;
        }
    }
}
