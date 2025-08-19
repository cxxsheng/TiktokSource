package X;

import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.RenderSizeOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.maintrack.SeekAfterPrepareOperation;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.TrackModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tw3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C766960Tw3 implements InterfaceC762350Toc {
    public final TrackModel LIZ;
    public final Function1<BaseOperation, Unit> LIZIZ;

    @Override // X.InterfaceC762350Toc
    public final PreviewRenderInfo getPreviewInfo() {
        return this.LIZ.getPreviewRenderInfo();
    }

    @Override // X.InterfaceC762350Toc
    public final void LIZ(boolean z) {
        this.LIZIZ.invoke(new SeekAfterPrepareOperation(z, this.LIZ));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C766960Tw3(TrackModel mainTrackModel, Function1<? super BaseOperation, Unit> handleOperation) {
        Intrinsics.checkNotNullParameter(mainTrackModel, "mainTrackModel");
        Intrinsics.checkNotNullParameter(handleOperation, "handleOperation");
        this.LIZ = mainTrackModel;
        this.LIZIZ = handleOperation;
    }

    @Override // X.InterfaceC762350Toc
    public final void LIZIZ(PreviewRenderInfo renderInfo, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(renderInfo, "renderInfo");
        this.LIZIZ.invoke(new RenderSizeOperation(renderInfo, this.LIZ, z, z2));
    }
}
