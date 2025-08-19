package X;

import Y.AComparatorS83S0000000_32;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.utils.rxutils.autodispose.lifecycle.LifecycleEndedException;
import com.bytedance.android.live.core.utils.rxutils.autodispose.lifecycle.LifecycleNotStartedException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.functions.Predicate;

/* renamed from: X.0sWZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1634400sWZ implements InterfaceC1634260sWL {
    public final InterfaceC1634450sWe<Lifecycle.Event> LIZ;
    public final C1634390sWY LIZIZ;

    @Override // X.InterfaceC1634260sWL
    public final CompletableSource LIZ() throws Exception {
        Lifecycle.Event event;
        Predicate<? super Lifecycle.Event> predicate;
        final AComparatorS83S0000000_32 aComparatorS83S0000000_32;
        C1634390sWY c1634390sWY = this.LIZIZ;
        c1634390sWY.getClass();
        int i = C099O.LIZ[c1634390sWY.a.getCurrentState().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3 && i != 4) {
                    event = Lifecycle.Event.ON_DESTROY;
                } else {
                    event = Lifecycle.Event.ON_RESUME;
                }
            } else {
                event = Lifecycle.Event.ON_START;
            }
        } else {
            event = Lifecycle.Event.ON_CREATE;
        }
        c1634390sWY.b.onNext(event);
        Lifecycle.Event value = this.LIZIZ.b.getValue();
        InterfaceC1634450sWe<Lifecycle.Event> interfaceC1634450sWe = this.LIZ;
        if (value != null) {
            try {
                final Lifecycle.Event eventApply = interfaceC1634450sWe.apply(value);
                C1634390sWY c1634390sWY2 = this.LIZIZ;
                if ((eventApply instanceof Comparable) && (aComparatorS83S0000000_32 = C1634490sWi.LIZ) != null) {
                    predicate = new Predicate() { // from class: X.0sWf
                        @Override // io.reactivex.functions.Predicate
                        public final boolean test(Object obj) {
                            if (aComparatorS83S0000000_32.compare(obj, eventApply) >= 0) {
                                return true;
                            }
                            return false;
                        }
                    };
                } else {
                    predicate = new Predicate() { // from class: X.0sWg
                        @Override // io.reactivex.functions.Predicate
                        public final boolean test(Object obj) {
                            return obj.equals(eventApply);
                        }
                    };
                }
                return c1634390sWY2.skip(1L).takeUntil(predicate).ignoreElements();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.co.ut.rx.aut8.lif.lif14", "res5sco1flif1", "java/lang/Exception", ProfileManager.VERSION);
                if (!(e instanceof LifecycleEndedException)) {
                    return Completable.error(e);
                }
                throw e;
            }
        }
        throw new LifecycleNotStartedException();
    }

    public C1634400sWZ(Lifecycle lifecycle, C1634430sWc c1634430sWc) {
        this.LIZIZ = new C1634390sWY(lifecycle);
        this.LIZ = c1634430sWc;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0sWc] */
    public static C1634400sWZ LIZIZ(Lifecycle lifecycle, final Lifecycle.Event event) {
        return new C1634400sWZ(lifecycle, new InterfaceC1634450sWe<Lifecycle.Event>(event) { // from class: X.0sWc
            public final Lifecycle.Event a;

            @Override // X.InterfaceC1634450sWe, io.reactivex.functions.Function
            public final Object apply(Object obj) {
                return this.a;
            }

            {
                this.a = event;
            }
        });
    }

    public static C1634400sWZ LIZJ(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        return LIZIZ(lifecycleOwner.getLifecycle(), event);
    }
}
