package X;

import com.bytedance.timonbase.TMEnv;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0IUg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C471510IUg {
    public static final CopyOnWriteArrayList<Function0<Unit>> LIZ = new CopyOnWriteArrayList<>();
    public static final CopyOnWriteArrayList<Function0<Unit>> LIZIZ = new CopyOnWriteArrayList<>();

    public static void LIZIZ() {
        if (TMEnv.LIZ()) {
            CopyOnWriteArrayList<Function0<Unit>> copyOnWriteArrayList = LIZIZ;
            if (copyOnWriteArrayList.size() > 0) {
                Iterator<Function0<Unit>> it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    it.next().invoke();
                }
                LIZIZ.clear();
            }
        }
    }

    public static void LIZ(Function0 function0) {
        if (TMEnv.LIZIZ) {
            function0.invoke();
            return;
        }
        CopyOnWriteArrayList<Function0<Unit>> copyOnWriteArrayList = LIZ;
        if (copyOnWriteArrayList.size() >= 100) {
            return;
        }
        copyOnWriteArrayList.add(function0);
    }
}
