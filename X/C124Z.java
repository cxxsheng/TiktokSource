package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.124Z, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C124Z<T> {
    public volatile T LIZ;
    public final Object LIZIZ = new Object();

    public final void LIZ(C129V thisRef, KProperty<?> property, T t2) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        if (this.LIZ == null) {
            synchronized (this.LIZIZ) {
                if (this.LIZ == null) {
                    this.LIZ = t2;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setValue() property=");
            sb.append(property.getName());
            sb.append(" value = ");
            sb.append(this.LIZ);
            C197347123a.LIZLLL("CloudGameCommonParams", StringBuilderCache.release(sb));
        }
    }
}
