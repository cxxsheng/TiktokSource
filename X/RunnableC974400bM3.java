package X;

import com.bytedance.locallife.aweme.groupon.basicmodule.preload.UtilsKt;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.NearbyC2LynxPreloadExp;
import com.ss.android.ugc.aweme.bizmodule.diamond.preload.NearbyC2LynxCardPreloadManager;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0bM3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class RunnableC974400bM3 implements Runnable {
    public static final RunnableC974400bM3 a = new RunnableC974400bM3();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (C974340bLx.LIZ) {
            if (UtilsKt.LIZJ() && UtilsKt.LIZLLL(NearbyPageType.TAB_GROUP_BUY)) {
                if (!NearbyC2LynxPreloadExp.LIZIZ()) {
                    NearbyC2LynxCardPreloadManager.LIZ.LJI();
                    return;
                }
                AbstractC974570bMK abstractC974570bMK = C974340bLx.LJFF;
                if (abstractC974570bMK.LIZ()) {
                    abstractC974570bMK.LIZIZ();
                }
                AbstractC974560bMJ abstractC974560bMJ = C974340bLx.LJI;
                if (abstractC974560bMJ.LIZ()) {
                    abstractC974560bMJ.LIZIZ();
                }
            }
        }
    }
}
