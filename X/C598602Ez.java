package X;

import com.ss.android.ugc.aweme.launcher.config.impl.ABMockInitConfigImpl;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;

/* renamed from: X.02Ez, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C598602Ez {
    public static final Object LIZ = new Object();
    public static final CopyOnWriteArrayList<C02F0> LIZIZ = new CopyOnWriteArrayList<>();

    @JvmStatic
    public static final Pair<Boolean, Object> LIZ(boolean z, boolean z2, String str, int i, Class<?> cls, Object obj) {
        if (C02F1.LJI == null) {
            synchronized (C02F1.class) {
                if (C02F1.LJI == null) {
                    C02F1.LJI = Boolean.valueOf(ABMockInitConfigImpl.LJIIIIZZ().LIZJ());
                }
            }
        }
        if (!C02F1.LJI.booleanValue() || C02F1.LIZ()) {
            return null;
        }
        CopyOnWriteArrayList<C02F0> copyOnWriteArrayList = LIZIZ;
        if (copyOnWriteArrayList.size() > 0) {
            Iterator<C02F0> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                C02F0 next = it.next();
                Object objLIZ = next.LIZ(str, cls, obj);
                if (next.intercept()) {
                    C02EL.LJFF().LJIIZILJ(objLIZ, str, z2);
                    return new Pair<>(Boolean.TRUE, objLIZ);
                }
            }
        }
        return null;
    }
}
