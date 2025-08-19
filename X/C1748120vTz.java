package X;

import android.graphics.Rect;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vTz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1748120vTz {
    public static final Keva LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("bubble_detail_info", 1);

    public static String LIZIZ(boolean z) {
        return z ? ProfileManager.VERSION : "0";
    }

    public static String LIZLLL(String bubbleId) {
        Intrinsics.checkNotNullParameter(bubbleId, "bubbleId");
        String string = LIZ.getString(LIZJ(bubbleId, "", "tc"), "");
        if (string == null) {
            return "";
        }
        return string;
    }

    public static Rect LIZ(String bubbleId, boolean z) {
        Intrinsics.checkNotNullParameter(bubbleId, "bubbleId");
        String strLIZIZ = LIZIZ(z);
        Keva keva = LIZ;
        if (keva.getInt(LIZJ(bubbleId, strLIZIZ, "lfp"), UserPublishActiveness.INVALID_VALUE) != Integer.MAX_VALUE && keva.getInt(LIZJ(bubbleId, strLIZIZ, "rtp"), UserPublishActiveness.INVALID_VALUE) != Integer.MAX_VALUE && keva.getInt(LIZJ(bubbleId, strLIZIZ, "ttp"), UserPublishActiveness.INVALID_VALUE) != Integer.MAX_VALUE && keva.getInt(LIZJ(bubbleId, strLIZIZ, "btp"), UserPublishActiveness.INVALID_VALUE) != Integer.MAX_VALUE) {
            return new Rect(keva.getInt(LIZJ(bubbleId, strLIZIZ, "lfp"), UserPublishActiveness.INVALID_VALUE), keva.getInt(LIZJ(bubbleId, strLIZIZ, "ttp"), UserPublishActiveness.INVALID_VALUE), keva.getInt(LIZJ(bubbleId, strLIZIZ, "rtp"), UserPublishActiveness.INVALID_VALUE), keva.getInt(LIZJ(bubbleId, strLIZIZ, "btp"), UserPublishActiveness.INVALID_VALUE));
        }
        return null;
    }

    public static String LIZJ(String str, String str2, String str3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(str2);
        sb.append('_');
        sb.append(str3);
        return StringBuilderCache.release(sb);
    }

    public static void LJ(String bubbleId, boolean z, Rect info) {
        Intrinsics.checkNotNullParameter(bubbleId, "bubbleId");
        Intrinsics.checkNotNullParameter(info, "info");
        String strLIZIZ = LIZIZ(z);
        int i = info.left;
        Keva keva = LIZ;
        keva.storeInt(LIZJ(bubbleId, strLIZIZ, "lfp"), i);
        keva.storeInt(LIZJ(bubbleId, strLIZIZ, "ttp"), info.top);
        keva.storeInt(LIZJ(bubbleId, strLIZIZ, "rtp"), info.right);
        keva.storeInt(LIZJ(bubbleId, strLIZIZ, "btp"), info.bottom);
    }
}
