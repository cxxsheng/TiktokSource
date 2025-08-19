package com.bytedance.android.live.pushstream;

import X.C2381251I3k;
import com.bytedance.android.live.performance.api.IPerfToolsService;

/* loaded from: classes49.dex */
public class EffectPerfToolsHelperService implements IEffectPerfToolsHelper {
    @Override // com.bytedance.android.live.pushstream.IEffectPerfToolsHelper
    public boolean checkDebug() {
        IPerfToolsService iPerfToolsService = C2381251I3k.LIZ;
        return false;
    }

    @Override // com.bytedance.android.live.pushstream.IEffectPerfToolsHelper
    public IEffectPerfToolsHelper setPerfToolsNormalData(String str, String str2) {
        if (C2381251I3k.LIZIZ == null) {
            synchronized (C2381251I3k.class) {
                if (C2381251I3k.LIZIZ == null) {
                    C2381251I3k.LIZIZ = new C2381251I3k();
                }
            }
        }
        C2381251I3k.LIZIZ.getClass();
        return this;
    }
}
