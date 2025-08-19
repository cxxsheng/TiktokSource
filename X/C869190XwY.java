package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_mix_video_prebind_gradually_render")
/* renamed from: X.0XwY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C869190XwY {
    public static final boolean LIZ;

    static {
        boolean z = false;
        if (C1219990hkA.LIZ && ABManager.getInstance().getIntValue(true, "search_mix_video_prebind_gradually_render", 31744, 0) == 1) {
            z = true;
        }
        LIZ = z;
    }
}
