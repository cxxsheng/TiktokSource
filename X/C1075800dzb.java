package X;

import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS526S0200000_1;
import kotlin.jvm.internal.ALambdaS841S0100000_10;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dzb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1075800dzb {
    public static final /* synthetic */ C1075800dzb LIZ = new C1075800dzb();

    public static C1075790dza LIZ(Object obj) {
        AtomicReference atomicReference = new AtomicReference(obj);
        C1075820dzd c1075820dzd = InterfaceC1075810dzc.LIZIZ;
        ALambdaS841S0100000_10 aLambdaS841S0100000_10 = new ALambdaS841S0100000_10(atomicReference, (AtomicReference<Object>) 98);
        c1075820dzd.getClass();
        return new C1075790dza(new C1075780dzZ(aLambdaS841S0100000_10), new ALambdaS908S0100000_24(atomicReference, (AtomicReference<Object>) 7));
    }

    public static C1075790dza LIZIZ(final Map map) {
        Intrinsics.checkNotNullParameter(map, "map");
        C1075820dzd c1075820dzd = InterfaceC1075810dzc.LIZIZ;
        final String str = "client_server_extra";
        ALambdaS526S0200000_1 aLambdaS526S0200000_1 = new ALambdaS526S0200000_1(map, (Map<Object, Object>) "client_server_extra", (Object) 11);
        c1075820dzd.getClass();
        return new C1075790dza(new C1075780dzZ(aLambdaS526S0200000_1), new Function1<Object, Unit>() { // from class: com.bytedance.ies.ugc.aweme.category.utils.bean.MutableValueHolder$Companion$fromMapNonNull$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
                if (obj != null) {
                    map.put(str, obj);
                } else {
                    map.remove(str);
                }
                return Unit.INSTANCE;
            }
        });
    }
}
