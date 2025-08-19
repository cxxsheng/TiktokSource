package X;

import android.content.Context;
import android.text.TextUtils;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.02hB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C697802hB {
    public static C697902hC LIZ;
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);

    public static C811000Vkt LIZ(Context context) {
        AtomicBoolean atomicBoolean = LIZIZ;
        if (!atomicBoolean.get()) {
            synchronized (atomicBoolean) {
                if (atomicBoolean.compareAndSet(false, true)) {
                    LIZ = C0VXF.LIZ();
                }
            }
        }
        C697902hC c697902hC = LIZ;
        if (c697902hC != null && !TextUtils.isEmpty(c697902hC.LIZ)) {
            return new C811000Vkt(new C811010Vku(context, c697902hC));
        }
        throw new IllegalStateException("no init client key");
    }
}
