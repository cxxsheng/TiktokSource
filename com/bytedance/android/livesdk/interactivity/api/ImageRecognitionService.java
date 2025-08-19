package com.bytedance.android.livesdk.interactivity.api;

import X.AbstractC1410990miE;
import X.C06FY;
import X.C1567205y7;
import X.C1624480sGZ;
import X.C1624490sGa;
import X.C1624500sGb;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.ElementType;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.core.widget.layer.MiddlewareBaseLayerContext;
import com.bytedance.android.livesdk.interactivity.imagerecognition.ImageRecognitionServiceWidget;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionEntry;
import com.bytedance.ies.sdk.widgets.Widget;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class ImageRecognitionService implements IImageRecognitionService {
    @Override // com.bytedance.android.livesdk.interactivity.api.IImageRecognitionService
    public AbstractC1410990miE<C1624500sGb, Object> createImageRecognitionMethod() {
        return new C1624490sGa();
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IImageRecognitionService
    public LayerDescriptor<C1567205y7> getServiceWidgetDescriptor() {
        return new C06FY<C1567205y7>() { // from class: X.06XG
            @Override // X.C06LK
            public final Class<? extends Widget> LIZIZ() {
                return ImageRecognitionServiceWidget.class;
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final ElementType LJIILLIIL(LayerContext layerContext) {
                MiddlewareBaseLayerContext layerContext2 = (MiddlewareBaseLayerContext) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                return layerContext2.getElementList().getImageRecognition();
            }

            @Override // com.bytedance.android.live.core.tetris.layer.core.descriptor.Descriptor
            public final boolean LJIILL(LayerContext layerContext) {
                C1567205y7 layerContext2 = (C1567205y7) layerContext;
                Intrinsics.checkNotNullParameter(layerContext2, "layerContext");
                if (C1624610sGm.LIZJ().LIZ() && C1618306Fe.LJIIJ(layerContext2)) {
                    return true;
                }
                return false;
            }
        };
    }

    @Override // com.bytedance.android.livesdk.interactivity.api.IImageRecognitionService
    public void recognize(int i, ImageRecognitionEntry entry, String str) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        RxBus.LIZJ().LIZ(new C1624480sGZ(i, entry, str));
    }
}
