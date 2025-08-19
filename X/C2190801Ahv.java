package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ahv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2190801Ahv {
    public static final void LIZ(String info, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(info, "info");
        C19813712Xk c19813712Xk = C19813712Xk.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiniLuna 接口访问#");
        sb.append(info);
        sb.append(": ");
        if (z) {
            str = "luna";
        } else {
            str = "dsp";
        }
        sb.append(str);
        sb.append(" api");
        c19813712Xk.LIZJ(StringBuilderCache.release(sb), null);
    }
}
