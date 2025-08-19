package X;

import kotlin.jvm.JvmStatic;

/* renamed from: X.0uuP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1726060uuP {
    public static final C1726060uuP LIZ = new C1726060uuP();

    @JvmStatic
    public static final C16ET LIZ(String str, String str2) {
        C16ET c16et = new C16ET();
        c16et.LIZIZ = str;
        if (str2 != null && str2.length() > 0) {
            c16et.LJ = str2;
        }
        c16et.LJFF = "default";
        return c16et;
    }

    @JvmStatic
    public static final void LIZIZ(String str, String str2) {
        C16ET c16et = new C16ET();
        c16et.LIZIZ = str;
        if (str2 != null && str2.length() > 0) {
            c16et.LJ = str2;
        }
        c16et.LJFF = "default";
        c16et.LIZIZ();
    }

    @JvmStatic
    public static final void LIZJ(String str, String str2, String str3) {
        C16ET c16et = new C16ET();
        c16et.LIZIZ = str;
        if (str2 != null && str2.length() > 0) {
            c16et.LJ = str2;
        }
        c16et.LJFF = str3;
        c16et.LIZIZ();
    }
}
