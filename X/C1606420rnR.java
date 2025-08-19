package X;

import com.bytedance.live.datacontext.MutableMemberConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rnR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1606420rnR {
    public static final <T> C951570alE<InterfaceC1162704Zy<T>> LIZIZ(C1627510sLS c1627510sLS, Function1<? super MutableMemberConfig<T>, Unit> config) {
        Intrinsics.checkNotNullParameter(c1627510sLS, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        MutableMemberConfig mutableMemberConfig = new MutableMemberConfig(c1627510sLS.Yk1(), null);
        config.invoke(mutableMemberConfig);
        return new C951570alE<>(new C1606430rnS(mutableMemberConfig));
    }

    public static final <T> C951570alE<InterfaceC1162204Zt<T>> LIZ(C1627510sLS c1627510sLS, T initialValue, Function1<? super MutableMemberConfig<T>, Unit> config) {
        Intrinsics.checkNotNullParameter(c1627510sLS, "<this>");
        Intrinsics.checkNotNullParameter(initialValue, "initialValue");
        Intrinsics.checkNotNullParameter(config, "config");
        MutableMemberConfig mutableMemberConfig = new MutableMemberConfig(c1627510sLS.Yk1(), initialValue);
        config.invoke(mutableMemberConfig);
        return new C951570alE<>(new C1606440rnT(mutableMemberConfig));
    }
}
