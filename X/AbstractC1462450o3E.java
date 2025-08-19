package X;

import X.C1462420o3B;
import X.InterfaceC1462510o3K;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0o3E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1462450o3E<BEHAVIOR, DATA extends InterfaceC1462510o3K, EXTRA extends C1462420o3B> {
    public final Function2<DATA, EXTRA, BEHAVIOR> LIZ;
    public final Map<String, BEHAVIOR> LIZIZ;

    public abstract BEHAVIOR LIZIZ(DATA data, EXTRA extra, BEHAVIOR behavior);

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC1462450o3E(Function2<? super DATA, ? super EXTRA, ? extends BEHAVIOR> behaviorFactory) {
        Intrinsics.checkNotNullParameter(behaviorFactory, "behaviorFactory");
        this.LIZ = behaviorFactory;
        this.LIZIZ = new LinkedHashMap();
    }

    public final synchronized BEHAVIOR LIZ(DATA data, EXTRA extra) {
        BEHAVIOR behaviorInvoke;
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.LIZIZ.containsKey(data.LIZ())) {
            behaviorInvoke = (BEHAVIOR) ((LinkedHashMap) this.LIZIZ).get(data.LIZ());
            Intrinsics.checkNotNull(behaviorInvoke);
            LIZIZ(data, extra, behaviorInvoke);
        } else {
            behaviorInvoke = this.LIZ.invoke(data, extra);
            if (behaviorInvoke != null) {
                this.LIZIZ.put(data.LIZ(), behaviorInvoke);
            } else {
                behaviorInvoke = null;
            }
        }
        return behaviorInvoke;
    }
}
