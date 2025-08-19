package X;

import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FST, reason: invalid class name */
/* loaded from: classes47.dex */
public abstract class C1FST<Param, Target> {
    public final C1FSX LIZ = new C1FSX() { // from class: X.1FSU
        @Override // X.C1FSX
        public final String nextTaskID() {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
    };

    public abstract C1FSK LIZ(Object obj, String str);

    public C1FST(int i) {
    }
}
