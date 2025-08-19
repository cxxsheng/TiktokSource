package X;

import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.Npth;
import kotlin.Lazy;

/* renamed from: X.0NDo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C594570NDo {
    public final C290190BIw LIZ = C290190BIw.a;

    public final void LIZ() {
        Lazy lazy = ECMallLogUtil.LIZ;
        C589380MxJ c589380MxJ = C589380MxJ.LIZIZ;
        ECMallLogUtil.LIZLLL(c589380MxJ, "MallCrashListener start add listener ");
        ECMallLogUtil.LIZLLL(c589380MxJ, "MallCrashListener real add listener ");
        Npth.registerCrashCallback(this.LIZ, CrashType.ALL);
    }
}
