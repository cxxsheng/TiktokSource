package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.router.SmartRouter;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dl1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2269161Dl1 {
    public static final WeakHashMap<FragmentActivity, C2269161Dl1> LJ = new WeakHashMap<>();
    public volatile boolean LIZ;
    public final WeakReference<FragmentActivity> LIZIZ;
    public InterfaceC2269191Dl4 LIZJ;
    public volatile int LIZLLL;

    public final boolean LIZ() {
        FragmentActivity fragmentActivity = this.LIZIZ.get();
        if (fragmentActivity != null && !this.LIZ) {
            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            for (Fragment fragment : supportFragmentManager.getFragments()) {
                if (!fragment.isAdded() || fragment.isHidden() || (!Intrinsics.areEqual(fragment.getTag(), "BulletPopUp") && !Intrinsics.areEqual(fragment.getTag(), "Annie Dialog"))) {
                }
            }
            return true;
        }
        return false;
    }

    public C2269161Dl1(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        this.LIZIZ = new WeakReference<>(fragmentActivity);
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        supportFragmentManager.registerFragmentLifecycleCallbacks(new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.1Dl2
            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentDetached(FragmentManager fm, Fragment f) {
                InterfaceC2269191Dl4 interfaceC2269191Dl4;
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                if (Intrinsics.areEqual(f.getTag(), "BulletPopUp") || Intrinsics.areEqual(f.getTag(), "Annie Dialog")) {
                    C2269161Dl1 c2269161Dl1 = this.a;
                    synchronized (c2269161Dl1) {
                        c2269161Dl1.LIZ = false;
                        c2269161Dl1.LIZLLL--;
                        if (c2269161Dl1.LIZLLL == 0 && (interfaceC2269191Dl4 = c2269161Dl1.LIZJ) != null) {
                            interfaceC2269191Dl4.LIZ();
                        }
                    }
                }
            }

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentAttached(FragmentManager fm, Fragment f, Context context) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                Intrinsics.checkNotNullParameter(context, "context");
                if (Intrinsics.areEqual(f.getTag(), "BulletPopUp") || Intrinsics.areEqual(f.getTag(), "Annie Dialog")) {
                    C2269161Dl1 c2269161Dl1 = this.a;
                    synchronized (c2269161Dl1) {
                        c2269161Dl1.LIZ = false;
                        c2269161Dl1.LIZLLL++;
                    }
                }
            }
        }, false);
    }

    public final boolean LIZIZ(String schema, InterfaceC2269191Dl4 interfaceC2269191Dl4) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        FragmentActivity fragmentActivity = this.LIZIZ.get();
        if (fragmentActivity != null && LIZ()) {
            synchronized (this) {
                SmartRouter.buildRoute(fragmentActivity, schema).open();
                this.LIZ = true;
                this.LIZJ = interfaceC2269191Dl4;
            }
            return true;
        }
        return false;
    }
}
