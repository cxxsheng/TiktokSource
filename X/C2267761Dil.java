package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Dil, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2267761Dil {
    public static InterfaceC2267771Dim LIZ;

    public static void LIZ(Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onException: ");
        sb.append(th.toString());
        StringBuilderCache.release(sb);
        C1784050wPw.LIZ("ByteBench SladarCenter");
        InterfaceC2267771Dim interfaceC2267771Dim = LIZ;
        if (interfaceC2267771Dim != null) {
            interfaceC2267771Dim.onException(th);
        } else {
            C1784050wPw.LJ("ByteBench SladarCenter");
        }
    }
}
