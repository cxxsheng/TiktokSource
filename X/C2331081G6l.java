package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1G6l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2331081G6l {
    public static InterfaceC2331121G6p LIZ = new InterfaceC2331121G6p() { // from class: X.1Dsm
        @Override // X.InterfaceC2331121G6p
        public final void d(String str, String str2) {
        }

        @Override // X.InterfaceC2331121G6p
        public final void e(String str, String str2) {
        }

        @Override // X.InterfaceC2331121G6p
        public final void i(String str, String str2) {
        }

        @Override // X.InterfaceC2331121G6p
        public final void w(String str, String str2) {
        }

        @Override // X.InterfaceC2331121G6p
        public final void e(String str, String str2, Throwable th) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append(" : ");
            sb.append(th.getMessage());
            StringBuilderCache.release(sb);
        }
    };

    public static void LIZ(String str) {
        InterfaceC2331121G6p interfaceC2331121G6p = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("patch-core/");
        sb.append("JavaLoader");
        interfaceC2331121G6p.d(StringBuilderCache.release(sb), str);
    }

    public static void LIZIZ(String str, String str2) {
        InterfaceC2331121G6p interfaceC2331121G6p = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("patch-core/");
        sb.append(str);
        interfaceC2331121G6p.e(StringBuilderCache.release(sb), str2);
    }

    public static void LIZLLL(String str, String str2) {
        InterfaceC2331121G6p interfaceC2331121G6p = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("patch-core/");
        sb.append(str);
        interfaceC2331121G6p.i(StringBuilderCache.release(sb), str2);
    }

    public static void LJ(String str, String str2) {
        InterfaceC2331121G6p interfaceC2331121G6p = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("patch-core/");
        sb.append(str);
        interfaceC2331121G6p.w(StringBuilderCache.release(sb), str2);
    }

    public static void LIZJ(String str, String str2, Throwable th) {
        InterfaceC2331121G6p interfaceC2331121G6p = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("patch-core/");
        sb.append(str);
        interfaceC2331121G6p.e(StringBuilderCache.release(sb), str2, th);
    }
}
