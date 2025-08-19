package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17km, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21161317km implements InterfaceC21161617kp {
    public static final C21161317km a = new C21161317km();
    public static InterfaceC21161617kp b;

    @Override // X.InterfaceC21161617kp
    public final <T extends InterfaceC921800ZzD> T getService(Class<T> serviceCls) {
        Intrinsics.checkNotNullParameter(serviceCls, "serviceCls");
        InterfaceC21161617kp interfaceC21161617kp = b;
        if (interfaceC21161617kp == null) {
            Intrinsics.throwUninitializedPropertyAccessException("impl");
            interfaceC21161617kp = null;
        }
        return (T) interfaceC21161617kp.getService(serviceCls);
    }
}
