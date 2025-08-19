package X;

import com.ss.android.ugc.im.fps.ActionType;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0uW0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1710930uW0 {
    public static final ConcurrentLinkedDeque<C1710930uW0> LJ = new ConcurrentLinkedDeque<>();
    public ActionType LIZ;
    public long LIZIZ;
    public long LIZJ;
    public Function0<? extends Map<String, String>> LIZLLL;

    public final void LIZ() {
        this.LIZIZ = 0L;
        this.LIZJ = 0L;
        this.LIZ = ActionType.NONE;
        this.LIZLLL = null;
        ConcurrentLinkedDeque<C1710930uW0> concurrentLinkedDeque = LJ;
        synchronized (concurrentLinkedDeque) {
            concurrentLinkedDeque.offer(this);
        }
    }
}
