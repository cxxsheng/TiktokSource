package X;

import androidx.core.util.Consumer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0da3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1059960da3 {
    public static final void LIZJ(final InterfaceC1060040daB interfaceC1060040daB, final Function1<? super AbstractC1058070dX0, Unit> observer) {
        Intrinsics.checkNotNullParameter(interfaceC1060040daB, "<this>");
        Intrinsics.checkNotNullParameter(observer, "observer");
        interfaceC1060040daB.getCmtLifecycle().LJII(new Consumer<AbstractC1058070dX0>() { // from class: X.0da4
            @Override // androidx.core.util.Consumer
            public final void accept(AbstractC1058070dX0 it) {
                Intrinsics.checkNotNullParameter(it, "it");
                observer.invoke(it);
                if (Intrinsics.areEqual(it, C1057430dVy.LIZ)) {
                    interfaceC1060040daB.getCmtLifecycle().LIZ(this);
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0da7, androidx.core.util.Consumer] */
    public static final void LJFF(final InterfaceC1060040daB interfaceC1060040daB, final Function1<? super AbstractC1056870dV4, Unit> observer) {
        Intrinsics.checkNotNullParameter(interfaceC1060040daB, "<this>");
        Intrinsics.checkNotNullParameter(observer, "observer");
        final ?? r1 = new Consumer() { // from class: X.0da7
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                Function1<AbstractC1056870dV4, Unit> function1 = observer;
                Intrinsics.checkNotNull(obj);
                function1.invoke(obj);
            }
        };
        interfaceC1060040daB.getCmtLifecycle().LJI(r1);
        interfaceC1060040daB.getLifecycle().addObserver(new C044H(interfaceC1060040daB, new Runnable() { // from class: X.0daA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                interfaceC1060040daB.getCmtLifecycle().LIZIZ(r1);
            }
        }));
    }

    public static final void LJI(final InterfaceC1060040daB interfaceC1060040daB, final Consumer<Boolean> consumer) {
        Intrinsics.checkNotNullParameter(interfaceC1060040daB, "<this>");
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        interfaceC1060040daB.getCmtLifecycle().LJFF(consumer);
        interfaceC1060040daB.getLifecycle().addObserver(new C044H(interfaceC1060040daB, new Runnable() { // from class: X.0da6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                interfaceC1060040daB.getCmtLifecycle().LIZLLL(consumer);
            }
        }));
    }

    public static final <T extends AbstractC1058070dX0> void LIZIZ(final InterfaceC1060040daB interfaceC1060040daB, final Class<T> clazz, final Function1<? super T, Unit> observer) {
        Intrinsics.checkNotNullParameter(interfaceC1060040daB, "<this>");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(observer, "observer");
        interfaceC1060040daB.getCmtLifecycleCache().LIZ(clazz, new Consumer<AbstractC1058070dX0>() { // from class: X.0da1
            @Override // androidx.core.util.Consumer
            public final void accept(AbstractC1058070dX0 event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (Intrinsics.areEqual(clazz, event.getClass())) {
                    observer.invoke(event);
                }
                if (Intrinsics.areEqual(event, C1057430dVy.LIZ)) {
                    interfaceC1060040daB.getCmtLifecycleCache().LIZIZ(clazz, this);
                }
            }
        });
    }

    public static final <T extends AbstractC1058070dX0> void LIZLLL(final InterfaceC1060040daB interfaceC1060040daB, final Class<T> clazz, final Function1<? super T, Unit> observer) {
        Intrinsics.checkNotNullParameter(interfaceC1060040daB, "<this>");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(observer, "observer");
        interfaceC1060040daB.getCmtLifecycleCache().LIZ(clazz, new Consumer<AbstractC1058070dX0>() { // from class: X.0da2
            @Override // androidx.core.util.Consumer
            public final void accept(AbstractC1058070dX0 event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (Intrinsics.areEqual(clazz, event.getClass())) {
                    observer.invoke(event);
                    interfaceC1060040daB.getCmtLifecycleCache().LIZIZ(clazz, this);
                }
                if (Intrinsics.areEqual(event, C1057430dVy.LIZ)) {
                    interfaceC1060040daB.getCmtLifecycleCache().LIZIZ(clazz, this);
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.05bA] */
    public static final <T extends AbstractC1058880dYJ> void LIZ(final InterfaceC1060040daB interfaceC1060040daB, final Class<T> clazz, final Function1<? super T, Unit> observer) {
        Intrinsics.checkNotNullParameter(interfaceC1060040daB, "<this>");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(observer, "observer");
        final ?? r1 = new Consumer() { // from class: X.05bA
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                if (Intrinsics.areEqual(clazz, obj.getClass())) {
                    Function1<T, Unit> function1 = observer;
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.comment.arch.LifecycleOwnerKt.observeFragmentEvent");
                    function1.invoke(obj);
                }
            }
        };
        interfaceC1060040daB.getCmtLifecycle().LJ(r1);
        interfaceC1060040daB.getLifecycle().addObserver(new C044H(interfaceC1060040daB, new Runnable() { // from class: X.0da8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                interfaceC1060040daB.getCmtLifecycle().LIZJ(r1);
            }
        }));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.05BB, androidx.core.util.Consumer] */
    public static final <T extends AbstractC1056870dV4> void LJ(final InterfaceC1060040daB interfaceC1060040daB, final Class<T> clazz, final Function1<? super T, Unit> observer) {
        Intrinsics.checkNotNullParameter(interfaceC1060040daB, "<this>");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(observer, "observer");
        final ?? r1 = new Consumer() { // from class: X.05BB
            @Override // androidx.core.util.Consumer
            public final void accept(Object obj) {
                if (Intrinsics.areEqual(clazz, obj.getClass())) {
                    Function1<T, Unit> function1 = observer;
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.comment.arch.LifecycleOwnerKt.observePageState");
                    function1.invoke(obj);
                }
            }
        };
        interfaceC1060040daB.getCmtLifecycle().LJI(r1);
        interfaceC1060040daB.getLifecycle().addObserver(new C044H(interfaceC1060040daB, new Runnable() { // from class: X.0da9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                interfaceC1060040daB.getCmtLifecycle().LIZIZ(r1);
            }
        }));
    }
}
