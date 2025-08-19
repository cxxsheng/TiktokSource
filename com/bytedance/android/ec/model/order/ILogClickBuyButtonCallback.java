package com.bytedance.android.ec.model.order;

import java.util.Map;

/* loaded from: classes53.dex */
public interface ILogClickBuyButtonCallback {
    void logWhenClickBuyButton(String str, boolean z, Map<String, String> map);

    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void logWhenClickBuyButton$default(ILogClickBuyButtonCallback iLogClickBuyButtonCallback, String str, boolean z, Map map, int i, Object obj) {
            if (obj == null) {
                if ((i & 4) != 0) {
                    map = null;
                }
                iLogClickBuyButtonCallback.logWhenClickBuyButton(str, z, map);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logWhenClickBuyButton");
        }
    }
}
