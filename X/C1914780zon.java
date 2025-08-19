package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.locallife.cube.Cube;
import com.bytedance.locallife.cube.api.config.CubeConfig;
import com.bytedance.locallife.cube.api.config.CubeInitConfig;
import com.bytedance.locallife.cube.api.config.LynxInitConfig;
import com.bytedance.locallife.cube.api.config.LynxLoadConfig;
import com.bytedance.locallife.cube.api.i.ICubeGlobalListener;
import com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0zon, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1914780zon extends Fragment implements InterfaceC1913200zmF, SceneInterface {
    public CubeConfig c;
    public IPoiLynxKitDelegate d;
    public Map<String, ? extends Object> e = MapsKt__MapsKt.emptyMap();

    @Override // X.InterfaceC1913200zmF
    public final void LLJJL() {
    }

    @Override // X.InterfaceC1913200zmF
    public final void Z0() {
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/locallife/dito/common/DitoPageLynxFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "DitoPageLynxFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        C1276160jCl<ICubeGlobalListener> c1276160jCl = Cube.LIZ;
        Cube.LJIIJJI(this.d);
        CubeConfig cubeConfig = this.c;
        if (cubeConfig != null) {
            Cube.LJIIJ(cubeConfig);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String string;
        CubeInternalSchemaModel cubeInternalSchemaModelLIZLLL;
        String string2;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            string = arguments.getString("extra_params");
        } else {
            string = null;
        }
        Map<String, ? extends Object> linkedHashMap = (Map) GsonProtectorUtils.fromJson(new Gson(), string, new TypeToken<Map<String, ? extends Object>>() { // from class: X.01Sw
        }.getType());
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        this.e = linkedHashMap;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            CubeConfig cubeConfig = new CubeConfig(activity, "DitoPageLynxFragment", new CubeInitConfig(null, null), new LynxInitConfig(null, null, null, null, false, false, null, false, false, null, false, false, C1539820q41.LIZIZ(), 1073741824, 0, 0, null, true, LynxInitConfig.DEFAULT_THREAD_STRATEGY.id(), false, new LinkedHashMap(), false, true), new LynxLoadConfig(false, false, null, null, null, false, false));
            this.c = cubeConfig;
            this.d = Cube.LIZLLL(cubeConfig, null, System.currentTimeMillis());
        }
        Object obj = this.e.get("url");
        if (obj != null && (string2 = obj.toString()) != null && !StringsKt__StringsKt.isBlank(string2)) {
            C1GFA c1gfa = C1GFA.LIZ;
            long jCurrentTimeMillis = System.currentTimeMillis();
            c1gfa.getClass();
            cubeInternalSchemaModelLIZLLL = C1GFA.LIZLLL(jCurrentTimeMillis, string2);
        } else {
            cubeInternalSchemaModelLIZLLL = null;
        }
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.d;
        if (iPoiLynxKitDelegate != null) {
            IPoiLynxKitDelegate.DefaultImpls.load$default(iPoiLynxKitDelegate, cubeInternalSchemaModelLIZLLL, null, 2, null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.d;
        if (iPoiLynxKitDelegate != null) {
            return iPoiLynxKitDelegate.realView();
        }
        return null;
    }
}
