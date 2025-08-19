package X;

import android.app.Activity;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeConfig;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel;
import com.ss.android.ugc.aweme.poi.bean.DetailEnterPage;
import com.ss.android.ugc.aweme.trade.goods.container.api.PreloadScene;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.16Pi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public interface InterfaceC20811916Pi {
    void LIZ();

    C16P6 LIZIZ();

    List<String> LIZJ();

    void LIZLLL(Activity activity, String str, DetailEnterPage detailEnterPage);

    void LJ(Activity activity);

    IPoiLynxKitDelegate LJFF(InterfaceC1918100zu9 interfaceC1918100zu9, CubeInternalSchemaModel cubeInternalSchemaModel, Function1<? super CubeConfig, Unit> function1);

    void LJI(PreloadScene preloadScene, InterfaceC1918100zu9 interfaceC1918100zu9);

    IPoiLynxKitDelegate LJII(InterfaceC1918100zu9 interfaceC1918100zu9, CubeInternalSchemaModel cubeInternalSchemaModel, Function1<? super CubeConfig, Unit> function1);

    boolean LJJIJIIJI(String str);

    void LJJIZ(String str, Map<String, ? extends Object> map);
}
