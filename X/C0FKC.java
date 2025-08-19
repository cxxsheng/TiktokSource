package X;

import androidx.compose.ui.node.ObserverNodeOwnerScope;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0FKC, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FKC {
    public static final <T extends C0FK7 & C0FLH> void LIZ(T t2, Function0<Unit> function0) {
        ObserverNodeOwnerScope observerNodeOwnerScope = t2.g;
        if (observerNodeOwnerScope == null) {
            observerNodeOwnerScope = new ObserverNodeOwnerScope(t2);
            t2.g = observerNodeOwnerScope;
        }
        C0FK2.LJFF(t2).getSnapshotObserver().LIZIZ(observerNodeOwnerScope, ObserverNodeOwnerScope.b, function0);
    }
}
