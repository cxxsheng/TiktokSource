package X;

import com.bytedance.android.chainlog.ChainLogLevel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0t7p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1657500t7p {
    public static C1664430tJ0 LIZ(InterfaceC1657510t7q interfaceC1657510t7q, String what) {
        ChainLogLevel level = ChainLogLevel.DEBUG;
        Intrinsics.checkNotNullParameter(interfaceC1657510t7q, "<this>");
        Intrinsics.checkNotNullParameter(what, "what");
        Intrinsics.checkNotNullParameter(level, "level");
        C1664430tJ0 c1664430tJ0LIZ = C1657840t8N.LIZ(level, ((InterfaceC1657250t7Q) interfaceC1657510t7q).getTag(), what, C1670350tSY.LIZ);
        InterfaceC1661380tE5 interfaceC1661380tE5LJJII = interfaceC1657510t7q.LJJII();
        if (interfaceC1661380tE5LJJII != null) {
            C1661370tE4.LIZ(interfaceC1661380tE5LJJII, c1664430tJ0LIZ);
        }
        return c1664430tJ0LIZ;
    }
}
