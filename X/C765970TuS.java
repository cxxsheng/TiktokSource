package X;

import android.app.Application;
import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TuS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C765970TuS {
    public static Application LIZ;
    public static Gson LIZIZ;
    public static InterfaceC1382700lyb LIZJ;
    public static int LIZLLL;
    public static int LJ;

    public static Gson LIZIZ() {
        Gson gson = LIZIZ;
        if (gson != null) {
            return gson;
        }
        Intrinsics.throwUninitializedPropertyAccessException("gson");
        return null;
    }

    public static InterfaceC1382700lyb LIZJ() {
        InterfaceC1382700lyb interfaceC1382700lyb = LIZJ;
        if (interfaceC1382700lyb != null) {
            return interfaceC1382700lyb;
        }
        Intrinsics.throwUninitializedPropertyAccessException("log");
        return null;
    }

    public static int LIZ(float f) {
        if (f != 0.0f && !Float.isNaN(f)) {
            return (int) (LIZLLL / f);
        }
        return LJ;
    }
}
