package X;

import android.app.Activity;
import com.bytedance.locallife.cube.api.config.CubeConfig;
import com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.locallife.pdp.container.api.PreloadScene;
import com.ss.android.ugc.aweme.poi.bean.DetailEnterPage;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.16Ph, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public interface InterfaceC20811816Ph {
    void LIZ();

    C16P5 LIZIZ();

    List<String> LIZJ();

    void LIZLLL(Activity activity, String str, DetailEnterPage detailEnterPage);

    void LJ(Activity activity);

    IPoiLynxKitDelegate LJFF(InterfaceC1916910zsE interfaceC1916910zsE, CubeInternalSchemaModel cubeInternalSchemaModel, Function1<? super CubeConfig, Unit> function1);

    void LJI(PreloadScene preloadScene, InterfaceC1916910zsE interfaceC1916910zsE);

    IPoiLynxKitDelegate LJII(InterfaceC1916910zsE interfaceC1916910zsE, CubeInternalSchemaModel cubeInternalSchemaModel, Function1<? super CubeConfig, Unit> function1);

    boolean LJJIJIIJI(String str);

    void LJJIZ(String str, Map<String, ? extends Object> map);
}
