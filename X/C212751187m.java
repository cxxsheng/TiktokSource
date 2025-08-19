package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Closeable;
import java.util.logging.Level;
import java.util.logging.Logger;

/* renamed from: X.187m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C212751187m implements InterfaceC212753187o {
    public static final C212751187m LIZ = new C212751187m();

    @Override // X.InterfaceC212753187o
    public final void LIZ(Closeable closeable, Throwable th, Throwable th2) {
        Logger logger = C212754187p.LIZ;
        Level level = Level.WARNING;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Suppressing exception thrown when closing ");
        sb.append(closeable);
        logger.log(level, StringBuilderCache.release(sb), th2);
    }
}
