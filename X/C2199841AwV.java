package X;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AwV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2199841AwV {
    public final ConcurrentHashMap<String, InterfaceC2199861AwX> LIZ;
    public final String LIZIZ;

    public C2199841AwV() {
        this.LIZ = new ConcurrentHashMap<>();
    }

    public C2199841AwV(C2199851AwW c2199851AwW) {
        this();
        this.LIZIZ = c2199851AwW.LIZIZ;
        this.LIZ.putAll(c2199851AwW.LIZ);
    }

    public final void LIZ(InterfaceC2199861AwX serviceInst, String clazzName) {
        Intrinsics.checkNotNullParameter(clazzName, "clazzName");
        Intrinsics.checkNotNullParameter(serviceInst, "serviceInst");
        InterfaceC2199861AwX interfaceC2199861AwX = this.LIZ.get(clazzName);
        if (interfaceC2199861AwX != null) {
            interfaceC2199861AwX.onUnRegister();
        }
        String str = this.LIZIZ;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("namespace");
            str = null;
        }
        serviceInst.onRegister(str);
        this.LIZ.put(clazzName, serviceInst);
    }
}
