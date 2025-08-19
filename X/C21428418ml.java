package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18ml, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21428418ml {
    public static InterfaceC21430118n2 LIZ;
    public static InterfaceC21430218n3 LIZIZ;
    public static InterfaceC547201xz LIZJ;
    public static C21430018n1 LIZLLL;
    public static String LJ;
    public static InterfaceC953250anw LJFF;
    public static C14OJ LJI;
    public static boolean LJII = true;
    public static boolean LJIIIIZZ = true;

    public static void LIZ(C21428618mn atmSDKConfig) {
        String hostSettings;
        Intrinsics.checkNotNullParameter(atmSDKConfig, "atmSDKConfig");
        LIZ = atmSDKConfig.LIZ;
        LIZJ = atmSDKConfig.LIZIZ;
        LIZIZ = atmSDKConfig.LIZJ;
        LJFF = atmSDKConfig.LIZLLL;
        InterfaceC21430518n6 interfaceC21430518n6 = atmSDKConfig.LJ;
        LJ = atmSDKConfig.LJI;
        LJI = atmSDKConfig.LJII;
        LJII = atmSDKConfig.LJIIIIZZ;
        LJIIIIZZ = atmSDKConfig.LJIIIZ;
        String hostAB = null;
        if (interfaceC21430518n6 != null) {
            hostSettings = interfaceC21430518n6.getHostSettings();
        } else {
            hostSettings = null;
        }
        LIZLLL = (C21430018n1) LIZIZ(C21430018n1.class, hostSettings);
        InterfaceC21430418n5 interfaceC21430418n5 = atmSDKConfig.LJFF;
        if (interfaceC21430418n5 != null) {
            hostAB = interfaceC21430418n5.getHostAB();
        }
        LIZIZ(C21430318n4.class, hostAB);
    }

    public static Object LIZIZ(Class cls, String str) {
        Object objCreateFailure;
        if (str != null) {
            try {
                objCreateFailure = new Gson().fromJson(str, cls);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.atm.im.dep.AtmDependManager", "parseHostSettings", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                return objCreateFailure;
            }
        }
        return null;
    }
}
