package X;

import io.reactivex.subjects.BehaviorSubject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ohu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1487670ohu {
    public InterfaceC1487730oi0 LIZ;
    public final BehaviorSubject<InterfaceC1487730oi0> LIZIZ;

    public C1487670ohu() {
        C1487720ohz c1487720ohz = new C1487720ohz();
        this.LIZ = c1487720ohz;
        BehaviorSubject<InterfaceC1487730oi0> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(c1487720ohz);
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        this.LIZIZ = behaviorSubjectCreateDefault;
    }

    public final void LIZ(InterfaceC1779906rK action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof C1779806rJ) {
            C1487680ohv c1487680ohv = new C1487680ohv(((C1779806rJ) action).LIZ);
            this.LIZ = c1487680ohv;
            this.LIZIZ.onNext(c1487680ohv);
        } else if (action instanceof C1487690ohw) {
            C1487700ohx c1487700ohx = new C1487700ohx(((C1487690ohw) action).LIZ);
            this.LIZ = c1487700ohx;
            this.LIZIZ.onNext(c1487700ohx);
        } else {
            if (!(action instanceof C1487710ohy)) {
                return;
            }
            C1487720ohz c1487720ohz = new C1487720ohz();
            this.LIZ = c1487720ohz;
            this.LIZIZ.onNext(c1487720ohz);
        }
    }
}
