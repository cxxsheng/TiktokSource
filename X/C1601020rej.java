package X;

import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rej, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1601020rej implements InterfaceC1602180rgb {
    public final String LIZ;

    public C1601020rej(String alias) {
        Intrinsics.checkNotNullParameter(alias, "alias");
        this.LIZ = alias;
    }

    @Override // X.InterfaceC1602180rgb
    public final void LIZIZ(String message, Throwable th) {
        Intrinsics.checkNotNullParameter(message, "message");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Danmaku: ");
        sb.append(this.LIZ);
        sb.append(" Exception");
        SafetyGuard.ensureNotReachHere(th, StringBuilderCache.release(sb));
    }
}
