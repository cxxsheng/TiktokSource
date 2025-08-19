package X;

import android.app.Application;
import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SbO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C728670SbO {
    public static Application LIZ;
    public static Gson LIZIZ;
    public static C728450Sb2 LIZJ;
    public static C0T1D LIZLLL;
    public static InterfaceC728710SbS LJ;
    public static boolean LJFF;

    public static final Gson LIZ() {
        Gson gson = LIZIZ;
        if (gson != null) {
            return gson;
        }
        Intrinsics.throwUninitializedPropertyAccessException("gson");
        return null;
    }

    public static final C0T1D LIZIZ() {
        C0T1D c0t1d = LIZLLL;
        if (c0t1d != null) {
            return c0t1d;
        }
        Intrinsics.throwUninitializedPropertyAccessException("log");
        return null;
    }

    public static final C728450Sb2 LIZJ() {
        C728450Sb2 c728450Sb2 = LIZJ;
        if (c728450Sb2 != null) {
            return c728450Sb2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("stickerConfig");
        return null;
    }
}
