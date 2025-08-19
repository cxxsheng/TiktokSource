package X;

import com.bytedance.android.live.core.utils.StateMachine;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZfX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C909600ZfX {
    public static StateMachine LIZ(Function1 init) {
        Intrinsics.checkNotNullParameter(init, "init");
        StateMachine.GraphBuilder graphBuilder = new StateMachine.GraphBuilder(null);
        init.invoke(graphBuilder);
        STATE state = graphBuilder.LIZ;
        if (state != 0) {
            return new StateMachine(new C909590ZfW(state, MapsKt__MapsKt.toMap(graphBuilder.LIZIZ), CollectionsKt___CollectionsKt.toList(graphBuilder.LIZJ)));
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }
}
