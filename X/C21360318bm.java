package X;

import com.bytedance.android.ad.sdk.api.IAppContextDepend;
import com.bytedance.android.ad.sdk.spi.BaseSdkServiceManager;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.18bm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21360318bm implements ReadOnlyProperty<Object, Boolean> {
    public volatile boolean a;
    public volatile boolean b;

    public final Boolean LIZ(KProperty property) {
        IAppContextDepend iAppContextDepend;
        Intrinsics.checkNotNullParameter(property, "property");
        if (this.a) {
            return Boolean.valueOf(this.b);
        }
        synchronized (this) {
            if (!this.a && (iAppContextDepend = (IAppContextDepend) BaseSdkServiceManager.getService$default(C1571770qtY.a, IAppContextDepend.class, null, 2, null)) != null) {
                this.a = true;
                this.b = iAppContextDepend.isDebug();
            }
        }
        return Boolean.valueOf(this.b);
    }

    @Override // kotlin.properties.ReadOnlyProperty
    public final /* bridge */ /* synthetic */ Boolean getValue(Object obj, KProperty kProperty) {
        return LIZ(kProperty);
    }
}
