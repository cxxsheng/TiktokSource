package X;

import com.ss.android.ugc.aweme.album.TarotProcessorScene;
import com.ss.android.ugc.aweme.album.importpipeline.core.v2.TarotPipelineProcessor;
import com.ss.android.ugc.aweme.album.importpipeline.core.v2.TarotProcessorState;
import com.ss.android.ugc.aweme.album.importpipeline.processors.BarrierProcessor;
import com.ss.android.ugc.aweme.album.importpipeline.processors.BarrierType;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Eic, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C376430Eic<T> {
    public final List<InterfaceC376390EiY<T>> LIZ = new ArrayList();
    public final C376420Eib LIZIZ = new TarotPipelineProcessor<T>() { // from class: X.0Eib
        public final TarotProcessorState LIZJ = TarotProcessorState.FINISH;

        @Override // X.InterfaceC376410Eia
        public final TarotProcessorScene LIZ() {
            return TarotProcessorScene.HolderProcessorScene;
        }

        @Override // X.InterfaceC376410Eia
        public final TarotProcessorState getState() {
            return this.LIZJ;
        }
    };
    public final Map<BarrierType, List<BarrierProcessor<T>>> LIZJ = new LinkedHashMap();

    public final void LIZ(TarotPipelineProcessor<T> processor) {
        C376420Eib c376420Eib;
        Intrinsics.checkNotNullParameter(processor, "processor");
        int priority = processor.LIZ().getPriority();
        C376420Eib c376420Eib2 = this.LIZIZ;
        TarotPipelineProcessor<T> tarotPipelineProcessor = c376420Eib2.LIZ;
        while (true) {
            c376420Eib = c376420Eib2;
            c376420Eib2 = tarotPipelineProcessor;
            if (tarotPipelineProcessor == null || tarotPipelineProcessor.LIZ().getPriority() <= priority) {
                break;
            } else {
                tarotPipelineProcessor = tarotPipelineProcessor.LIZ;
            }
        }
        c376420Eib.LIZ = processor;
        processor.LIZ = tarotPipelineProcessor;
    }
}
