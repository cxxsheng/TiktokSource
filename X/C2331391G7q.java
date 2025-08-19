package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1G7q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2331391G7q {
    public static void LIZIZ(String str) {
        C2331381G7p.LIZ("hotfix", str);
    }

    public static void LIZ(String str) {
        InterfaceC2331401G7r interfaceC2331401G7r = C2331381G7p.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reparo-core/");
        sb.append("hotfix");
        StringBuilderCache.release(sb);
        interfaceC2331401G7r.d();
    }

    public static void LIZJ(String str, Throwable th) {
        C2331381G7p.LIZIZ("hotfix", str, th);
    }

    public static void LIZLLL(String str, Throwable th) {
        InterfaceC2331401G7r interfaceC2331401G7r = C2331381G7p.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reparo-core/");
        sb.append("hotfix");
        StringBuilderCache.release(sb);
        interfaceC2331401G7r.LIZJ();
    }
}
