package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Orw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public class C637010Orw implements InterfaceC701290RWa {
    public final Function1<Class<?>, Boolean> LIZ;
    public final Map<String, Class<?>> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C637010Orw(Function1<? super Class<?>, Boolean> isTypeSupported) {
        Intrinsics.checkNotNullParameter(isTypeSupported, "isTypeSupported");
        this.LIZ = isTypeSupported;
        this.LIZIZ = new LinkedHashMap();
    }

    @Override // X.InterfaceC701290RWa
    public final void LIZ(Class clazz, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (this.LIZ.invoke(clazz).booleanValue()) {
            this.LIZIZ.put(name, clazz);
        } else {
            "Check failed.".toString();
            throw new IllegalStateException("Check failed.");
        }
    }
}
