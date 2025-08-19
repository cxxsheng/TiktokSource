package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Zh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public class C21347418Zh {
    public final C18ZN LIZ;

    public C21347418Zh(C18ZN styleConfig) {
        Intrinsics.checkNotNullParameter(styleConfig, "styleConfig");
        this.LIZ = styleConfig;
    }

    public final boolean LIZIZ(C21342218Xh c21342218Xh) {
        Object objCreateFailure;
        if (c21342218Xh == null || !c21342218Xh.LIZJ()) {
            return false;
        }
        try {
            objCreateFailure = Boolean.valueOf(new File(LIZ(c21342218Xh.LIZLLL, c21342218Xh.LJII)).exists());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.ad.spl.co.spl.ComplianceStyleService", "hasResourceDownloaded", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = bool;
        }
        if (!((Boolean) objCreateFailure).booleanValue()) {
            return false;
        }
        return true;
    }

    public String LIZ(String str, String str2) {
        return String.valueOf(C21342318Xi.LJIILJJIL(str));
    }
}
