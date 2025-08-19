package X;

import O.O;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DL0, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DL0 {
    public static final String LIZ;
    public static final String LIZIZ;
    public static final String LIZJ;
    public static final String LIZLLL;
    public static final String LJ;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("/webcast/im/fetch");
        sb.append('/');
        LIZ = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("/webcast/im/fetch");
        sb2.append("/v2/");
        LIZIZ = StringBuilderCache.release(sb2);
        LIZ("history");
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("/webcast/im/fetch");
        sb3.append("/mini_widget/");
        LIZJ = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("/webcast/im/fetch");
        sb4.append("/preview/");
        LIZLLL = StringBuilderCache.release(sb4);
        LJ = "/webcast/im/push/preview/";
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("/webcast/im/fetch");
        sb5.append("/ad_motivation_preview_saas/");
        StringBuilderCache.release(sb5);
    }

    public static String LIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        String strC = O.C(LIZ, scene, "/");
        Intrinsics.checkNotNullExpressionValue(strC, "toString(...)");
        return strC;
    }
}
