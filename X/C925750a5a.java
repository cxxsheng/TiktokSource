package X;

import androidx.fragment.app.Fragment;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a5a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C925750a5a implements InterfaceC924720a3v {
    public final Fragment LIZ;
    public final Map<Class<?>, C1627510sLS> LIZIZ;

    @Override // X.InterfaceC924720a3v
    public final Fragment getLifecycleOwner() {
        return this.LIZ;
    }

    public C925750a5a(Fragment lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.LIZ = lifecycleOwner;
        this.LIZIZ = new LinkedHashMap();
    }

    @Override // X.InterfaceC924720a3v
    public final <T extends C1627510sLS> T LIZ(Class<T> modelContext) {
        Intrinsics.checkNotNullParameter(modelContext, "modelContext");
        Object obj = ((LinkedHashMap) this.LIZIZ).get(modelContext);
        if (obj instanceof C1627510sLS) {
            return (T) obj;
        }
        return null;
    }

    public final <T extends C1627510sLS> T LIZIZ(Class<T> modelContext, Function1<? super Class<?>, ? extends Object> function1) {
        Intrinsics.checkNotNullParameter(modelContext, "modelContext");
        T t2 = (T) C183P.LIZIZ(this.LIZ, function1).LIZ(modelContext);
        this.LIZIZ.put(modelContext, t2);
        return t2;
    }
}
