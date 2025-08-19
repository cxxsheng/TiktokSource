package X;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "请使用新的ICloudGameRuntimeProvider")
/* renamed from: X.125v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public abstract class AbstractC197420125v {
    public final AnonymousClass1258 a;
    public final List<Function0<Unit>> b;

    public void LIZIZ(boolean z) {
    }

    public void LIZJ() {
    }

    public void LIZLLL() {
    }

    public void LJ() {
    }

    public abstract void LJFF();

    public void LJI(boolean z) {
    }

    public void LJII(Integer num, String str, boolean z) {
    }

    public void LJIIIZ() {
    }

    public void onPerformanceEvent(C197415125q c197415125q) {
    }

    public void LJIIIIZZ() {
        List<Function0<Unit>> executes = this.b;
        Intrinsics.checkNotNullExpressionValue(executes, "executes");
        Iterator<T> it = executes.iterator();
        while (it.hasNext()) {
            ((Function0) it.next()).invoke();
        }
        this.b.clear();
    }

    public AbstractC197420125v(AnonymousClass1258 middleWire) {
        Intrinsics.checkNotNullParameter(middleWire, "middleWire");
        this.a = middleWire;
        this.b = Collections.synchronizedList(new ArrayList());
    }

    public final void LIZ(Function0<Unit> execute) {
        Intrinsics.checkNotNullParameter(execute, "execute");
        InterfaceC197421125w interfaceC197421125w = this.a.LIZ;
        if (interfaceC197421125w != null && interfaceC197421125w.LJFF() != null) {
            execute.invoke();
        } else {
            this.b.add(execute);
        }
    }
}
