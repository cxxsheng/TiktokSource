package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0syf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1651820syf {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String assetMd5) {
        Intrinsics.checkNotNullParameter(assetMd5, "assetMd5");
        C21128117fQ c21128117fQ = (C21128117fQ) C1486800ogV.LIZ(C21128117fQ.class);
        if (assetMd5.length() != 0) {
            c21128117fQ.c.put(assetMd5, assetMd5);
        }
    }

    public static float LIZ(String str) {
        float fRoundToInt = 0.0f;
        if (str == null) {
            return 0.0f;
        }
        try {
            fRoundToInt = (float) (MathKt__MathJVMKt.roundToInt((((InterfaceC21128017fP) C1486800ogV.LIZ(InterfaceC21128017fP.class)).LLIIJLIL(str) / 1048576.0f) * 10) / 10.0d);
            return fRoundToInt;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.co.ass21", "gtotsioffil3", "java/lang/Exception", ProfileManager.VERSION);
            return fRoundToInt;
        }
    }

    public static void LIZJ(String assetPath) {
        Intrinsics.checkNotNullParameter(assetPath, "assetPath");
        InterfaceC21128017fP interfaceC21128017fP = (InterfaceC21128017fP) C1486800ogV.LIZ(InterfaceC21128017fP.class);
        String strLLJLILLLLZIIL = interfaceC21128017fP.LLJLILLLLZIIL(assetPath);
        interfaceC21128017fP.LLLLII(assetPath);
        C21128117fQ c21128117fQ = (C21128117fQ) C1486800ogV.LIZ(C21128117fQ.class);
        if (strLLJLILLLLZIIL != null && strLLJLILLLLZIIL.length() != 0) {
            c21128117fQ.c.remove(strLLJLILLLLZIIL);
        }
    }
}
