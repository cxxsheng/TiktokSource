package com.bytedance.android.btm.api.viewpager;

import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageShowParams;

/* loaded from: classes36.dex */
public final class BtmViewPagerUtils {
    public static final BtmViewPagerUtils INSTANCE = new BtmViewPagerUtils();

    public final void setUserVisibleHint(Object obj, boolean z) {
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        if (btmSDK.getPageLifecycle().setUserVisibleHintCore(obj, z, false, null)) {
            return;
        }
        btmSDK.getPageLifecycle().setUserVisibleHint(obj, z);
    }

    public final void setUserVisibleHint(Object obj, boolean z, PageShowParams pageShowParams) {
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        if (btmSDK.getPageLifecycle().setUserVisibleHintCore(obj, z, false, pageShowParams)) {
            return;
        }
        btmSDK.getPageLifecycle().setUserVisibleHint(obj, z);
    }
}
