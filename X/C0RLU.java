package X;

import com.ss.android.ugc.aweme.shortvideo.scan.picture.ScanPictureServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RLU, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RLU {
    public static ScanPictureServiceImpl LIZ;
    public static InterfaceC698430RLa LIZIZ;
    public static C0RLY LIZJ;
    public static boolean LIZLLL;

    public static InterfaceC698430RLa LIZ() {
        InterfaceC698430RLa interfaceC698430RLa = LIZIZ;
        if (interfaceC698430RLa != null) {
            return interfaceC698430RLa;
        }
        Intrinsics.throwUninitializedPropertyAccessException("scanBaseContext");
        return null;
    }

    public static C0RLY LIZIZ() {
        C0RLY c0rly = LIZJ;
        if (c0rly != null) {
            return c0rly;
        }
        Intrinsics.throwUninitializedPropertyAccessException("scanHistoryRepo");
        return null;
    }

    public static ScanPictureServiceImpl LIZJ() {
        ScanPictureServiceImpl scanPictureServiceImpl = LIZ;
        if (scanPictureServiceImpl != null) {
            return scanPictureServiceImpl;
        }
        Intrinsics.throwUninitializedPropertyAccessException("scanPictureService");
        return null;
    }
}
