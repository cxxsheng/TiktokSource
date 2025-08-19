package X;

import com.bytedance.android.anniex.engine.AnnieXLynxEngine;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import java.util.Map;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* renamed from: X.0plC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1528150plC extends AbstractC1528200plH {
    public final MutableStateFlow<SchemaModelUnion> LIZIZ;
    public final StateFlow<SchemaModelUnion> LIZJ;
    public final MutableStateFlow<AnnieXLynxModel> LIZLLL;
    public final StateFlow LJ;
    public final MutableStateFlow<AnnieXLynxEngine> LJFF;
    public final StateFlow LJI;
    public final MutableSharedFlow<Map<String, Object>> LJII;
    public final SharedFlow<Map<String, Object>> LJIIIIZZ;

    public C1528150plC() {
        MutableStateFlow<SchemaModelUnion> MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this.LIZIZ = MutableStateFlow;
        this.LIZJ = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow<AnnieXLynxModel> MutableStateFlow2 = StateFlowKt.MutableStateFlow(null);
        this.LIZLLL = MutableStateFlow2;
        this.LJ = FlowKt.asStateFlow(MutableStateFlow2);
        MutableStateFlow<AnnieXLynxEngine> MutableStateFlow3 = StateFlowKt.MutableStateFlow(null);
        this.LJFF = MutableStateFlow3;
        this.LJI = FlowKt.asStateFlow(MutableStateFlow3);
        MutableSharedFlow<Map<String, Object>> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
        this.LJII = mutableSharedFlowMutableSharedFlow$default;
        this.LJIIIIZZ = FlowKt.asSharedFlow(mutableSharedFlowMutableSharedFlow$default);
    }
}
