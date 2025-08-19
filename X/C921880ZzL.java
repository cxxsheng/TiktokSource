package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

@ABKey("live_tab_preview_sync_stream_prohibit_setting")
/* renamed from: X.0ZzL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C921880ZzL {
    public static final C921890ZzM LIZ;

    public static boolean LIZIZ() {
        return LIZ.LIZ();
    }

    static {
        C921890ZzM c921890ZzM = new C921890ZzM();
        C921890ZzM c921890ZzM2 = (C921890ZzM) ABManager.getInstance().getValueSafely(true, "live_tab_preview_sync_stream_prohibit_setting", 31744, C921890ZzM.class, c921890ZzM);
        if (c921890ZzM2 != null) {
            c921890ZzM = c921890ZzM2;
        }
        LIZ = c921890ZzM;
    }

    public static boolean LIZ(String tabUniqueLabel) {
        List<String> listLIZIZ;
        Intrinsics.checkNotNullParameter(tabUniqueLabel, "tabUniqueLabel");
        C921890ZzM c921890ZzM = LIZ;
        if (!c921890ZzM.LIZ() || (listLIZIZ = c921890ZzM.LIZIZ()) == null || listLIZIZ.isEmpty()) {
            return false;
        }
        return !c921890ZzM.LIZIZ().contains(tabUniqueLabel);
    }
}
