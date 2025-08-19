package X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.locallife.dito.core.AbsDitoPlugin;
import com.ss.android.ugc.aweme.poi.ui.PoiLoadingMode;
import com.ss.android.ugc.aweme.poi.ui.PoiLoadingShowStyle;
import com.ss.android.ugc.aweme.poi.ui.PoiSkinMode;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* renamed from: X.0zsM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public interface InterfaceC1916990zsM {
    void LIZ(View view);

    C2263108n4 LIZIZ(Context context, PoiLoadingMode poiLoadingMode, PoiSkinMode poiSkinMode);

    boolean LIZJ(View view);

    PoiLoadingShowStyle LIZLLL(View view);

    void LJ(View view);

    void LJFF(HashMap map, Activity activity, C2321541FnJ c2321541FnJ);

    String LJI(String str);

    boolean LJII(int i, Object obj, String str);

    void LJIIIIZZ(Activity activity, HashMap map);

    Map<String, C1906260zb3> LJIIIZ();

    void LJIIJ(String str, String str2, Function2<? super String, ? super String, Unit> function2);

    void LJIIJJI(C1909230zfq c1909230zfq, String str);

    void LJIIL();

    boolean LJIILIIL(View view);

    String LJIILJJIL();

    void LJIILL(C2321541FnJ c2321541FnJ);

    List<AbsDitoPlugin> LJIILLIIL(Boolean bool, Integer num);

    void LJIIZILJ(String str);

    String appendCacheUniqueKey(CubeInternalSchemaModel cubeInternalSchemaModel, Uri uri);

    Uri interceptSchema(Uri uri);
}
