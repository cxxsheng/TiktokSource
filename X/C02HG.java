package X;

import android.os.Handler;
import com.ss.android.ugc.aweme.net.mob.RepeatRequestQuicklyMob;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;

/* renamed from: X.02HG, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02HG implements Runnable {
    public static final C02HG a = new C02HG();
    public CallbackRunnable _d_p;

    @Override // java.lang.Runnable
    public final void run() {
        Lazy lazy = RepeatRequestQuicklyMob.LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis() - RepeatRequestQuicklyMob.LIZ();
        Iterator it = ((LinkedHashMap) RepeatRequestQuicklyMob.LIZLLL).entrySet().iterator();
        while (it.hasNext()) {
            if (((Number) ((Map.Entry) it.next()).getValue()).longValue() < jCurrentTimeMillis) {
                it.remove();
            }
        }
        if (!RepeatRequestQuicklyMob.LIZLLL.isEmpty()) {
            System.currentTimeMillis();
            ((Handler) RepeatRequestQuicklyMob.LJ.getValue()).postDelayed(RepeatRequestQuicklyMob.LJFF, ((Number) RepeatRequestQuicklyMob.LIZIZ.getValue()).longValue());
        }
    }
}
