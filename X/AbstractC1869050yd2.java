package X;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yd2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public abstract class AbstractC1869050yd2 {
    public C1869060yd3 hostInfo;
    public final Map<String, InterfaceC1869070yd4> methodMap = new LinkedHashMap();

    public abstract void loadModule();

    public abstract String name();

    public final C1869060yd3 getHostInfo() {
        return this.hostInfo;
    }

    public final Map<String, InterfaceC1869070yd4> getMethods() {
        return this.methodMap;
    }

    public final void setHostInfo(C1869060yd3 c1869060yd3) {
        this.hostInfo = c1869060yd3;
    }

    public final void registerMethod(String methodName, InterfaceC1869070yd4 methodInvoke) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(methodInvoke, "methodInvoke");
        this.methodMap.put(methodName, methodInvoke);
    }
}
