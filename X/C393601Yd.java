package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.player.ab.PlayerLaunchOpt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@ABKey("player_best_codec_name_opt")
/* renamed from: X.01Yd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C393601Yd extends AbstractC392601Xt {
    public static final C393601Yd LIZ = new C393601Yd();

    @Group("MediaCodec读取优化")
    public static final int LIZIZ = 1;

    @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public final String kevaKey() {
        return "player_best_codec_name_opt";
    }

    @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public final Integer abValue() {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "player_best_codec_name_opt", 31744, 0));
    }

    public static String LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("player_best_codec_name_opt_");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    @JvmStatic
    public static final void LIZIZ(String codecType) {
        Intrinsics.checkNotNullParameter(codecType, "codecType");
        if (LIZ.getValue().intValue() == LIZIZ) {
            PlayerLaunchOpt.LIZJ().erase(LIZ(codecType));
        }
    }

    @JvmStatic
    public static final String LIZJ(String str) {
        if (str == null || LIZ.getValue().intValue() != LIZIZ) {
            return null;
        }
        return PlayerLaunchOpt.LIZJ().getString(LIZ(str), null);
    }

    @JvmStatic
    public static final void LIZLLL(String codecType, String codecName) {
        Intrinsics.checkNotNullParameter(codecType, "codecType");
        Intrinsics.checkNotNullParameter(codecName, "codecName");
        if (LIZ.getValue().intValue() == LIZIZ) {
            PlayerLaunchOpt.LIZJ().storeString(LIZ(codecType), codecName);
        }
    }
}
