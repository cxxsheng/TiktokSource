package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

@ABKey("PhotosPlayControlPlatformConfig")
/* renamed from: X.0WNd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C826380WNd {
    public static final boolean LIZ;
    public static final C826390WNe LIZIZ;

    static {
        C826400WNf c826400WNf = new C826400WNf(false, false, null);
        C826400WNf c826400WNf2 = (C826400WNf) ABManager.getInstance().getValueSafely(true, "PhotosPlayControlPlatformConfig", 31744, C826400WNf.class, c826400WNf);
        if (c826400WNf2 != null) {
            c826400WNf = c826400WNf2;
        }
        LIZ = c826400WNf.LIZ();
        C826390WNe c826390WNeLIZIZ = c826400WNf.LIZIZ();
        if (c826390WNeLIZIZ == null) {
            c826390WNeLIZIZ = new C826390WNe();
        }
        LIZIZ = c826390WNeLIZIZ;
    }

    public static boolean LIZ(String str) {
        if (str == null || !LIZ) {
            return false;
        }
        C826390WNe c826390WNe = LIZIZ;
        List<String> listLIZLLL = c826390WNe.LIZLLL();
        List<String> listLIZ = c826390WNe.LIZ();
        if (!LIZIZ(str, listLIZLLL) || LIZIZ(str, listLIZ)) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ(String str, List list) {
        if (list == null) {
            return false;
        }
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (Object obj : list) {
                if (!Intrinsics.areEqual(obj, "*:*")) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("*:");
                    sb.append("detail");
                    if (!Intrinsics.areEqual(obj, StringBuilderCache.release(sb))) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(str);
                        sb2.append(":*");
                        if (!Intrinsics.areEqual(obj, StringBuilderCache.release(sb2))) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(str);
                            sb3.append(':');
                            sb3.append("detail");
                            if (Intrinsics.areEqual(obj, StringBuilderCache.release(sb3))) {
                                return true;
                            }
                        } else {
                            return true;
                        }
                    } else {
                        return true;
                    }
                } else {
                    return true;
                }
            }
        }
        return false;
    }
}
