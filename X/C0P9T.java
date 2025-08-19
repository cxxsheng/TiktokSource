package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0P9T, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P9T {
    public static final InterfaceC643860P7d LIZIZ(C0P9U c0p9u) {
        Intrinsics.checkNotNullParameter(c0p9u, "<this>");
        Object objLIZJ = ((InterfaceC20871816fB) C658270Pl8.LIZ(InterfaceC20871816fB.class)).getFactory().LIZJ(Reflection.getOrCreateKotlinClass(InterfaceC643860P7d.class), new C0P6U(c0p9u.LJ(), c0p9u.LJFF(), c0p9u.LJI()));
        if (!(objLIZJ instanceof InterfaceC643860P7d)) {
            objLIZJ = null;
        }
        return (InterfaceC643860P7d) objLIZJ;
    }

    public static final void LIZ(String tag, String content) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(content, "content");
        StringBuilder sb = StringBuilderCache.get();
        sb.append('_');
        sb.append(tag);
        sb.append(" ___ ");
        sb.append(content);
        C21223317um.LIZLLL("RevSpatialAudioUtils", StringBuilderCache.release(sb));
    }
}
