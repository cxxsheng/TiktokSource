package com.bytedance.android.live.core.tetris.layer.view;

import X.AbstractC1555705wG;
import X.AbstractC15943065y;
import X.AbstractC16046069x;
import X.C066T;
import X.C067P;
import X.C068G;
import X.C1631206Kd;
import X.InterfaceC1566005xv;
import X.InterfaceC16039069q;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.element.ElementBuilderMap;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.core.tetris.template.delegate.ITemplateDelagateHolder;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LayerConfig {
    public InterfaceC1566005xv<LayerContext> LIZ;
    public ElementBuilderMap LIZIZ;
    public LayerContext LIZJ;
    public C1631206Kd LIZLLL;
    public AbstractC15943065y<LayerContext> LJ;
    public AbstractC1555705wG<LayerContext> LJFF;
    public ITemplateDelagateHolder LJII;
    public Map<LayerIndex, Integer> LJIIIIZZ;
    public ViewModelProvider LJIIIZ;
    public final Map<Class<InterfaceC16039069q<LayerContext>>, AbstractC16046069x<InterfaceC16039069q<LayerContext>, LayerContext>> LJI = new LinkedHashMap();
    public final C066T LJIIJ = new C068G() { // from class: X.066T
        @Override // X.C068G
        public final <T extends ViewModel> T getViewModel(Class<T> modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            ViewModelProvider viewModelProvider = this.a.LJIIIZ;
            if (viewModelProvider == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModelProvider");
                viewModelProvider = null;
            }
            return (T) viewModelProvider.get(modelClass);
        }
    };
    public final C067P LJIIJJI = new C067P();

    public final LayerContext LJ() {
        LayerContext layerContext = this.LIZJ;
        if (layerContext != null) {
            return layerContext;
        }
        Intrinsics.throwUninitializedPropertyAccessException("layerContext");
        return null;
    }

    public final C1631206Kd LJFF() {
        C1631206Kd c1631206Kd = this.LIZLLL;
        if (c1631206Kd != null) {
            return c1631206Kd;
        }
        Intrinsics.throwUninitializedPropertyAccessException("layerEventDispatcher");
        return null;
    }

    public final void LIZ(ElementBuilderMap map) {
        Intrinsics.checkNotNullParameter(map, "map");
        this.LIZIZ = map;
    }

    public final void LIZIZ(C1631206Kd layerEventDispatcher) {
        Intrinsics.checkNotNullParameter(layerEventDispatcher, "layerEventDispatcher");
        this.LIZLLL = layerEventDispatcher;
    }

    public final void LIZJ(LayerContext layerContext) {
        Intrinsics.checkNotNullParameter(layerContext, "layerContext");
        this.LIZJ = layerContext;
    }

    public final void LIZLLL(InterfaceC1566005xv config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
    }

    public final LayerConfig configTemplateDelagteHolder(ITemplateDelagateHolder iTemplateDelagateHolder) {
        this.LJII = this.LJII;
        return this;
    }
}
