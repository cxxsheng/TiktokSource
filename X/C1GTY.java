package X;

import android.graphics.Bitmap;
import com.bytedance.qss.common.blackinfodata.BlackInfoData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.functions.Function0;

/* renamed from: X.1GTY, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GTY implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C2337291GUi a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Bitmap c;

    public C1GTY(C2337291GUi c2337291GUi, int i, Bitmap bitmap) {
        this.a = c2337291GUi;
        this.b = i;
        this.c = bitmap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [int] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    @Override // java.lang.Runnable
    public final void run() {
        ?? LIZ;
        BlackInfoData blackInfoDataInvoke;
        int i = this.b;
        if (i == 1) {
            Function0<BlackInfoData> function0 = C1GTT.LIZJ;
            if (function0 != null && (blackInfoDataInvoke = function0.invoke()) != null && blackInfoDataInvoke.isGetSomeErrorInfo()) {
                LIZ = 1;
            } else {
                LIZ = C1776900wEP.LIZ(this.c);
            }
            C2337291GUi c2337291GUi = this.a;
            int i2 = c2337291GUi.LIZIZ;
            if (i2 == -1) {
                c2337291GUi.LIZIZ = LIZ;
                return;
            }
            if (i2 == 1 && LIZ == 1) {
                c2337291GUi.LIZJ.getClass();
                C1GTW.LIZ("two_feed_move_detector_black", null);
            } else {
                c2337291GUi.LIZJ.getClass();
                C1GTW.LIZ("two_feed_move_no_black", null);
            }
            this.a.LIZIZ = -1;
            return;
        }
        if (i != 2) {
            return;
        }
        if (C1776900wEP.LIZ(this.c)) {
            this.a.LIZJ.getClass();
            C1GTW.LIZ("user_screenshot_detector_black", null);
        } else {
            this.a.LIZJ.getClass();
            C1GTW.LIZ("user_screenshot_no_black", null);
        }
    }
}
