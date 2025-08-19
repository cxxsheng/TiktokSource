package X;

import com.bytedance.live.datacontext.EventMember;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rnU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1606450rnU {
    public static final <T> C951570alE<InterfaceC1616790s4A<T>> LIZ(C1627510sLS c1627510sLS, Function1<? super C1606460rnV<T>, Unit> config) {
        Intrinsics.checkNotNullParameter(c1627510sLS, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        C1606460rnV c1606460rnV = new C1606460rnV(c1627510sLS.Yk1());
        config.invoke(c1606460rnV);
        return new C951570alE<>(new EventMember(c1606460rnV));
    }
}
