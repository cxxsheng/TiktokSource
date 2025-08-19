package X;

import com.bytedance.android.live.core.tetris.layer.core.element.ElementBuilderMap;
import com.bytedance.android.live.core.tetris.layer.view.LayerConfig;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.069M, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C069M {
    public final /* synthetic */ List<C06LS> LIZ;
    public final /* synthetic */ LayerConfig LIZIZ;

    public final C1631206Kd LIZIZ() {
        return this.LIZIZ.LJFF();
    }

    public final ElementBuilderMap LIZ() {
        ElementBuilderMap elementBuilderMap = this.LIZIZ.LIZIZ;
        if (elementBuilderMap == null) {
            Intrinsics.throwUninitializedPropertyAccessException("elementBuilderMap");
            return null;
        }
        return elementBuilderMap;
    }

    public C069M(List<C06LS> list, LayerConfig layerConfig) {
        this.LIZ = list;
        this.LIZIZ = layerConfig;
    }
}
