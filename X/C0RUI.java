package X;

import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RUI, reason: invalid class name */
/* loaded from: classes9.dex */
public abstract class C0RUI<Param, Target> {
    public final C0RUL LIZ = new C0RUL() { // from class: X.0RUJ
        @Override // X.C0RUL
        public final String nextTaskID() {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
    };

    public abstract C700740RTx LIZ(Object obj, String str);

    public C0RUI(int i) {
    }
}
