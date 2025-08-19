package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ds1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C356780Ds1 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZIZ(List<? extends Function0<Unit>> processors) {
        Intrinsics.checkNotNullParameter(processors, "processors");
        Iterator it = ((ArrayList) processors).iterator();
        while (it.hasNext()) {
            ((Function0) it.next()).invoke();
        }
    }

    @JvmStatic
    public static final C356950DsI LIZ(List<? extends Function0<? extends C356950DsI>> processors) {
        Intrinsics.checkNotNullParameter(processors, "processors");
        Iterator it = ((ArrayList) processors).iterator();
        while (it.hasNext()) {
            C356950DsI c356950DsI = (C356950DsI) ((Function0) it.next()).invoke();
            if (c356950DsI.LIZ) {
                return c356950DsI;
            }
        }
        return new C356950DsI(false);
    }
}
