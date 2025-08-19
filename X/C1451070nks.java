package X;

import android.os.Build;
import com.ss.avframework.livestreamv2.core.LiveCore;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nks, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1451070nks {
    public static LiveCore LIZ;
    public static boolean LIZIZ;
    public static boolean LIZJ = true;
    public static boolean LIZLLL = true;
    public static final boolean LJ;
    public static C1451080nkt LJFF;
    public static final ArrayList<InterfaceC1451230nl8> LJI;

    public static void LIZ() {
        if (LJ && Build.VERSION.SDK_INT > 28) {
            LIZIZ = false;
            LIZLLL = LIZJ;
        }
    }

    static {
        Boolean value = C1451200nl5.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        LJ = value.booleanValue();
        LJI = new ArrayList<>();
    }

    public static void LIZIZ() {
        if (LJ && Build.VERSION.SDK_INT > 28) {
            LIZIZ = true;
            boolean z = LIZLLL;
            boolean z2 = LIZJ;
            if (z != z2) {
                if (z2) {
                    Iterator<InterfaceC1451230nl8> it = LJI.iterator();
                    while (it.hasNext()) {
                        it.next().LIZIZ();
                    }
                } else {
                    if (!z2) {
                        Iterator<InterfaceC1451230nl8> it2 = LJI.iterator();
                        while (it2.hasNext()) {
                            it2.next().LIZ();
                        }
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
    }
}
