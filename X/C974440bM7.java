package X;

import com.bytedance.locallife.aweme.groupon.basicmodule.preload.preload.InPagePreloadHandler;
import com.bytedance.locallife.aweme.groupon.basicmodule.preload.preload.MultiTabClickPreloadHandler;
import com.bytedance.locallife.aweme.groupon.basicmodule.preload.preload.PreloadTriggerType;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bM7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C974440bM7 {
    public static AbstractC974570bMK LIZ(PreloadTriggerType preloadTriggerType, C781840Uex c781840Uex) {
        AbstractC974570bMK c974580bML;
        Intrinsics.checkNotNullParameter(preloadTriggerType, "preloadTriggerType");
        int i = C974410bM4.LIZ[preloadTriggerType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    c974580bML = new MultiTabClickPreloadHandler(c781840Uex);
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                c974580bML = new InPagePreloadHandler(c781840Uex);
            }
        } else {
            c974580bML = new C974580bML();
        }
        c974580bML.LIZ = preloadTriggerType;
        return c974580bML;
    }
}
