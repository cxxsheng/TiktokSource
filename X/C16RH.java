package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeConfig;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.ies.ugc.aweme.dito.data.LayoutTypology;
import com.ss.android.ugc.aweme.trade.goods.container.view.lynx.LynxLoadDispatcher;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.16RH, reason: invalid class name */
/* loaded from: classes38.dex */
public interface C16RH extends LifecycleOwner {
    long Ca();

    C16TR E5();

    Integer L6();

    LayoutTypology P5();

    Map<String, Object> Qc();

    IPoiLynxKitDelegate R40(CubeInternalSchemaModel cubeInternalSchemaModel, Function1<? super CubeConfig, Unit> function1);

    C16RF Se();

    C20802816Lv X2();

    void ag(String str);

    IPoiLynxKitDelegate g9(String str);

    DitoFragment getFragment();

    String getTraceSessionId();

    String i7();

    C1180380giH ih();

    IPoiLynxKitDelegate kZ(CubeInternalSchemaModel cubeInternalSchemaModel, Function1<? super CubeConfig, Unit> function1);

    boolean l9(String str);

    boolean mc();

    C1910770ziK ni(String str);

    RecyclerView rc();

    boolean ud(String str);

    LynxLoadDispatcher w7();

    C16TR yd();

    C20811116Pa z4();
}
