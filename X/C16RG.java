package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.locallife.cube.api.config.CubeConfig;
import com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.locallife.dito.core.DitoFragment;
import com.bytedance.locallife.dito.data.LayoutTypology;
import com.bytedance.locallife.pdp.container.view.lynx.LynxLoadDispatcher;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* renamed from: X.16RG, reason: invalid class name */
/* loaded from: classes38.dex */
public interface C16RG extends LifecycleOwner {
    long Ca();

    C16TP E5();

    IPoiLynxKitDelegate EK(CubeInternalSchemaModel cubeInternalSchemaModel, Function1<? super CubeConfig, Unit> function1);

    Integer L6();

    LayoutTypology P5();

    IPoiLynxKitDelegate PO(CubeInternalSchemaModel cubeInternalSchemaModel, Function1<? super CubeConfig, Unit> function1);

    Map<String, Object> Qc();

    C16RK Se();

    C16MD X2();

    void ag(String str);

    IPoiLynxKitDelegate g9(String str);

    DitoFragment getFragment();

    String getTraceSessionId();

    String i7();

    InterfaceC1914290zo0 ih();

    boolean l9(String str);

    boolean mc();

    C1910780ziL ni(String str);

    RecyclerView rc();

    boolean ud(String str);

    LynxLoadDispatcher w7();

    C16TP yd();

    C16PX z4();
}
