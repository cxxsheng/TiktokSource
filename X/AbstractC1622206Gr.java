package X;

import X.InterfaceC16002068f;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06Gr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public abstract class AbstractC1622206Gr<T extends InterfaceC16002068f> {
    public LayerContext LIZ;

    public abstract Element<?> LIZ(T t2);

    public final LayerContext LIZIZ() {
        LayerContext layerContext = this.LIZ;
        if (layerContext != null) {
            return layerContext;
        }
        Intrinsics.throwUninitializedPropertyAccessException("layerContext");
        return null;
    }
}
