package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ad.download.api.IAdDownloadDependProvider;
import com.ss.android.ugc.aweme.ad.download.depend.AdDownloadDependProviderImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.11iK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19617311iK implements ReadWriteProperty<Object, InterfaceC19568211aP> {
    public InterfaceC19568211aP a;
    public volatile boolean b;

    @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final InterfaceC19568211aP getValue(Object thisRef, KProperty<?> property) {
        IAdDownloadDependProvider adDownloadDependProviderImpl;
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        if (!this.b && this.a == null) {
            synchronized (this) {
                if (!this.b && this.a == null) {
                    Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdDownloadDependProvider.class, false);
                    if (serviceFromMap != null) {
                        adDownloadDependProviderImpl = (IAdDownloadDependProvider) serviceFromMap;
                    } else {
                        adDownloadDependProviderImpl = new AdDownloadDependProviderImpl();
                    }
                    this.a = adDownloadDependProviderImpl.LIZ();
                    this.b = true;
                    return this.a;
                }
                return this.a;
            }
        }
        return this.a;
    }

    @Override // kotlin.properties.ReadWriteProperty
    public final void setValue(Object thisRef, KProperty property, InterfaceC19568211aP interfaceC19568211aP) {
        InterfaceC19568211aP interfaceC19568211aP2 = interfaceC19568211aP;
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        synchronized (this) {
            this.a = interfaceC19568211aP2;
            this.b = true;
        }
    }
}
