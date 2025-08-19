package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0I9Q, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I9Q {
    public static final int LIZ = 4030263;
    public static C0I9R LIZIZ;

    public static void LJ(Throwable th) {
        C0I9R c0i9r = LIZIZ;
        if (c0i9r != null) {
            c0i9r.e("U SHALL NOT PASS!", th);
        }
    }

    public static void LIZ(String str) {
        C0I9R c0i9r = LIZIZ;
        if (c0i9r != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bdinstall# ");
            sb.append(str);
            c0i9r.LIZ(StringBuilderCache.release(sb), null);
        }
    }

    public static void LIZIZ(String str) {
        C0I9R c0i9r = LIZIZ;
        if (c0i9r != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bdinstall# ");
            sb.append(str);
            c0i9r.e(StringBuilderCache.release(sb), null);
        }
    }

    public static void LIZLLL(String str) {
        C0I9R c0i9r = LIZIZ;
        if (c0i9r != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bdinstall# ");
            sb.append(str);
            c0i9r.LIZJ(StringBuilderCache.release(sb), null);
        }
    }

    public static void LIZJ(String str, Throwable th) {
        C0I9R c0i9r = LIZIZ;
        if (c0i9r != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bdinstall# ");
            sb.append(str);
            c0i9r.e(StringBuilderCache.release(sb), th);
        }
    }
}
