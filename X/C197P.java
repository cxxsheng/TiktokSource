package X;

import android.view.View;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.197P, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C197P<T extends View> {
    public final int LIZ;
    public T LIZIZ;

    public C197P(int i) {
        this.LIZ = i;
    }

    public final T LIZ(C197N thisRef, KProperty<?> property) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        if (this.LIZIZ == null) {
            T t2 = (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(thisRef.c, this.LIZ);
            Intrinsics.checkNotNull(t2);
            this.LIZIZ = t2;
        }
        T t3 = this.LIZIZ;
        if (t3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_value");
            return null;
        }
        return t3;
    }
}
