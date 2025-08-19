package com.bytedance.android.live.broadcast.api;

import X.C0QK2;
import android.content.Context;
import androidx.fragment.app.Fragment;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.broadcast.api.model.multicamera.RTCInfo;
import com.bytedance.android.live.core.tetris.layer.LayerContext;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptor;
import com.bytedance.android.live.utility.ServiceLookup;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.Map;

@ServiceLookup("com.bytedance.android.live.broadcast.BroadcastMultiCameraService")
/* loaded from: classes34.dex */
public interface IBroadcastMultiCameraService extends IService {
    LayerDescriptor<? extends LayerContext> getLiveMultiCameraServiceWidgetDescriptor();

    LayerDescriptor<? extends LayerContext> getLiveMultiCameraStatusWidgetDescriptor();

    Fragment getSubInteractionFragment(C0QK2 c0qk2, RTCInfo rTCInfo, Long l, Long l2);

    void showConnectSubDevicePanel(Context context, DataCenter dataCenter, Map<String, String> map);

    void switchToLocalCameraView(DataCenter dataCenter);
}
