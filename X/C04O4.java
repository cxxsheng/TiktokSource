package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04O4, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04O4 {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static boolean LIZJ = true;
    public static boolean LIZLLL = true;
    public static boolean LJ = true;

    @JvmStatic
    public static final void LIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
    }

    @JvmStatic
    public static final void LIZIZ(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        LIZ = false;
        LIZIZ = false;
        LIZJ = true;
        LIZLLL = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resetF2RoomInfo_");
        sb.append(scene);
        LIZ(StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void LIZJ(String scene, boolean z) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        LIZIZ = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setCleanMode_");
        sb.append(scene);
        LIZ(StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void LIZLLL(String scene, boolean z) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        LIZ = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setLiveScene_");
        sb.append(scene);
        LIZ(StringBuilderCache.release(sb));
    }
}
