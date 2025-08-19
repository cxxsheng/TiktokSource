package X;

import com.bytedance.ies.web.jsbridge.IJavaMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mvk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1419370mvk {
    public Map<String, IJavaMethod> LIZ() {
        return MapsKt__MapsKt.emptyMap();
    }

    public Map<String, BaseStatefulMethod.Provider> LIZLLL() {
        return MapsKt__MapsKt.emptyMap();
    }

    public Map<String, BaseStatelessMethod<?, ?>> LJI() {
        return MapsKt__MapsKt.emptyMap();
    }

    public Map<String, IJavaMethod> LIZJ(InterfaceC945780abt manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        return MapsKt__MapsKt.emptyMap();
    }

    public Map<String, BaseStatefulMethod.Provider> LJFF(InterfaceC945780abt manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        return MapsKt__MapsKt.emptyMap();
    }

    public Map<String, BaseStatelessMethod<?, ?>> LJIIIIZZ(InterfaceC945780abt manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        return MapsKt__MapsKt.emptyMap();
    }

    public Map<String, IJavaMethod> LIZIZ(InterfaceC945780abt manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        return MapsKt__MapsKt.plus(LIZ(), LIZJ(manager));
    }

    public Map<String, BaseStatefulMethod.Provider> LJ(InterfaceC945780abt manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        return MapsKt__MapsKt.plus(LIZLLL(), LJFF(manager));
    }

    public Map<String, BaseStatelessMethod<?, ?>> LJII(InterfaceC945780abt manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        return MapsKt__MapsKt.plus(LJI(), LJIIIIZZ(manager));
    }
}
