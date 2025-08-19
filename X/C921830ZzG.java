package X;

import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.StringsKt__StringsKt;

@ABKey("live_preview_enter_smooth_animation_v2_other")
/* renamed from: X.0ZzG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C921830ZzG {
    public static final C921930ZzQ LIZ;

    static {
        C921930ZzQ c921930ZzQ = new C921930ZzQ();
        C921930ZzQ c921930ZzQ2 = (C921930ZzQ) ABManager.getInstance().getValueSafely(true, "live_preview_enter_smooth_animation_v2_other", 31744, C921930ZzQ.class, c921930ZzQ);
        if (c921930ZzQ2 != null) {
            c921930ZzQ = c921930ZzQ2;
        }
        LIZ = c921930ZzQ;
    }

    public static boolean LIZ(ILivePlayerClient iLivePlayerClient, String str) {
        List listSplit$default;
        Pair<Integer, Integer> videoSize;
        C921930ZzQ c921930ZzQ = LIZ;
        String strLIZJ = c921930ZzQ.LIZJ();
        if (strLIZJ != null) {
            listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strLIZJ, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
        } else {
            listSplit$default = null;
        }
        if ((iLivePlayerClient == null || (videoSize = iLivePlayerClient.getVideoSize()) == null || videoSize.getFirst().intValue() <= 0 || videoSize.getSecond().intValue() <= 0 || videoSize.getFirst().intValue() <= videoSize.getSecond().intValue() || c921930ZzQ.LIZIZ()) && listSplit$default != null && !CollectionsKt___CollectionsKt.contains(listSplit$default, str)) {
            return true;
        }
        return false;
    }
}
