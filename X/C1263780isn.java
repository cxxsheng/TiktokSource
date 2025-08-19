package X;

import com.bytedance.lightleakcananry.LightLeakCanary;
import com.bytedance.lightleakcananry.leakcanary.internal.InternalAppWatcher;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0isn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1263780isn {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final long LIZ() {
        int i;
        synchronized (LightLeakCanary.LJ) {
            if (LightLeakCanary.LIZ) {
                C1263710isg c1263710isg = C1263740isj.LIZ;
                i = InternalAppWatcher.LIZLLL.LIZLLL;
            } else {
                i = -1;
            }
        }
        return i;
    }

    @JvmStatic
    public static final long LIZIZ() {
        int i;
        synchronized (LightLeakCanary.LJ) {
            if (LightLeakCanary.LIZ) {
                C1263710isg c1263710isg = C1263740isj.LIZ;
                i = InternalAppWatcher.LIZLLL.LJ;
            } else {
                i = -1;
            }
        }
        return i;
    }
}
