package X;

import androidx.lifecycle.LiveData;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TrR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C764100TrR {
    public final Map<Class<?>, C764110TrS<?>> LIZ = new HashMap();

    public final <T extends InterfaceC760420TlV> void LIZ(Class<T> clazz, LiveData<T> liveData, Function0<? extends T> getter, Function1<? super T, Unit> setter) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(liveData, "liveData");
        Intrinsics.checkNotNullParameter(getter, "getter");
        Intrinsics.checkNotNullParameter(setter, "setter");
        ((HashMap) this.LIZ).put(clazz, new C764110TrS(liveData, getter, setter));
    }
}
