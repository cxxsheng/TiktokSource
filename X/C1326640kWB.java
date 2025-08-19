package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;

/* renamed from: X.0kWB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1326640kWB {
    public static final HashMap<String, Boolean> LIZ = new HashMap<>();

    public static int LIZIZ() {
        return C855730Xaq.LIZJ.LIZ(0, LIZ());
    }

    public static String LIZ() {
        if (C10W6.LIZJ() == null) {
            return "is_all_collect_folder_open";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C10W6.LIZJ().getSecUid());
        sb.append("is_all_collect_folder_open");
        return StringBuilderCache.release(sb);
    }

    public static void LIZJ(int i) {
        LIZ.put(C10W6.LIZJ().getSecUid(), Boolean.TRUE);
        C855730Xaq.LIZJ.LIZLLL(i, LIZ());
    }
}
