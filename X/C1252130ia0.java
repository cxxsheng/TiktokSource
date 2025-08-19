package X;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.bytex.pthread.base.convergence.core.FixLightLinkedBlockingQueue;
import com.ss.android.ugc.bytex.pthread.base.convergence.core.LightLinkedBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

@ABKey("thread_convergence_opt_config")
/* renamed from: X.0ia0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1252130ia0 {
    public static int LIZ;

    public static BlockingQueue LIZ() {
        int i = LIZ;
        if ((i & 2) == 2) {
            return new FixLightLinkedBlockingQueue(true);
        }
        if ((i & 1) == 1) {
            return new LightLinkedBlockingQueue(true);
        }
        return new LinkedBlockingQueue();
    }
}
