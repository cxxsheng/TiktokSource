package X;

import com.bytedance.common.jato.JatoXL;
import com.bytedance.ies.abmock.ABManager;

/* renamed from: X.0u9G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1696830u9G {
    public static void LIZ() {
        if (JatoXL.isInited() && ABManager.getInstance().getIntValue(true, "playlet_page_gc_block_exp", 31744, 0) > 0) {
            JatoXL.requestBlockGc(ABManager.getInstance().getIntValue(true, "playlet_page_gc_block_exp", 31744, 0));
        }
        if (JatoXL.isInited() && ABManager.getInstance().getIntValue(true, "playlet_page_cpu_boost_exp", 31744, 0) > 0) {
            JatoXL.tryCpuBoost(ABManager.getInstance().getIntValue(true, "playlet_page_cpu_boost_exp", 31744, 0));
        }
    }
}
