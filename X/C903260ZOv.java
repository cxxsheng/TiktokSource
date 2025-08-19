package X;

import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.livesdk.chatroom.gamestickerv2.GameStickerSetting;
import com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameRoomStickerSize;
import com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameStickerInfo;
import com.bytedance.android.livesdkapi.gamestickerv2.config.SizeMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZOv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C903260ZOv {
    public static final C903260ZOv LIZ = new C903260ZOv();

    public static Pair LIZJ(GameRoomStickerSize gameRoomStickerSize) {
        if (gameRoomStickerSize.getWidth() == 0) {
            return new Pair(-1, Integer.valueOf(C1621630sBy.LIZJ(gameRoomStickerSize.getHeight())));
        }
        return new Pair(-1, Integer.valueOf((int) (((ScreenUtils.getPortraitWidth() * gameRoomStickerSize.getHeight()) * 1.0f) / gameRoomStickerSize.getWidth())));
    }

    public final Pair<Integer, Integer> LIZ(GameStickerInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        GameRoomStickerSize gameRoomStickerSize = info.LIZLLL;
        int i = C903250ZOu.LIZ[GameStickerSetting.LIZ.LJFF(info).ordinal()];
        if (i != 1) {
            if (i != 2) {
                return LIZJ(gameRoomStickerSize);
            }
            return new Pair<>(-1, Integer.valueOf(C1621630sBy.LIZJ(gameRoomStickerSize.getHeight())));
        }
        return LIZJ(gameRoomStickerSize);
    }

    public final Pair LIZIZ(C903220ZOr c903220ZOr, int i) {
        int i2;
        if (c903220ZOr != null && c903220ZOr.LIZJ > 0) {
            try {
                int i3 = c903220ZOr.LIZ;
                SizeMode sizeMode = SizeMode.AUTO;
                if (i3 == sizeMode.ordinal() || c903220ZOr.LIZ == SizeMode.FIXED.ordinal()) {
                    int i4 = c903220ZOr.LIZ;
                    if (i4 == SizeMode.FIXED.ordinal()) {
                        return new Pair(-1, Integer.valueOf(C1621630sBy.LIZJ(c903220ZOr.LIZJ)));
                    }
                    if (i4 != sizeMode.ordinal() || (i2 = c903220ZOr.LIZIZ) <= 0) {
                        return null;
                    }
                    return new Pair(-1, Integer.valueOf((int) (((i * c903220ZOr.LIZJ) * 1.0f) / i2)));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.gamestickerv2.PortraitLayoutCalculator", "cal2", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }
}
