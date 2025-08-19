package X;

import com.lynx.tasm.base.TraceEvent;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchLifeIntermediateDecodeExperiment;
import com.ss.android.ugc.aweme.search.intermediate.PoiLifeSearchIntermediateLynxHelper;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.tasks.ThreadType;
import com.ss.android.ugc.aweme.search.tasks.When;
import com.ss.android.ugc.aweme.search.utils.DynamicTool;
import kotlin.Unit;

/* renamed from: X.0gPS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1168710gPS extends AbstractC1169740gR7<Unit> {
    public SearchEnterParam e;

    @Override // X.InterfaceCallableC1169830gRG
    public final String id() {
        return "SearchTransferBootTask";
    }

    @Override // X.InterfaceCallableC1169830gRG
    public final When LIZIZ() {
        return When.SEARCH_PAGE_LAUNCH_BUTTON_CLICK;
    }

    @Override // X.InterfaceCallableC1169830gRG
    public final ThreadType thread() {
        return ThreadType.BACKGROUND;
    }

    @Override // X.AbstractC1169740gR7
    public final Unit LJFF() {
        if (DynamicTool.LIZIZ()) {
            TraceEvent.beginSection(0L, "qqq#searchBootDecodeTask");
        }
        try {
            C896070Yyo c896070YyoLJFF = C1168060gOP.LIZIZ(this.e).LJFF();
            if (!c896070YyoLJFF.LIZ || !c896070YyoLJFF.LJ) {
                if (C1168140gOX.LJIIJJI(this.e)) {
                    C1193220h2z.LIZ.LIZ();
                } else if (((Boolean) SearchLifeIntermediateDecodeExperiment.LIZ.getValue()).booleanValue() && C1168140gOX.LJIILJJIL(this.e)) {
                    PoiLifeSearchIntermediateLynxHelper.LIZ.LIZ();
                }
            }
            return Unit.INSTANCE;
        } finally {
            if (DynamicTool.LIZIZ()) {
                TraceEvent.endSection(0L, "qqq#searchBootDecodeTask");
            }
        }
    }
}
