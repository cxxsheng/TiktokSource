package X;

import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.067k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C15981067k {
    public final LayerContext LIZ;
    public final List<ElementType> LIZIZ;
    public final AbstractC1555705wG<LayerContext> LIZJ;
    public final String LIZLLL;

    public C15981067k(C069J config) {
        List<ElementType> listLIZ;
        Intrinsics.checkNotNullParameter(config, "config");
        LayerContext layerContext = config.LIZIZ;
        this.LIZ = layerContext;
        AbstractC15943065y<LayerContext> abstractC15943065y = config.LJI.LIZIZ.LJ;
        this.LIZIZ = (abstractC15943065y == null || (listLIZ = abstractC15943065y.LIZ(layerContext)) == null) ? CollectionsKt__CollectionsKt.emptyList() : listLIZ;
        this.LIZJ = config.LJI.LIZIZ.LJFF;
        this.LIZLLL = "WhiteAndBlackListFilter";
    }

    public final boolean LIZ(LayerDescriptor<LayerContext> descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        ElementType elementTypeLJIILLIIL = descriptor.LJIILLIIL(this.LIZ);
        if ((!this.LIZIZ.isEmpty()) && !this.LIZIZ.contains(elementTypeLJIILLIIL)) {
            return true;
        }
        AbstractC1555705wG<LayerContext> abstractC1555705wG = this.LIZJ;
        if (abstractC1555705wG != null && abstractC1555705wG.LIZ(elementTypeLJIILLIIL, this.LIZ)) {
            return true;
        }
        return false;
    }
}
