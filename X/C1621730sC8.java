package X;

import android.app.Activity;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sC8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1621730sC8 implements InterfaceC20454714u6 {
    public static final C1621730sC8 LIZ = new C1621730sC8();
    public static final Map<String, WeakReference<InterfaceC1621740sC9>> LIZIZ = new HashMap();
    public static long LIZJ;

    public static String LIZJ(InterfaceC1621740sC9 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        String strValueOf = String.valueOf(LIZJ);
        ((HashMap) LIZIZ).put(strValueOf, new WeakReference(listener));
        LIZJ++;
        return strValueOf;
    }

    @Override // X.InterfaceC20454714u6
    public final C937600aOh LIZIZ(Activity activity, Function2 function2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return new C937600aOh(activity, function2);
    }

    @Override // X.InterfaceC20454714u6
    public final void LIZ(int i, long j) {
        Iterator it = ((HashMap) LIZIZ).entrySet().iterator();
        while (it.hasNext()) {
            InterfaceC1621740sC9 interfaceC1621740sC9 = (InterfaceC1621740sC9) ((Reference) ((Map.Entry) it.next()).getValue()).get();
            if (interfaceC1621740sC9 != null) {
                interfaceC1621740sC9.LIZ(i, j);
            }
        }
    }
}
