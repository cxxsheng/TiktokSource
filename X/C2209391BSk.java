package X;

import androidx.fragment.app.Fragment;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BSk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2209391BSk {
    public final C2209421BSn LIZ;

    public C2209391BSk(C2209421BSn innerNodeManager) {
        Intrinsics.checkNotNullParameter(innerNodeManager, "innerNodeManager");
        this.LIZ = innerNodeManager;
    }

    public final String LJI(int i) {
        C2209401BSl c2209401BSlLIZ = this.LIZ.LIZ(i, "page_root");
        if (c2209401BSlLIZ == null) {
            return null;
        }
        return c2209401BSlLIZ.LIZ;
    }

    public final Integer LIZIZ(String parent) {
        C2209401BSl c2209401BSl;
        Intrinsics.checkNotNullParameter(parent, "parent");
        C2209421BSn c2209421BSn = this.LIZ;
        c2209421BSn.getClass();
        C2209401BSl c2209401BSlLIZIZ = c2209421BSn.LIZIZ(parent);
        if (c2209401BSlLIZIZ == null || (c2209401BSl = c2209401BSlLIZIZ.LJFF) == null) {
            return null;
        }
        return Integer.valueOf(c2209401BSl.LIZIZ);
    }

    public final String LIZJ(String parent) {
        C2209401BSl c2209401BSl;
        Intrinsics.checkNotNullParameter(parent, "parent");
        C2209421BSn c2209421BSn = this.LIZ;
        c2209421BSn.getClass();
        C2209401BSl c2209401BSlLIZIZ = c2209421BSn.LIZIZ(parent);
        if (c2209401BSlLIZIZ == null || (c2209401BSl = c2209401BSlLIZIZ.LJFF) == null) {
            return null;
        }
        return c2209401BSl.LIZ;
    }

    public final Integer LJFF(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        C2209401BSl c2209401BSlLIZIZ = this.LIZ.LIZIZ(name);
        if (c2209401BSlLIZIZ == null) {
            return null;
        }
        return Integer.valueOf(c2209401BSlLIZIZ.LIZIZ);
    }

    public final Fragment LIZ(String parent) {
        C2209401BSl c2209401BSl;
        InterfaceC1853410yDo interfaceC1853410yDo;
        Fragment fragmentByName;
        Intrinsics.checkNotNullParameter(parent, "parent");
        C2209401BSl c2209401BSlLIZIZ = this.LIZ.LIZIZ(parent);
        if (c2209401BSlLIZIZ == null) {
            return null;
        }
        C2209421BSn c2209421BSn = this.LIZ;
        c2209421BSn.getClass();
        C2209401BSl c2209401BSlLIZIZ2 = c2209421BSn.LIZIZ(parent);
        if (c2209401BSlLIZIZ2 == null || (c2209401BSl = c2209401BSlLIZIZ2.LJFF) == null) {
            return null;
        }
        WeakReference<InterfaceC1853410yDo> weakReference = c2209401BSlLIZIZ.LJII;
        if (weakReference != null && (interfaceC1853410yDo = weakReference.get()) != null && (fragmentByName = interfaceC1853410yDo.getFragmentByName(c2209401BSl.LIZ)) != null) {
            return fragmentByName;
        }
        WeakReference<Fragment> weakReference2 = c2209401BSl.LJI;
        if (weakReference2 == null) {
            return null;
        }
        return weakReference2.get();
    }

    public final Fragment LIZLLL(String parent) {
        C2209401BSl c2209401BSl;
        InterfaceC1853410yDo interfaceC1853410yDo;
        Fragment fragmentByName;
        Intrinsics.checkNotNullParameter(parent, "parent");
        C2209401BSl c2209401BSlLIZIZ = this.LIZ.LIZIZ(parent);
        if (c2209401BSlLIZIZ == null) {
            return null;
        }
        C2209421BSn c2209421BSn = this.LIZ;
        c2209421BSn.getClass();
        C2209401BSl c2209401BSlLIZIZ2 = c2209421BSn.LIZIZ(parent);
        if (c2209401BSlLIZIZ2 == null || (c2209401BSl = c2209401BSlLIZIZ2.LJIIIZ) == null) {
            return null;
        }
        WeakReference<InterfaceC1853410yDo> weakReference = c2209401BSlLIZIZ.LJII;
        if (weakReference != null && (interfaceC1853410yDo = weakReference.get()) != null && (fragmentByName = interfaceC1853410yDo.getFragmentByName(c2209401BSl.LIZ)) != null) {
            return fragmentByName;
        }
        WeakReference<Fragment> weakReference2 = c2209401BSl.LJI;
        if (weakReference2 == null) {
            return null;
        }
        return weakReference2.get();
    }

    public final Fragment LJ(int i, String parent) {
        C2209401BSl c2209401BSlLIZ;
        InterfaceC1853410yDo interfaceC1853410yDo;
        Fragment fragmentByName;
        Intrinsics.checkNotNullParameter(parent, "parent");
        C2209401BSl c2209401BSlLIZIZ = this.LIZ.LIZIZ(parent);
        if (c2209401BSlLIZIZ == null || (c2209401BSlLIZ = this.LIZ.LIZ(i, parent)) == null) {
            return null;
        }
        WeakReference<InterfaceC1853410yDo> weakReference = c2209401BSlLIZIZ.LJII;
        if (weakReference != null && (interfaceC1853410yDo = weakReference.get()) != null && (fragmentByName = interfaceC1853410yDo.getFragmentByName(c2209401BSlLIZ.LIZ)) != null) {
            return fragmentByName;
        }
        WeakReference<Fragment> weakReference2 = c2209401BSlLIZ.LJI;
        if (weakReference2 == null) {
            return null;
        }
        return weakReference2.get();
    }
}
