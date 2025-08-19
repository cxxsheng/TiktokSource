package X;

import android.view.ViewConfiguration;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.feed.panel.digg.DoubleClickIntervalRecord;
import kotlin.jvm.JvmStatic;

@ABKey("digg_timeout_config")
/* renamed from: X.0GAm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C415410GAm {
    public static final C404580Fmv LIZ;
    public static final boolean LIZIZ;
    public static final int LIZJ;
    public static final long LIZLLL;

    static {
        boolean z;
        C404580Fmv c404580Fmv = new C404580Fmv(0, 0, 100L);
        C404580Fmv c404580Fmv2 = (C404580Fmv) ABManager.getInstance().getValueSafely(true, "digg_timeout_config", 31744, C404580Fmv.class, c404580Fmv);
        if (c404580Fmv2 != null) {
            c404580Fmv = c404580Fmv2;
        }
        LIZ = c404580Fmv;
        if (c404580Fmv.LIZ() != 0) {
            z = true;
        } else {
            z = false;
        }
        LIZIZ = z;
        LIZJ = c404580Fmv.LIZIZ();
        LIZLLL = c404580Fmv.LIZLLL();
    }

    @JvmStatic
    public static final int LIZ() {
        if (!LIZIZ) {
            return ViewConfiguration.getDoubleTapTimeout();
        }
        int i = DoubleClickIntervalRecord.LIZ().getInt("double_click_interval", 0);
        if (i == 0) {
            return ViewConfiguration.getDoubleTapTimeout() - LIZ.LIZ();
        }
        return Math.min(i, 300);
    }
}
