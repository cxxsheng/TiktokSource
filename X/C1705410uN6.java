package X;

import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.HashSet;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uN6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1705410uN6 {
    public static TransmitHandler LIZ;
    public static boolean LIZIZ;
    public static final ArrayList<C1705400uN5> LIZJ = new ArrayList<>();
    public static final HashSet<Long> LIZLLL = new HashSet<>();
    public static final RunnableC1705420uN7 LJ = RunnableC1705420uN7.a;

    @JvmStatic
    public static final void LIZ(C1705400uN5 info) {
        Intrinsics.checkNotNullParameter(info, "info");
        HashSet<Long> hashSet = LIZLLL;
        if (!hashSet.contains(Long.valueOf(info.LIZIZ.getMsgId()))) {
            hashSet.add(Long.valueOf(info.LIZIZ.getMsgId()));
            LIZJ.add(info);
        }
    }
}
