package X;

import com.bytedance.android.live.core.tetris.componentx.layout.LayerType;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.delegate.LayerDelegate;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import java.util.Set;

/* renamed from: X.06Kx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public interface InterfaceC1633206Kx {
    void LJLJI(Descriptor<LayerContext> descriptor);

    Element<?> Wg(ElementType elementType);

    Set<Descriptor<LayerContext>> getDescriptorSet();

    LayerDelegate<? extends InterfaceC1633206Kx, ? extends LayerContext> getLayerDelegate();

    LayerIndex getLayerIndex();

    LayerType getLayerTypeV2();
}
