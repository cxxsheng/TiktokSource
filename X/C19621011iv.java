package X;

import com.bytedance.android.gamecp.common.model.GameStageType;

/* renamed from: X.11iv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19621011iv {
    public static GameStageType LIZ(Integer num) {
        for (GameStageType gameStageType : GameStageType.values()) {
            int type = gameStageType.getType();
            if (num != null && type == num.intValue()) {
                return gameStageType;
            }
        }
        return GameStageType.NONE;
    }
}
