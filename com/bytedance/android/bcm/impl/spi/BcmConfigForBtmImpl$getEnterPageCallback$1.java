package com.bytedance.android.bcm.impl.spi;

import X.InterfaceC2303051Eya;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bcm.impl.BcmServiceImpl;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.api.model.BtmItem;
import com.bytedance.android.btm.api.model.PageFinder;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS549S0200000_24;

/* loaded from: classes47.dex */
public final class BcmConfigForBtmImpl$getEnterPageCallback$1 implements InterfaceC2303051Eya {
    @Override // X.InterfaceC2303051Eya
    public final void LIZ(Object obj, BtmItem btmItem) {
        ALogger.INSTANCE.bcm("BcmServiceImpl", false, new ALambdaS549S0200000_24(obj, btmItem, 0));
        if (obj != null) {
            for (Map.Entry<String, Object> entry : btmItem.getContent().entrySet()) {
                Object value = entry.getValue();
                if (value instanceof BcmParams) {
                    BcmServiceImpl.INSTANCE.setUnitParams(PageFinder.via(obj), entry.getKey(), (BcmParams) value);
                }
            }
        }
    }
}
