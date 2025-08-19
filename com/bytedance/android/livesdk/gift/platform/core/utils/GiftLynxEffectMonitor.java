package com.bytedance.android.livesdk.gift.platform.core.utils;

import X.C1640800sgt;
import X.C1645650soi;
import com.bytedance.android.livesdk.gift.effect.model.EffectMessage;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS863S0100000_32;

/* loaded from: classes27.dex */
public final class GiftLynxEffectMonitor {
    public final boolean LIZ = ((Boolean) C1640800sgt.LJJIJL.getValue(null, C1640800sgt.LIZ[35])).booleanValue();
    public final GiftMemoryHelper LIZIZ = new GiftMemoryHelper();
    public EffectMessage LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public int LJI;

    public final void LIZ() {
        this.LJFF = System.currentTimeMillis();
        this.LIZIZ.LIZIZ(new ALambdaS863S0100000_32(this, 181));
    }

    public final void LIZIZ(boolean z) {
        String str;
        if (!this.LIZ) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("play_times", String.valueOf(this.LJI));
        linkedHashMap.put("lynx_init_time", String.valueOf(this.LJ - this.LIZLLL));
        linkedHashMap.put("lynx_loaded_time", String.valueOf(this.LJFF - this.LIZLLL));
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        linkedHashMap.put("lynx_load_failed", str);
        if (z) {
            C1645650soi.LJJIJL(linkedHashMap, this.LIZJ);
            return;
        }
        Map<String, String> map = this.LIZIZ.LIZIZ;
        if (map != null) {
            linkedHashMap.putAll(map);
            this.LIZIZ.LIZ();
        }
        C1645650soi.LJJIJL(linkedHashMap, this.LIZJ);
    }
}
