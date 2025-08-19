package com.bytedance.android.livesdk.interactivity.api;

import X.AbstractC1410990miE;
import X.C1567205y7;
import X.C1624500sGb;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionEntry;

@ServiceLookup("com.bytedance.android.livesdk.interactivity.api.ImageRecognitionService")
/* loaded from: classes27.dex */
public interface IImageRecognitionService extends IService {
    AbstractC1410990miE<C1624500sGb, Object> createImageRecognitionMethod();

    LayerDescriptor<C1567205y7> getServiceWidgetDescriptor();

    void recognize(int i, ImageRecognitionEntry imageRecognitionEntry, String str);
}
