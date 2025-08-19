package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1G7p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2331381G7p {
    public static InterfaceC2331401G7r LIZ = new InterfaceC2331401G7r() { // from class: X.1G82
        @Override // X.InterfaceC2331401G7r
        public final void LIZ(String str, String str2) {
        }

        @Override // X.InterfaceC2331401G7r
        public final void LIZIZ(String str) {
        }

        @Override // X.InterfaceC2331401G7r
        public final void LIZJ() {
        }

        @Override // X.InterfaceC2331401G7r
        public final void d() {
        }

        @Override // X.InterfaceC2331401G7r
        public final void e(String str) {
        }

        @Override // X.InterfaceC2331401G7r
        public final void e(String str, Throwable th) {
        }

        @Override // X.InterfaceC2331401G7r
        public final void i() {
        }

        @Override // X.InterfaceC2331401G7r
        public final void w() {
        }
    };

    public static void LIZ(String str, String str2) {
        InterfaceC2331401G7r interfaceC2331401G7r = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reparo-core/");
        sb.append(str);
        StringBuilderCache.release(sb);
        interfaceC2331401G7r.e(str2);
    }

    public static void LIZJ(String str, String str2) {
        InterfaceC2331401G7r interfaceC2331401G7r = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reparo-core/");
        sb.append(str);
        StringBuilderCache.release(sb);
        interfaceC2331401G7r.i();
    }

    public static void LIZLLL(String str, String[] strArr) {
        for (String str2 : strArr) {
            if (str2 != null) {
                LIZ.LIZ(str, str2);
            } else {
                return;
            }
        }
    }

    public static void LJ(String str, String str2) {
        InterfaceC2331401G7r interfaceC2331401G7r = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reparo-core/");
        sb.append(str);
        StringBuilderCache.release(sb);
        interfaceC2331401G7r.w();
    }

    public static void LIZIZ(String str, String str2, Throwable th) {
        InterfaceC2331401G7r interfaceC2331401G7r = LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reparo-core/");
        sb.append(str);
        StringBuilderCache.release(sb);
        interfaceC2331401G7r.e(str2, th);
    }
}
