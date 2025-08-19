package X;

import com.ss.android.ugc.aweme.feed.util.ErrorType;
import com.ss.android.ugc.aweme.feed.util.FollowQualityMonitorReporter;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13xQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20220513xQ {
    @JvmStatic
    public static InterfaceC20219813xJ LIZ(int i) {
        InterfaceC20219813xJ interfaceC20219813xJ = (InterfaceC20219813xJ) ((HashMap) FollowQualityMonitorReporter.LIZLLL).get(Integer.valueOf(i));
        if (interfaceC20219813xJ == null) {
            return FollowQualityMonitorReporter.LIZJ;
        }
        return interfaceC20219813xJ;
    }

    @JvmStatic
    public static InterfaceC20219813xJ LIZIZ(int i) {
        HashMap map = (HashMap) FollowQualityMonitorReporter.LIZLLL;
        InterfaceC20219813xJ interfaceC20219813xJ = (InterfaceC20219813xJ) map.get(Integer.valueOf(i));
        if (interfaceC20219813xJ == null) {
            FollowQualityMonitorReporter followQualityMonitorReporter = new FollowQualityMonitorReporter(i);
            map.put(Integer.valueOf(i), followQualityMonitorReporter);
            return followQualityMonitorReporter;
        }
        return interfaceC20219813xJ;
    }

    @JvmStatic
    public static void LIZJ(ErrorType errorType) {
        InterfaceC20219813xJ interfaceC20219813xJ;
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        HashMap map = (HashMap) FollowQualityMonitorReporter.LIZLLL;
        if (map.containsKey(0)) {
            InterfaceC20219813xJ interfaceC20219813xJ2 = (InterfaceC20219813xJ) map.get(0);
            if (interfaceC20219813xJ2 != null) {
                interfaceC20219813xJ2.LJFF(errorType);
                return;
            }
            return;
        }
        if (map.containsKey(1) && (interfaceC20219813xJ = (InterfaceC20219813xJ) map.get(1)) != null) {
            interfaceC20219813xJ.LJFF(errorType);
        }
    }
}
