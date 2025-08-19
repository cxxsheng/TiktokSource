package com.bytedance.android.live.core.tetris.layer.core.tetris;

import android.view.ViewGroup;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor;
import com.bytedance.android.live.core.tetris.layer.core.element.Element;
import com.bytedance.android.live.core.tetris.template.config.IElementConfig;
import com.bytedance.ies.sdk.widgets.Widget;
import java.util.Map;

/* loaded from: classes34.dex */
public interface IDSLTetrisProvider extends IDSLContainerProvider {

    public static final class DefaultImpls {
    }

    Element<?> attachDescriptor(Descriptor<LayerContext> descriptor, ViewGroup viewGroup);

    Element<?> attachElement(IElementConfig<LayerContext> iElementConfig, ViewGroup viewGroup);

    Map<String, String> getTetrisExtraInfo();

    void loadWidget(Class<? extends Widget> cls, ViewGroup viewGroup, boolean z, Object[] objArr, boolean z2);

    /* renamed from: com.bytedance.android.live.core.tetris.layer.core.tetris.IDSLTetrisProvider$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static /* synthetic */ void loadWidget$default(IDSLTetrisProvider iDSLTetrisProvider, Class cls, ViewGroup viewGroup, boolean z, Object[] objArr, boolean z2, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    z = true;
                }
                if ((i & 8) != 0) {
                    objArr = null;
                }
                if ((i & 16) != 0) {
                    z2 = false;
                }
                iDSLTetrisProvider.loadWidget(cls, viewGroup, z, objArr, z2);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadWidget");
        }
    }
}
