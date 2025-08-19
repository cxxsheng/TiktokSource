package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zQj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1899860zQj {
    public Lifecycle.State LIZ;
    public final LifecycleEventObserver LIZIZ;

    public final void LIZ(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Lifecycle.State targetState = event.getTargetState();
        C1899870zQk c1899870zQk = LifecycleRegistry.Companion;
        Lifecycle.State state = this.LIZ;
        c1899870zQk.getClass();
        this.LIZ = C1899870zQk.LIZ(state, targetState);
        LifecycleEventObserver lifecycleEventObserver = this.LIZIZ;
        Intrinsics.checkNotNull(lifecycleOwner);
        lifecycleEventObserver.onStateChanged(lifecycleOwner, event);
        this.LIZ = targetState;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1899860zQj(final androidx.lifecycle.LifecycleObserver r6, androidx.lifecycle.Lifecycle.State r7) {
        /*
            r5 = this;
            java.lang.String r0 = "initialState"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r5.<init>()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            java.lang.String r0 = "object"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            boolean r1 = r6 instanceof androidx.lifecycle.LifecycleEventObserver
            boolean r0 = r6 instanceof androidx.lifecycle.DefaultLifecycleObserver
            if (r1 == 0) goto L27
            if (r0 == 0) goto L87
            X.0AzD r2 = new X.0AzD
            r0 = r6
            androidx.lifecycle.DefaultLifecycleObserver r0 = (androidx.lifecycle.DefaultLifecycleObserver) r0
            androidx.lifecycle.LifecycleEventObserver r6 = (androidx.lifecycle.LifecycleEventObserver) r6
            r2.<init>(r0, r6)
        L22:
            r5.LIZIZ = r2
            r5.LIZ = r7
            return
        L27:
            if (r0 == 0) goto L32
            X.0AzD r2 = new X.0AzD
            androidx.lifecycle.DefaultLifecycleObserver r6 = (androidx.lifecycle.DefaultLifecycleObserver) r6
            r0 = 0
            r2.<init>(r6, r0)
            goto L22
        L32:
            if (r1 != 0) goto L87
            java.lang.Class r2 = r6.getClass()
            int r1 = X.C0HP9.LIZJ(r2)
            r0 = 2
            if (r1 != r0) goto L81
            java.util.Map<java.lang.Class<?>, java.util.List<java.lang.reflect.Constructor<? extends androidx.lifecycle.GeneratedAdapter>>> r0 = X.C0HP9.LIZIZ
            java.util.HashMap r0 = (java.util.HashMap) r0
            java.lang.Object r4 = r0.get(r2)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            java.util.List r4 = (java.util.List) r4
            int r1 = r4.size()
            r0 = 1
            r3 = 0
            if (r1 != r0) goto L64
            java.lang.Object r0 = r4.get(r3)
            java.lang.reflect.Constructor r0 = (java.lang.reflect.Constructor) r0
            androidx.lifecycle.GeneratedAdapter r0 = X.C0HP9.LIZ(r0, r6)
            X.0zQm r2 = new X.0zQm
            r2.<init>(r0)
            goto L22
        L64:
            int r2 = r4.size()
            androidx.lifecycle.GeneratedAdapter[] r1 = new androidx.lifecycle.GeneratedAdapter[r2]
        L6a:
            if (r3 >= r2) goto L7b
            java.lang.Object r0 = r4.get(r3)
            java.lang.reflect.Constructor r0 = (java.lang.reflect.Constructor) r0
            androidx.lifecycle.GeneratedAdapter r0 = X.C0HP9.LIZ(r0, r6)
            r1[r3] = r0
            int r3 = r3 + 1
            goto L6a
        L7b:
            X.0zQl r2 = new X.0zQl
            r2.<init>(r1)
            goto L22
        L81:
            X.0HPD r2 = new X.0HPD
            r2.<init>(r6)
            goto L22
        L87:
            r2 = r6
            androidx.lifecycle.LifecycleEventObserver r2 = (androidx.lifecycle.LifecycleEventObserver) r2
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1899860zQj.<init>(androidx.lifecycle.LifecycleObserver, androidx.lifecycle.Lifecycle$State):void");
    }
}
