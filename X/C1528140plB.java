package X;

import com.bytedance.android.anniex.web.AnnieXWebKit;
import com.bytedance.android.anniex.web.model.AnnieXWebModel;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* renamed from: X.0plB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1528140plB extends AbstractC1528200plH {
    public final MutableStateFlow<SchemaModelUnion> LIZIZ;
    public final StateFlow<SchemaModelUnion> LIZJ;
    public final MutableStateFlow<AnnieXWebModel> LIZLLL;
    public final StateFlow LJ;
    public final MutableStateFlow<AnnieXWebKit> LJFF;
    public final StateFlow LJI;

    public C1528140plB() {
        MutableStateFlow<SchemaModelUnion> MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this.LIZIZ = MutableStateFlow;
        this.LIZJ = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow<AnnieXWebModel> MutableStateFlow2 = StateFlowKt.MutableStateFlow(null);
        this.LIZLLL = MutableStateFlow2;
        this.LJ = FlowKt.asStateFlow(MutableStateFlow2);
        MutableStateFlow<AnnieXWebKit> MutableStateFlow3 = StateFlowKt.MutableStateFlow(null);
        this.LJFF = MutableStateFlow3;
        this.LJI = FlowKt.asStateFlow(MutableStateFlow3);
    }
}
