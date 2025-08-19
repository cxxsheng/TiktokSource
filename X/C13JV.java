package X;

import com.GlobalProxyLancet;
import com.ugc.android.clientai.lang.exception.LangModelException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13JV, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13JV {
    public final String LIZ;
    public final C13JY LIZIZ;
    public final C13JZ LIZJ;
    public C13JG LIZLLL;

    public final void LIZ(String message, LangModelException langModelException) {
        Intrinsics.checkNotNullParameter(message, "message");
        C13JZ c13jz = this.LIZJ;
        if (c13jz != null) {
            c13jz.LIZ(message, langModelException);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(langModelException);
    }

    public C13JV(String name, C13JY c13jy, C13JZ c13jz) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = name;
        this.LIZIZ = c13jy;
        this.LIZJ = c13jz;
        this.LIZLLL = null;
    }
}
