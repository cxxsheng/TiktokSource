package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.reparo.secondary.Logger;
import java.io.IOException;

/* renamed from: X.1Dpt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2272181Dpt implements InterfaceC2331401G7r {
    @Override // X.InterfaceC2331401G7r
    public final void LIZJ() {
    }

    @Override // X.InterfaceC2331401G7r
    public final void d() {
    }

    @Override // X.InterfaceC2331401G7r
    public final void i() {
    }

    @Override // X.InterfaceC2331401G7r
    public final void w() {
    }

    @Override // X.InterfaceC2331401G7r
    public final void LIZIZ(String str) {
        C1266490ixA.LIZ("symbol", new Logger.SymbolNotFoundException(str));
    }

    @Override // X.InterfaceC2331401G7r
    public final void e(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\"");
        sb.append(str);
        sb.append("\"");
        RuntimeException runtimeException = new RuntimeException(StringBuilderCache.release(sb));
        Logger.LIZLLL(runtimeException);
        C1266490ixA.LIZ("errorlog", runtimeException);
    }

    @Override // X.InterfaceC2331401G7r
    public final void LIZ(String str, String str2) {
        Logger.CollideMethodException collideMethodException = new Logger.CollideMethodException(str, str2);
        collideMethodException.refillStack();
        C1266490ixA.LIZ("collide", collideMethodException);
    }

    @Override // X.InterfaceC2331401G7r
    public final void e(String str, Throwable th) {
        String str2;
        if (th != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("\n");
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            sb2.append(C0H8E.LIZ(th));
            StringBuilderCache.release(sb2);
        }
        Throwable cause = th;
        int i = 0;
        while (cause != null) {
            if (cause instanceof IOException) {
                str2 = "ignored";
                break;
            } else {
                if (cause.getCause() == cause) {
                    break;
                }
                cause = th.getCause();
                i++;
                if (i >= 10) {
                    break;
                }
            }
        }
        str2 = "catched";
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("\"");
        sb3.append(str);
        sb3.append("\"");
        RuntimeException runtimeException = new RuntimeException(StringBuilderCache.release(sb3), th);
        Logger.LIZLLL(runtimeException);
        C1266490ixA.LIZ(str2, runtimeException);
    }
}
