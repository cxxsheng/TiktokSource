package X;

import com.bytedance.android.livesdk.ktvapi.util.KtvCommonSettingHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PUy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C650050PUy implements InterfaceC649980PUr {
    public AbstractC650060PUz a = C0PV2.LIZJ;
    public final CopyOnWriteArrayList<C0PV3> b = new CopyOnWriteArrayList<>();

    @Override // X.InterfaceC649980PUr
    public final void O10() {
    }

    @Override // X.InterfaceC649980PUr
    public final void Oe0() {
    }

    @Override // X.InterfaceC649980PUr
    public final void Q70() {
    }

    @Override // X.InterfaceC649980PUr
    public final void gp0() {
    }

    @Override // X.InterfaceC649980PUr
    public final void sU0() {
    }

    public final void LIZ(InterfaceC649980PUr lc) {
        Intrinsics.checkNotNullParameter(lc, "lc");
        this.b.add(new C649970PUq(lc));
    }

    public final void LIZIZ(Function0<Unit> cb) {
        Intrinsics.checkNotNullParameter(cb, "cb");
        if (!(this.a instanceof C0PV1)) {
            Lazy lazy = KtvCommonSettingHelper.LIZ;
        } else {
            cb.invoke();
        }
    }

    public final void LIZJ(InterfaceC649980PUr lc) {
        Intrinsics.checkNotNullParameter(lc, "lc");
        CopyOnWriteArrayList<C0PV3> copyOnWriteArrayList = this.b;
        ArrayList arrayList = new ArrayList();
        Iterator<C0PV3> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            C0PV3 next = it.next();
            C0PV3 c0pv3 = next;
            if ((c0pv3 instanceof C649970PUq) && Intrinsics.areEqual(((C649970PUq) c0pv3).a, lc)) {
                arrayList.add(next);
            }
        }
        this.b.removeAll(arrayList);
    }

    public final void LIZLLL(final C0PUI event) {
        Intrinsics.checkNotNullParameter(event, "event");
        AbstractC650060PUz abstractC650060PUz = this.a;
        if (event instanceof C315120CGt) {
            this.a = new AbstractC650060PUz(event) { // from class: X.0PV1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(event, "InRoom");
                    Intrinsics.checkNotNullParameter(event, "event");
                }
            };
        } else if (event instanceof C0PUO) {
            this.a = new AbstractC650060PUz(event) { // from class: X.0PV0
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(event, "Feed");
                    Intrinsics.checkNotNullParameter(event, "event");
                }
            };
        } else if (event instanceof C0PUR) {
            this.a = C0PV2.LIZJ;
        } else {
            abstractC650060PUz.LIZ = event;
        }
        Iterator<C0PV3> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onEvent(event, this.a);
        }
        if (!Intrinsics.areEqual(abstractC650060PUz.LIZIZ, this.a.LIZIZ)) {
            Iterator<C0PV3> it2 = this.b.iterator();
            while (it2.hasNext()) {
                it2.next().LIZ(this.a);
            }
        }
    }
}
