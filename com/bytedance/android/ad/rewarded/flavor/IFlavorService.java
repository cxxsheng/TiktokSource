package com.bytedance.android.ad.rewarded.flavor;

import com.bytedance.android.ad.sdk.spi.ReflectServiceFactory;

@ReflectServiceFactory(implClassName = "com.bytedance.android.ad.rewarded.flavor.FlavorService")
/* loaded from: classes40.dex */
public interface IFlavorService {
    String getFlavor();
}
