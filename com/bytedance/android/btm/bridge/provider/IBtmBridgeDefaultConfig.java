package com.bytedance.android.btm.bridge.provider;

import android.view.View;
import com.bytedance.android.btm.bridge.IHybridContainerContext;
import java.util.List;

/* loaded from: classes26.dex */
public interface IBtmBridgeDefaultConfig {
    IHybridContainerContext getHybridContainerContext();

    List<Class<? extends View>> getHybridViewClasses();
}
