package X;

import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.aweme.cube.Cube;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeCacheKey;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeConfig;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeGlobalListener;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0cSJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1016720cSJ extends Fragment implements InterfaceC1913270zmM, SceneInterface {
    public CubeConfig c;
    public IPoiLynxKitDelegate d;
    public Map<String, ? extends Object> e;

    @Override // X.InterfaceC1913270zmM
    public final void LLJJL() {
    }

    @Override // X.InterfaceC1913270zmM
    public final void Z0() {
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/ies/ugc/aweme/dito/DitoPageLynxFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "DitoPageLynxFragment";
    }

    public C1016720cSJ() {
        ConcurrentHashSet<ICubeGlobalListener> concurrentHashSet = Cube.LIZ;
        new CubeCacheKey("DitoPageLynxFragment", SystemClock.elapsedRealtimeNanos(), UUID.randomUUID());
        this.e = MapsKt__MapsKt.emptyMap();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        ConcurrentHashSet<ICubeGlobalListener> concurrentHashSet = Cube.LIZ;
        Cube.LJIIL(this.d);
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
        Map<String, ? extends Object> linkedHashMap = (Map) GsonProtectorUtils.fromJson(new Gson(), string, new TypeToken<Map<String, ? extends Object>>() { // from class: X.01Ss
        }.getType());
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        this.e = linkedHashMap;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            int i = C1918040zu3.LIZ;
            CubeConfig cubeConfigLIZ = C1918040zu3.LIZ(activity, "DitoPageLynxFragment");
            this.c = cubeConfigLIZ;
            this.d = Cube.LIZLLL(cubeConfigLIZ, null, System.currentTimeMillis());
        }
        Object obj = this.e.get("url");
        if (obj != null && (string2 = obj.toString()) != null && !StringsKt__StringsKt.isBlank(string2)) {
            C1GFB c1gfb = C1GFB.LIZ;
            long jCurrentTimeMillis = System.currentTimeMillis();
            c1gfb.getClass();
            cubeInternalSchemaModelLIZLLL = C1GFB.LIZLLL(jCurrentTimeMillis, string2);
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
