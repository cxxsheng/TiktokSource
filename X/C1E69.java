package X;

import android.view.View;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.1E69, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1E69<T extends View> {
    public final int LIZ;
    public T LIZIZ;

    public C1E69(int i) {
        this.LIZ = i;
    }

    public final T LIZ(C0D2H thisRef, KProperty<?> property) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        if (this.LIZIZ == null) {
            View contentView = thisRef.getContentView();
            Intrinsics.checkNotNull(contentView);
            T t2 = (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(contentView, this.LIZ);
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
