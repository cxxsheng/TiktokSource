package X;

import android.text.TextUtils;

/* renamed from: X.0I50, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I50 {
    public static final C0I51 LIZ = new C0I51();

    public static C0HQW LIZ() {
        return LIZ.LIZ;
    }

    public static void LIZIZ(C0HQW c0hqw) {
        C0I51 c0i51 = LIZ;
        C0I4Y c0i4y = c0hqw.LJIIIIZZ;
        if (c0i4y != null && !TextUtils.isEmpty(c0i4y.getDeviceId())) {
            synchronized (c0i51) {
                c0i51.LIZ = c0hqw;
                c0i51.LIZIZ = new C0I57(c0hqw);
                c0i51.LIZJ = new C464870I4s(c0hqw);
                new C0I54(c0hqw, c0i51.LIZJ, c0i51.LIZIZ).LIZLLL();
            }
            return;
        }
        C0HQY.LJFF("[init] ", "通用接口 或者 did为空，直接关闭SDK能力~~~");
    }
}
