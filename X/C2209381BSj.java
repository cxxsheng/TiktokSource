package X;

import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.ss.android.ugc.aweme.tetris.page.manager.RouteManager;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BSj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2209381BSj {
    public final RouteManager LIZ;
    public final C2209421BSn LIZIZ;
    public C2209401BSl LIZJ;

    public final void LIZ(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        C2209401BSl c2209401BSl = new C2209401BSl(name, 0, true);
        this.LIZJ = c2209401BSl;
        RouteManager routeManager = this.LIZ;
        routeManager.getClass();
        routeManager.LIZIZ = c2209401BSl;
        C2209421BSn c2209421BSn = this.LIZIZ;
        C2209401BSl root = this.LIZJ;
        if (root == null) {
            Intrinsics.throwUninitializedPropertyAccessException("root");
            root = null;
        }
        c2209421BSn.getClass();
        Intrinsics.checkNotNullParameter(root, "root");
        c2209421BSn.LIZ = root;
    }

    public final void LJFF(String nodeName) {
        C2209401BSl c2209401BSlLIZIZ;
        Intrinsics.checkNotNullParameter(nodeName, "nodeName");
        C2209401BSl c2209401BSlLIZIZ2 = this.LIZIZ.LIZIZ("page_feed");
        if (c2209401BSlLIZIZ2 == null || (c2209401BSlLIZIZ = this.LIZIZ.LIZIZ(nodeName)) == null) {
            return;
        }
        if (Intrinsics.areEqual(c2209401BSlLIZIZ2.LJFF, c2209401BSlLIZIZ)) {
            c2209401BSlLIZIZ2.LJFF = null;
        }
        if (Intrinsics.areEqual(c2209401BSlLIZIZ2.LJIIIZ, c2209401BSlLIZIZ)) {
            c2209401BSlLIZIZ2.LJIIIZ = null;
        }
        ((ArrayList) c2209401BSlLIZIZ2.LJ).remove(c2209401BSlLIZIZ);
    }

    public final void LIZLLL(Fragment f, String nodeName) {
        Intrinsics.checkNotNullParameter(nodeName, "nodeName");
        Intrinsics.checkNotNullParameter(f, "f");
        C2209401BSl c2209401BSlLIZIZ = this.LIZIZ.LIZIZ(nodeName);
        if (c2209401BSlLIZIZ == null) {
            return;
        }
        c2209401BSlLIZIZ.LJI = new WeakReference<>(f);
    }

    public final void LJ(String nodeName, InterfaceC2209461BSr switcher) {
        Intrinsics.checkNotNullParameter(nodeName, "nodeName");
        Intrinsics.checkNotNullParameter(switcher, "switcher");
        C2209401BSl c2209401BSlLIZIZ = this.LIZIZ.LIZIZ(nodeName);
        if (c2209401BSlLIZIZ == null) {
            return;
        }
        c2209401BSlLIZIZ.LJIIIIZZ = new WeakReference<>(switcher);
    }

    public C2209381BSj(RouteManager routeManager, C2209421BSn innerNodeManager, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(routeManager, "routeManager");
        Intrinsics.checkNotNullParameter(innerNodeManager, "innerNodeManager");
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = routeManager;
        this.LIZIZ = innerNodeManager;
        activity.getSupportFragmentManager().registerFragmentLifecycleCallbacks(new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.1BSm
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentPreCreated(FragmentManager fm, Fragment f, Bundle bundle) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                super.onFragmentPreCreated(fm, f, bundle);
                if (f instanceof InterfaceC1853410yDo) {
                    InterfaceC1853410yDo interfaceC1853410yDo = (InterfaceC1853410yDo) f;
                    this.a.LIZLLL(f, interfaceC1853410yDo.getTetrisPageName());
                    C2209381BSj c2209381BSj = this.a;
                    String nodeName = interfaceC1853410yDo.getTetrisPageName();
                    c2209381BSj.getClass();
                    Intrinsics.checkNotNullParameter(nodeName, "nodeName");
                    C2209401BSl c2209401BSlLIZIZ = c2209381BSj.LIZIZ.LIZIZ(nodeName);
                    if (c2209401BSlLIZIZ != null) {
                        c2209401BSlLIZIZ.LJII = new WeakReference<>(interfaceC1853410yDo);
                    }
                }
            }
        }, true);
    }

    public final boolean LIZIZ(int i, String parent, String name, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(name, "name");
        C2209401BSl c2209401BSlLIZIZ = this.LIZIZ.LIZIZ(parent);
        if (c2209401BSlLIZIZ == null) {
            return false;
        }
        if (i == -1) {
            i = ((ArrayList) c2209401BSlLIZIZ.LJ).size();
        }
        C2209401BSl c2209401BSl = new C2209401BSl(name, i, z);
        ((ArrayList) c2209401BSlLIZIZ.LJ).add(c2209401BSl);
        c2209401BSl.LIZLLL = c2209401BSlLIZIZ;
        if (z2) {
            c2209401BSlLIZIZ.LJFF = c2209401BSl;
            return true;
        }
        return true;
    }
}
