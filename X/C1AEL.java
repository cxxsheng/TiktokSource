package X;

import com.bytedance.ies.fluent2.cache.ListCache;
import com.bytedance.ies.fluent2.net.RequestType;
import kotlin.jvm.internal.ALambdaS982S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.1AEL, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AEL {
    /* JADX WARN: Multi-variable type inference failed */
    public static final void LIZ(ListCache cache, C2180061ADp eventDispatcher) {
        T t2;
        Intrinsics.checkNotNullParameter(cache, "cache");
        Intrinsics.checkNotNullParameter(eventDispatcher, "eventDispatcher");
        C1AFJ c1afjLIZJ = eventDispatcher.LIZJ(RequestType.REFRESH);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C1ADO c1ado = (C1ADO) c1afjLIZJ.LIZIZ;
        if (c1ado == null) {
            t2 = 0;
        } else {
            t2 = c1ado.LIZ;
        }
        objectRef.element = t2;
        c1afjLIZJ.LJI(new C1AFQ() { // from class: X.1AEM
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C1AFQ
            public final void update(Object obj) {
                T t3;
                Ref.ObjectRef currentStatus = objectRef;
                C1ADO c1ado2 = (C1ADO) obj;
                Intrinsics.checkNotNullParameter(currentStatus, "$currentStatus");
                if (c1ado2 == null) {
                    t3 = 0;
                } else {
                    t3 = c1ado2.LIZ;
                }
                currentStatus.element = t3;
            }
        });
        cache.LJII(new ALambdaS982S0100000_46(objectRef, (Ref.ObjectRef<C1ADX>) 0));
    }
}
