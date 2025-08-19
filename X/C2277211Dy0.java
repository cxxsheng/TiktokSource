package X;

import com.bytedance.android.format.model.FormatLivePlayInfo;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dy0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2277211Dy0 {
    public static final HashMap<String, FormatLivePlayInfo> LIZ = new HashMap<>();

    public static FormatLivePlayInfo LIZ(String playId) {
        Intrinsics.checkNotNullParameter(playId, "playId");
        return LIZ.get(playId);
    }

    public static void LIZIZ(String playId, FormatLivePlayInfo playInfo) {
        Intrinsics.checkNotNullParameter(playId, "playId");
        Intrinsics.checkNotNullParameter(playInfo, "playInfo");
        LIZ.put(playId, playInfo);
    }
}
