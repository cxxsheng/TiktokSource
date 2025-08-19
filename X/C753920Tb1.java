package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tb1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C753920Tb1 {
    public static void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C0TIW c0tiw = C0TIW.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageGroupPreUploadTask ");
        sb.append(msg);
        c0tiw.LJ(StringBuilderCache.release(sb));
    }

    public static void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C0TIW c0tiw = C0TIW.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageGroupPreUploadTask ");
        sb.append(msg);
        c0tiw.LJIIJ(StringBuilderCache.release(sb));
    }
}
