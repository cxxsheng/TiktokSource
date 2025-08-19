package X;

import android.app.Activity;
import android.app.Fragment;
import android.app.FragmentManager;
import android.os.Bundle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0j1P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1269120j1P implements Function1<Activity, Unit> {
    public final FragmentManagerFragmentLifecycleCallbacksC1269130j1Q a = new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.0j1Q
        @Override // android.app.FragmentManager.FragmentLifecycleCallbacks
        public final void onFragmentDestroyed(FragmentManager fragmentManager, Fragment fragment) {
            if (this.LIZ.c.invoke().LIZJ) {
                C1269220j1Z c1269220j1Z = this.LIZ.b;
                synchronized (c1269220j1Z) {
                    c1269220j1Z.LJ(fragment);
                }
            }
        }

        @Override // android.app.FragmentManager.FragmentLifecycleCallbacks
        public final void onFragmentCreated(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
            if (this.LIZ.c.invoke().LIZJ && fragment != null) {
                this.LIZ.b.LIZLLL(fragment);
            }
        }
    };
    public final C1269220j1Z b;
    public final Function0<C1269190j1W> c;

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Activity activity) {
        activity.getFragmentManager().registerFragmentLifecycleCallbacks(this.a, true);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0j1Q] */
    public C1269120j1P(C1269220j1Z c1269220j1Z, Function0<C1269190j1W> function0) {
        this.b = c1269220j1Z;
        this.c = function0;
    }
}
