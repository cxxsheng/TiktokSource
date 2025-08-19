package X;

import android.os.SystemClock;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS130S1000000_37;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zbQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1906490zbQ {
    public final Map<String, Long> LIZ = new ConcurrentHashMap();
    public volatile boolean LIZIZ;

    public final long LIZ(String str) {
        Long l = (Long) ((ConcurrentHashMap) this.LIZ).get(str);
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public final void LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (!this.LIZIZ && !((ConcurrentHashMap) this.LIZ).containsKey(eventName)) {
            new ALambdaS130S1000000_37(eventName, 3);
            HostServiceUtilsKt.LJIIZILJ().LIZJ();
            ((ConcurrentHashMap) this.LIZ).put(eventName, Long.valueOf(SystemClock.elapsedRealtime()));
        }
    }
}
