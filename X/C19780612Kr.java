package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.12Kr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19780612Kr<T> implements ReadWriteProperty<Object, T> {
    public final String a;
    public final T b;
    public final C362640E3n<T> c;

    @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
    public final T getValue(Object thisRef, KProperty<?> property) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        try {
            return this.c.LIZ.invoke(this.a, this.b);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.rev1.com.HybridPropertyDelegate", "gva", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("HybridProperties", "error reading value of " + this.a + ": " + e);
            return this.b;
        }
    }

    public C19780612Kr(String key, T t2, C362640E3n<T> adapter) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        this.a = key;
        this.b = t2;
        this.c = adapter;
    }

    @Override // kotlin.properties.ReadWriteProperty
    public final void setValue(Object thisRef, KProperty<?> property, T t2) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        try {
            this.c.LIZIZ.invoke(this.a, t2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.rev1.com.HybridPropertyDelegate", "seva", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("HybridProperties", "error writing value of " + this.a + ": " + e);
        }
    }
}
