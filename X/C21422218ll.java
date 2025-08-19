package X;

import android.util.SparseArray;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.commercialize.depend.CommercializeAdServiceDependsProviderImpl;
import com.ss.android.ugc.aweme.commercialize_ad_api.service.ICommercializeAdServiceDependsProvider;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.18ll, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21422218ll implements ReadWriteProperty<Object, SparseArray<InterfaceC879140YUb>> {
    public SparseArray<InterfaceC879140YUb> a;
    public volatile boolean b;

    @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final SparseArray<InterfaceC879140YUb> getValue(Object thisRef, KProperty<?> property) {
        ICommercializeAdServiceDependsProvider commercializeAdServiceDependsProviderImpl;
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        if (!this.b && this.a == null) {
            synchronized (this) {
                if (!this.b && this.a == null) {
                    Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ICommercializeAdServiceDependsProvider.class, false);
                    if (serviceFromMap != null) {
                        commercializeAdServiceDependsProviderImpl = (ICommercializeAdServiceDependsProvider) serviceFromMap;
                    } else {
                        commercializeAdServiceDependsProviderImpl = new CommercializeAdServiceDependsProviderImpl();
                    }
                    this.a = commercializeAdServiceDependsProviderImpl.LIZ();
                    this.b = true;
                    return this.a;
                }
                return this.a;
            }
        }
        return this.a;
    }

    @Override // kotlin.properties.ReadWriteProperty
    public final void setValue(Object thisRef, KProperty property, SparseArray<InterfaceC879140YUb> sparseArray) {
        SparseArray<InterfaceC879140YUb> sparseArray2 = sparseArray;
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        synchronized (this) {
            this.a = sparseArray2;
            this.b = true;
        }
    }
}
