package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lhw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public class C554370Lhw<E> {
    public final Function1<E, Object> LIZ;
    public final List<E> LIZIZ;
    public C554350Lhu<E> LIZJ;

    public void LIZ(E e) {
    }

    public void LIZLLL(List<E> list) {
        Intrinsics.checkNotNullParameter(list, "list");
    }

    public void LJ(List<E> list) {
        Intrinsics.checkNotNullParameter(list, "list");
    }

    public C554370Lhw() {
        this(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C554370Lhw(Function1<? super E, ? extends Object> function1) {
        this.LIZ = function1;
        this.LIZIZ = new ArrayList();
        this.LIZJ = new C554350Lhu<>(new AbstractC554380Lhx<T>() { // from class: X.0Lhv
        }, "flow_none");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZIZ(AbstractC554380Lhx<E> op, String source) {
        Intrinsics.checkNotNullParameter(op, "op");
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZJ = new C554350Lhu<>(op, source);
        if (op instanceof C554330Lhs) {
            ((ArrayList) this.LIZIZ).removeAll(((C554330Lhs) op).LIZ);
            return;
        }
        if (op instanceof C554340Lht) {
            int size = ((ArrayList) this.LIZIZ).size();
            int i = ((C554340Lht) op).LIZ;
            if (i < 0 || i >= size) {
                return;
            }
            try {
                LIZ(((ArrayList) this.LIZIZ).remove(((C554340Lht) op).LIZ));
                Result.m1866constructorimpl(Unit.INSTANCE);
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.vie1.FlowDataSet", "operate", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return;
            }
        }
        if (op instanceof C554440Li3) {
            LJ(this.LIZIZ);
            ((ArrayList) this.LIZIZ).clear();
            return;
        }
        if (op instanceof C554430Li2) {
            ((ArrayList) this.LIZIZ).retainAll(((C554430Li2) op).LIZ);
            return;
        }
        if (!(op instanceof C554390Lhy)) {
            return;
        }
        C554390Lhy c554390Lhy = (C554390Lhy) op;
        LIZLLL(c554390Lhy.LIZ);
        if (!(c554390Lhy instanceof C554420Li1) && !(c554390Lhy instanceof C554410Li0)) {
            if (c554390Lhy instanceof C554400Lhz) {
                if (((ArrayList) this.LIZIZ).size() == 0) {
                    ((C554400Lhz) op).LIZJ = false;
                }
                C554400Lhz c554400Lhz = (C554400Lhz) op;
                ((ArrayList) this.LIZIZ).addAll(c554400Lhz.LIZIZ, c554400Lhz.LIZ);
            }
        } else {
            LJ(this.LIZIZ);
            ((ArrayList) this.LIZIZ).clear();
            ((ArrayList) this.LIZIZ).addAll(c554390Lhy.LIZ);
        }
        Function1<E, Object> function1 = this.LIZ;
        if (function1 == null) {
            return;
        }
        List<E> list = this.LIZIZ;
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        Iterator<E> it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            E next = it.next();
            if (hashSet.add(function1.invoke(next))) {
                arrayList.add(next);
            }
        }
        ((ArrayList) this.LIZIZ).clear();
        ((ArrayList) this.LIZIZ).addAll(arrayList);
    }
}
