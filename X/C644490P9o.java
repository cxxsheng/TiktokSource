package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0P9o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C644490P9o extends C18567078w {
    public boolean a;

    @Override // X.C18567078w, X.InterfaceC1269100j1N
    public final void LJ(boolean z, boolean z2) {
        C644460P9l c644460P9l;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("appEnterBackground, background: ");
        sb.append(z);
        sb.append(", isRegister: ");
        sb.append(z2);
        ALogger.i("AdventureLinkService", StringBuilderCache.release(sb));
        this.a = z;
        if (!z2 && (c644460P9l = C644470P9m.LIZIZ) != null && c644460P9l.LJ) {
            if (z) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("enterBackground, reason: ");
                sb2.append("appEnterBackground");
                ALogger.i("AdventureLinkService", StringBuilderCache.release(sb2));
                C644460P9l c644460P9l2 = C644470P9m.LIZIZ;
                if (c644460P9l2 != null) {
                    c644460P9l2.LIZIZ();
                    return;
                }
                return;
            }
            C644470P9m c644470P9m = C644470P9m.LIZ;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("enterForeground, reason: ");
            sb3.append("appEnterForeground");
            ALogger.i("AdventureLinkService", StringBuilderCache.release(sb3));
            C644460P9l c644460P9l3 = C644470P9m.LIZIZ;
            if (c644460P9l3 != null) {
                c644460P9l3.LJ();
            }
            C644460P9l c644460P9l4 = C644470P9m.LIZIZ;
            if (c644460P9l4 == null || !c644460P9l4.LJ || !C644470P9m.LJ) {
                return;
            }
            C644470P9m.LIZJ("enterForeground", true);
        }
    }
}
