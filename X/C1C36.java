package X;

import android.content.Context;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1C36, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C36 {
    public Context LIZ;
    public final Map<Class<?>, InterfaceC1809550x54> LIZIZ = new LinkedHashMap();
    public final Map<Class<?>, C1C35> LIZJ = new LinkedHashMap();

    public final Context LIZ() {
        Context context = this.LIZ;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
        }
        return context;
    }

    public final <T extends InterfaceC1809550x54> T LIZIZ(Class<T> cls) {
        Object obj = ((LinkedHashMap) this.LIZIZ).get(cls);
        if (obj != null) {
            return (T) obj;
        }
        throw new TypeCastException("null cannot be cast to non-null type T");
    }

    public final <T extends InterfaceC1809550x54> void LIZJ(Class<T> cls, T t2) {
        this.LIZIZ.put(cls, t2);
    }
}
