package X;

import com.bytedance.android.scope.ScopeManager;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0npc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1454010npc implements InterfaceC1453890npQ {
    public final Map<Class<?>, InterfaceC1530005s7> a = new HashMap();

    @Override // X.InterfaceC1453890npQ
    public final <T extends InterfaceC638270Oty> T getService(Class<T> serviceCls) {
        Intrinsics.checkNotNullParameter(serviceCls, "serviceCls");
        InterfaceC1530005s7 interfaceC1530005s7 = (InterfaceC1530005s7) ((HashMap) this.a).get(serviceCls);
        if (interfaceC1530005s7 != null) {
            ScopeManager.LIZ.getClass();
            return (T) ScopeManager.LJFF(interfaceC1530005s7, serviceCls);
        }
        return null;
    }
}
