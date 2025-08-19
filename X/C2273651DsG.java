package X;

import android.app.Activity;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.scene.Scene;
import com.bytedance.scene.navigation.NavigationScene;
import com.bytedance.scene.utlity.SceneInstanceUtility;

/* renamed from: X.1DsG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2273651DsG {
    public static C2273761DsR LIZ(Activity activity, Class<? extends Scene> cls) {
        return new C2273761DsR(activity, cls);
    }

    public static InterfaceC703110RbG LIZIZ(Activity activity, int i, C2274671Dtu c2274671Dtu, InterfaceC709770Rm0 interfaceC709770Rm0, boolean z, String str, boolean z2) {
        FragmentC2273551Ds6 fragmentC2273551Ds6LIZ;
        C20342614c1.LIZ();
        if (str != null) {
            C13KM.LIZ(activity, str);
            final NavigationScene navigationScene = (NavigationScene) SceneInstanceUtility.LIZ(NavigationScene.class, c2274671Dtu.LIZ());
            navigationScene.setSeparateCreateFromCreateView(false);
            if (!C2273811DsW.LJ(activity)) {
                return new InterfaceC703110RbG(navigationScene) { // from class: X.1DsK
                    public final NavigationScene LIZ;

                    @Override // X.InterfaceC703110RbG
                    public final void LIZ() {
                    }

                    @Override // X.InterfaceC703110RbG
                    public final boolean onBackPressed() {
                        return false;
                    }

                    @Override // X.InterfaceC703110RbG
                    public final NavigationScene LJJIJ() {
                        return this.LIZ;
                    }

                    {
                        this.LIZ = navigationScene;
                    }
                };
            }
            navigationScene.b = interfaceC709770Rm0;
            FragmentManager fragmentManager = activity.getFragmentManager();
            FragmentC2273631DsE fragmentC2273631DsE = (FragmentC2273631DsE) fragmentManager.findFragmentByTag(str);
            if (fragmentC2273631DsE != null && !z) {
                FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
                fragmentTransactionBeginTransaction.remove(fragmentC2273631DsE);
                C2273811DsW.LIZ(fragmentManager, fragmentTransactionBeginTransaction, z2);
                fragmentC2273631DsE = null;
            }
            C1228590hy2 c1228590hy2 = new C1228590hy2(activity);
            if (fragmentC2273631DsE != null) {
                fragmentC2273551Ds6LIZ = FragmentC2273551Ds6.LIZ(activity, str, false, z2);
                fragmentC2273631DsE.b = new C2273731DsO(i, c1228590hy2, navigationScene, fragmentC2273551Ds6LIZ, z);
            } else {
                fragmentC2273631DsE = new FragmentC2273631DsE();
                FragmentTransaction fragmentTransactionBeginTransaction2 = fragmentManager.beginTransaction();
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$FragmentLancet_add(fragmentTransactionBeginTransaction2, i, fragmentC2273631DsE, str);
                navigationScene = navigationScene;
                fragmentC2273551Ds6LIZ = FragmentC2273551Ds6.LIZ(activity, str, !z, z2);
                fragmentC2273631DsE.b = new C2273731DsO(i, c1228590hy2, navigationScene, fragmentC2273551Ds6LIZ, z);
                C2273811DsW.LIZ(fragmentManager, fragmentTransactionBeginTransaction2, z2);
            }
            return new C2273641DsF(activity, navigationScene, fragmentC2273631DsE, fragmentC2273551Ds6LIZ, z2);
        }
        throw new IllegalArgumentException("tag cant be null");
    }
}
