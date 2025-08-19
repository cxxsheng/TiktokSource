package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.tools.CukaieManifest;

/* renamed from: X.0R9u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C695510R9u {
    public static long LIZ;
    public static final /* synthetic */ int LIZIZ = 0;

    public static void LIZIZ() {
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEBlurDuration, ve blur duration is ");
        sb.append(System.currentTimeMillis() - LIZ);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
    }

    public static void LIZ(String str) {
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEBlurDuration, origin blur duration is ");
        sb.append(System.currentTimeMillis() - LIZ);
        sb.append(", ");
        sb.append(str);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
    }
}
