package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RqL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C712460RqL {
    public static final C712460RqL LIZ = new C712460RqL();
    public static final List<String> LIZIZ = new ArrayList();
    public static final List<Integer> LIZJ = new ArrayList();

    public final synchronized void LIZ(String msg, int i) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ((ArrayList) LIZIZ).add(msg);
        ((ArrayList) LIZJ).add(Integer.valueOf(i));
    }
}
