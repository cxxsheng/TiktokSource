package X;

import com.bytedance.common.jato.Jato;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.util.concurrent.atomic.AtomicBoolean;

@ABKey("nearby_feed_fmp_by_jato_v2")
/* renamed from: X.0gp2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1184570gp2 {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);
    public static final int LIZIZ = ABManager.getInstance().getIntValue(true, "nearby_feed_fmp_by_jato_v2", 31744, 0);

    public static void LIZ() {
        AtomicBoolean atomicBoolean = LIZ;
        if (atomicBoolean.get()) {
            return;
        }
        Jato.init(AppContextManager.INSTANCE.getApplicationContext(), false, null, ThreadPoolHelper.getIOExecutor());
        atomicBoolean.compareAndSet(false, true);
    }
}
