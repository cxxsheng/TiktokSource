package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackSyntheticData;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TLu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C749590TLu {
    public final InterfaceC756950Tfu LIZ;

    public final void LIZ() {
        int originalWidthOnSurface;
        int originalHeightOnSurface;
        int i = 0;
        for (Object obj : this.LIZ.LJJIJLIJ()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            InfiniPackData data = ((InterfaceC741680SwN) obj).getData();
            boolean useCanvasSize = data.getSyntheticData().getUseCanvasSize();
            int exportSizeType = data.getSyntheticData().getExportSizeType();
            InfiniPackSyntheticData syntheticData = data.getSyntheticData();
            if (useCanvasSize) {
                originalWidthOnSurface = syntheticData.getCanvasWidthOnSurface();
            } else {
                originalWidthOnSurface = syntheticData.getOriginalWidthOnSurface();
            }
            InfiniPackSyntheticData syntheticData2 = data.getSyntheticData();
            if (useCanvasSize) {
                originalHeightOnSurface = syntheticData2.getCanvasHeightOnSurface();
            } else {
                originalHeightOnSurface = syntheticData2.getOriginalHeightOnSurface();
            }
            ToolsLogBusiness.InfiniFramework infiniFramework = ToolsLogBusiness.InfiniFramework.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[InfiniOutputSizeCheckTask:checkUseCanvas] Index[");
            sb.append(i);
            sb.append("] -> ");
            sb.append(exportSizeType);
            sb.append(' ');
            sb.append(useCanvasSize);
            sb.append(" [");
            sb.append(originalWidthOnSurface);
            sb.append(" x ");
            sb.append(originalHeightOnSurface);
            sb.append("] ");
            ToolsLogUtil.d(infiniFramework, StringBuilderCache.release(sb));
            i = i2;
        }
    }

    public C749590TLu(InterfaceC756950Tfu project) {
        Intrinsics.checkNotNullParameter(project, "project");
        this.LIZ = project;
    }
}
