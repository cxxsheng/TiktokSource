package com.bytedance.android.livesdk.castscreen.castscreenapi.listener;

import com.bytedance.android.livesdk.castscreen.castscreenapi.IDevice;
import java.util.List;

/* loaded from: classes.dex */
public interface IDeviceListener {
    void onDeviceChange(List<? extends IDevice> list);
}
