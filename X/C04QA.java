package X;

import com.bytedance.android.livesdk.room.state.ContainerLifecycle;
import com.bytedance.android.livesdk.room.state.ContainerScrollLifecycle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04QA, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04QA {
    public static final void LIZ(ContainerLifecycle containerLifecycle, Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(containerLifecycle, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        if (containerLifecycle == ContainerLifecycle.ON_ACTIVITY_CREATED) {
            action.invoke();
        }
    }

    public static final void LIZIZ(ContainerLifecycle containerLifecycle, Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(containerLifecycle, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        if (containerLifecycle == ContainerLifecycle.ON_CONFIGURATION_CHANGED) {
            action.invoke();
        }
    }

    public static final void LIZJ(ContainerLifecycle containerLifecycle, Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(containerLifecycle, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        if (containerLifecycle == ContainerLifecycle.ON_CREATE_VIEW) {
            action.invoke();
        }
    }

    public static final void LIZLLL(ContainerLifecycle containerLifecycle, Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(containerLifecycle, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        if (containerLifecycle == ContainerLifecycle.ON_DESTROY) {
            action.invoke();
        }
    }

    public static final void LJ(ContainerScrollLifecycle containerScrollLifecycle, Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(containerScrollLifecycle, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        if (containerScrollLifecycle == ContainerScrollLifecycle.ON_PAGE_SCROLL_STATE_CHANGED) {
            action.invoke();
        }
    }

    public static final void LJFF(ContainerScrollLifecycle containerScrollLifecycle, Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(containerScrollLifecycle, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        if (containerScrollLifecycle == ContainerScrollLifecycle.ON_PAGE_SELECTED) {
            action.invoke();
        }
    }

    public static final void LJI(ContainerLifecycle containerLifecycle, Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(containerLifecycle, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        if (containerLifecycle == ContainerLifecycle.ON_PAUSE) {
            action.invoke();
        }
    }

    public static final void LJII(ContainerLifecycle containerLifecycle, Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(containerLifecycle, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        if (containerLifecycle == ContainerLifecycle.ON_RESUME) {
            action.invoke();
        }
    }

    public static final void LJIIIIZZ(ContainerLifecycle containerLifecycle, Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(containerLifecycle, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        if (containerLifecycle == ContainerLifecycle.ON_START) {
            action.invoke();
        }
    }

    public static final void LJIIIZ(ContainerLifecycle containerLifecycle, Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(containerLifecycle, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        if (containerLifecycle == ContainerLifecycle.ON_STOP) {
            action.invoke();
        }
    }
}
