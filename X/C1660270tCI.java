package X;

import com.bytedance.android.chainlog.ChainLogFormatter;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tCI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1660270tCI {
    public static C1670350tSY LIZ;
    public static final C1670330tSW LIZIZ = new InterfaceC1664450tJ2() { // from class: X.0tSW
        @Override // X.InterfaceC1664450tJ2
        public final void LIZ(C1670340tSX info) {
            Intrinsics.checkNotNullParameter(info, "info");
            int i = C1670380tSb.LIZ[info.LIZ.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                ALog.e("ChainLog-Custom", ChainLogFormatter.LIZ(info));
                                return;
                            }
                            return;
                        }
                        ALog.w("ChainLog-Custom", ChainLogFormatter.LIZ(info));
                        return;
                    }
                    ALog.i("ChainLog-Custom", ChainLogFormatter.LIZ(info));
                    return;
                }
                ALog.d("ChainLog-Custom", ChainLogFormatter.LIZ(info));
                return;
            }
            ALog.v("ChainLog-Custom", ChainLogFormatter.LIZ(info));
        }
    };
}
