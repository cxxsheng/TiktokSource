package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0RHq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C697550RHq implements InterfaceC698560RLn {
    public static final C697550RHq LIZ = new C697550RHq();
    public static final C0RK6 LIZIZ = C0RK6.LIZIZ;

    @Override // X.InterfaceC698560RLn
    public final void d(String str) {
        C0RK6 c0rk6 = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ZAG-D ");
        sb.append(str);
        C1G59.LIZJ(c0rk6, StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC698560RLn
    public final void e(String str) {
        C0RK6 c0rk6 = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ZAG-E ");
        sb.append(str);
        C1G59.LJI(c0rk6, StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC698560RLn
    public final void d(String str, String str2) {
        C0RK6 c0rk6 = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ZAG-D ");
        sb.append(str);
        sb.append(" : ");
        sb.append(str2);
        C1G59.LIZJ(c0rk6, StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC698560RLn
    public final void e(String str, String str2) {
        C0RK6 c0rk6 = LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ZAG-E ");
        sb.append(str);
        sb.append(" : ");
        sb.append(str2);
        C1G59.LJI(c0rk6, StringBuilderCache.release(sb));
    }
}
