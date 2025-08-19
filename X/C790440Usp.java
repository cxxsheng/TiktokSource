package X;

import java.util.Map;

/* renamed from: X.0Usp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C790440Usp implements InterfaceC790480Ust {
    public static final /* synthetic */ int LIZIZ = 0;

    public static boolean LIZIZ(long j) {
        return 0 <= j && j < 60001;
    }

    public static int LIZ(Map map) {
        if (C407260FrF.LIZIZ(1, map) > 0) {
            return 1;
        }
        if (C407260FrF.LIZIZ(11, map) > 0) {
            return 11;
        }
        if (C407260FrF.LIZIZ(3, map) > 0) {
            return 3;
        }
        return -1;
    }
}
