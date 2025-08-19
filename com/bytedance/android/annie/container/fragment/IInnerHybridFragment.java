package com.bytedance.android.annie.container.fragment;

import X.AbstractC1432180nGP;
import X.InterfaceC1539310q3C;
import kotlin.Deprecated;

@Deprecated(message = "迫不得已加的下沉接口，内部重构使用，外部千万不要使用，出了问题不负责修复")
/* loaded from: classes25.dex */
public interface IInnerHybridFragment {
    AbstractC1432180nGP getLoadingFragment();

    void registerOnRequestPermissionsCallBack(InterfaceC1539310q3C interfaceC1539310q3C);

    void requestPermissionsProxy(String[] strArr, int i);
}
