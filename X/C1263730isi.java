package X;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0isi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1263730isi implements Function1<Activity, Unit> {
    public final C1263720ish a = new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.0ish
        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public final void onFragmentViewDestroyed(FragmentManager fragmentManager, Fragment fragment) {
            View view = fragment.getView();
            if (view != null && this.a.c.invoke().LIZLLL) {
                this.a.b.LIZLLL(view);
            }
        }

        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public final void onFragmentDestroyed(FragmentManager fragmentManager, Fragment fragment) {
            if (this.a.c.invoke().LIZJ) {
                synchronized (this.a.b) {
                    r1.LJ--;
                }
                this.a.b.LIZLLL(fragment);
            }
        }

        @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
        public final void onFragmentCreated(FragmentManager fragmentManager, Fragment fragment, Bundle bundle) {
            if (this.a.c.invoke().LIZJ) {
                C1263630isY c1263630isY = this.a.b;
                synchronized (c1263630isY) {
                    c1263630isY.LJ++;
                }
            }
        }
    };
    public final C1263630isY b;
    public final Function0<C1263710isg> c;

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Activity activity) {
        Activity activity2 = activity;
        if (activity2 instanceof FragmentActivity) {
            ((FragmentActivity) activity2).getSupportFragmentManager().registerFragmentLifecycleCallbacks(this.a, true);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0ish] */
    public C1263730isi(C1263630isY c1263630isY, Function0<C1263710isg> function0) {
        this.b = c1263630isY;
        this.c = function0;
    }
}
