package X;

import X.C0E74;
import X.C0E7G;
import X.InterfaceC363570E7c;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.bytedance.android.ec.yata.store.core.YataState;
import com.bytedance.android.ec.yata.store.redux.StoreKt$createStoreInternal$3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Function;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS566S0200000_41;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Ref;

/* renamed from: X.1GO6, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GO6 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.bytedance.android.ec.yata.store.redux.StoreKt$createStoreInternal$dispatcher$1] */
    public static final C0E71 LIZ(YataState yataState, C363460E6r c363460E6r, C1GOC c1goc) {
        if (c1goc != null) {
            return c1goc.LIZ(new C1GO8<Object>() { // from class: X.1GO7
                @Override // X.C1GO8
                public final C0E71 LIZ(C363460E6r c363460E6r2, YataState yataState2) {
                    return C1GO6.LIZ(yataState2, c363460E6r2, null);
                }
            }).LIZ(c363460E6r, yataState);
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = c363460E6r;
        final Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        objectRef2.element = yataState;
        final Ref.ObjectRef objectRef3 = new Ref.ObjectRef();
        objectRef3.element = new ArrayList();
        final Ref.ObjectRef objectRef4 = new Ref.ObjectRef();
        objectRef4.element = objectRef3.element;
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = false;
        return new StoreKt$createStoreInternal$3(booleanRef, new ALambdaS566S0200000_41(objectRef4, objectRef3, 4), objectRef4, new ALambdaS882S0100000_51(objectRef2, 17), new C0E7J() { // from class: com.bytedance.android.ec.yata.store.redux.StoreKt$createStoreInternal$dispatcher$1
            /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r1v6, types: [T, java.lang.Iterable, java.util.List] */
            @Override // X.C0E7J
            public final C0E7G LIZ(C0E7G c0e7g) {
                if (!(c0e7g instanceof Function)) {
                    try {
                        booleanRef.element = true;
                        YaTaLog yaTaLog = YaTaLog.INSTANCE;
                        yaTaLog.d("YataState_Store", AFLambdaS303S0000000_7.get$arr$(219));
                        Ref.ObjectRef objectRef5 = objectRef2;
                        objectRef5.element = ((C0E74) objectRef.element).LIZ(objectRef5.element, c0e7g);
                        yaTaLog.d("YataState_Store", AFLambdaS303S0000000_7.get$arr$(220));
                        booleanRef.element = false;
                        ?? r1 = (List) objectRef4.element;
                        objectRef3.element = r1;
                        Iterator it = r1.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC363570E7c) it.next()).LIZ(c0e7g.getData());
                        }
                        return c0e7g;
                    } catch (Throwable th) {
                        booleanRef.element = false;
                        throw th;
                    }
                }
                "Failed requirement.".toString();
                throw new IllegalArgumentException("Failed requirement.");
            }
        });
    }
}
