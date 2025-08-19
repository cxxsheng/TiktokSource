package X;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.scene.Scene;
import com.bytedance.scene.navigation.NavigationScene;

/* renamed from: X.1Dtu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2274671Dtu {
    public final String LIZ;
    public final Bundle LIZIZ;
    public boolean LIZJ = true;
    public boolean LIZLLL = true;
    public int LJ;
    public boolean LJFF;
    public boolean LJI;
    public float LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public boolean LJIILJJIL;

    public final Bundle LIZ() {
        if (!TextUtils.isEmpty(this.LIZ)) {
            Bundle bundle = new Bundle();
            bundle.putString("extra_rootScene", this.LIZ);
            bundle.putBundle("extra_rootScene_arguments", this.LIZIZ);
            bundle.putBoolean("extra_drawWindowBackground", this.LIZJ);
            bundle.putBoolean("extra_fixSceneBackground_enabled", this.LIZLLL);
            bundle.putInt("extra_sceneBackground", this.LJ);
            bundle.putBoolean("extra_onlyRestoreVisibleScene", this.LJFF);
            bundle.putBoolean("extra_usePostInLifecycle", this.LJI);
            bundle.putFloat("extra_autoRecycleInvisibleScenesThreshold", this.LJII);
            bundle.putBoolean("extra_useActivityContextAndLayoutInflater", this.LJIIIIZZ);
            bundle.putBoolean("extra_lazyLoadNavigationSceneUnnecessaryView", this.LJIIIZ);
            bundle.putBoolean("extra_mergeNavigationSceneView", this.LJIIJ);
            bundle.putBoolean("extra_useWindowFocusChangedDispatch", this.LJIIJJI);
            bundle.putBoolean("extra_reduceColdStartCallStack", this.LJIIL);
            bundle.putBoolean("extra_optimizedViewLayer", this.LJIILIIL);
            bundle.putBoolean("extra_reuseOutsideView", this.LJIILJJIL);
            return bundle;
        }
        throw new IllegalArgumentException("call setRootScene first");
    }

    public C2274671Dtu(String str, Bundle bundle) {
        this.LIZ = str;
        this.LIZIZ = bundle;
    }

    public C2274671Dtu(Class<? extends Scene> cls, Bundle bundle) {
        if (!cls.isAssignableFrom(NavigationScene.class)) {
            this.LIZ = cls.getName();
            this.LIZIZ = bundle;
            return;
        }
        throw new IllegalArgumentException("cant use NavigationScene as root scene");
    }
}
