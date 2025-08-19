package X;

import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0j1R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1269140j1R implements Function1<Activity, Unit> {
    public final C1269150j1S a = new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.0j1S
        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public final void onFragmentDestroyed(FragmentManager fragmentManager, Fragment fragment) {
            if (this.a.c.invoke().LIZJ) {
                C1269220j1Z c1269220j1Z = this.a.b;
                synchronized (c1269220j1Z) {
                    c1269220j1Z.LJ(fragment);
                }
            }
        }

        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public final void onFragmentCreated(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
            if (this.a.c.invoke().LIZJ) {
                this.a.b.LIZLLL(fragment);
            }
        }
    };
    public final C1269220j1Z b;
    public final Function0<C1269190j1W> c;

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Activity activity) {
        Activity activity2 = activity;
        if (activity2 instanceof FragmentActivity) {
            ((FragmentActivity) activity2).getSupportFragmentManager().registerFragmentLifecycleCallbacks(this.a, true);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0j1S] */
    public C1269140j1R(C1269220j1Z c1269220j1Z, Function0<C1269190j1W> function0) {
        this.b = c1269220j1Z;
        this.c = function0;
    }
}
