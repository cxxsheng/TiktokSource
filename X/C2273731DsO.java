package X;

import X.InterfaceC2273751DsQ;
import android.app.Activity;
import android.os.Bundle;
import android.view.ViewGroup;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.bytedance.scene.SceneLifecycleManager;
import com.ss.android.ugc.aweme.adaptation.singlecreation.root.SCSceneStateSaveStrategy;

/* renamed from: X.1DsO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2273731DsO<T extends Scene & InterfaceC2273751DsQ> implements InterfaceC2273721DsN {
    public final int LIZ;
    public final InterfaceC1228600hy3 LIZIZ;
    public final T LIZJ;
    public final InterfaceC2273601DsB LIZLLL;
    public final boolean LJ;
    public final SceneLifecycleManager<T> LJFF;
    public final InterfaceC2273741DsP LJI;

    public final void LIZIZ(Bundle bundle) {
        if (this.LJ) {
            bundle.putString("SCENE", this.LIZJ.getClass().getName());
            SceneLifecycleManager<T> sceneLifecycleManager = this.LJFF;
            sceneLifecycleManager.getClass();
            if (sceneLifecycleManager.LIZIZ != SceneLifecycleManager.SceneLifecycleManagerState.NONE) {
                if (sceneLifecycleManager.LIZJ) {
                    if (sceneLifecycleManager.LIZLLL != null) {
                        Bundle bundle2 = new Bundle();
                        sceneLifecycleManager.LIZ.dispatchSaveInstanceState(bundle2);
                        bundle2.putBoolean("SceneLifecycleManager_onSaveInstanceState_TAG", true);
                        sceneLifecycleManager.LIZLLL.LIZ(bundle, bundle2);
                    } else {
                        sceneLifecycleManager.LIZ.dispatchSaveInstanceState(bundle);
                        bundle.putBoolean("SceneLifecycleManager_onSaveInstanceState_TAG", true);
                    }
                    sceneLifecycleManager.LJ = true;
                    return;
                }
                throw new IllegalArgumentException("cant invoke onSaveInstanceState when not support restore");
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invoke onActivityCreated() first, current state ");
            sb.append(sceneLifecycleManager.LIZIZ.toString());
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
    }

    public final void LIZ(Activity activity, Bundle bundle) {
        Bundle bundle2 = bundle;
        ViewGroup viewGroup = (ViewGroup) this.LIZIZ.LIZ(this.LIZ);
        SceneLifecycleManager<T> sceneLifecycleManager = this.LJFF;
        T t2 = this.LIZJ;
        InterfaceC2273601DsB interfaceC2273601DsB = this.LIZLLL;
        InterfaceC2273741DsP interfaceC2273741DsP = this.LJI;
        boolean z = this.LJ;
        if (!z) {
            bundle2 = null;
        }
        sceneLifecycleManager.LIZ(activity, viewGroup, t2, interfaceC2273601DsB, interfaceC2273741DsP, z, bundle2);
    }

    public C2273731DsO(int i, C1228590hy2 c1228590hy2, Scene scene, FragmentC2273551Ds6 fragmentC2273551Ds6, boolean z) {
        this(i, c1228590hy2, scene, fragmentC2273551Ds6, null, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2273731DsO(int i, InterfaceC1228600hy3 interfaceC1228600hy3, Scene scene, InterfaceC2273601DsB interfaceC2273601DsB, SCSceneStateSaveStrategy sCSceneStateSaveStrategy, boolean z) {
        this.LJFF = new SceneLifecycleManager<>();
        this.LIZ = i;
        this.LIZIZ = interfaceC1228600hy3;
        this.LIZJ = scene;
        this.LIZLLL = interfaceC2273601DsB;
        this.LJI = sCSceneStateSaveStrategy;
        this.LJ = z;
    }
}
