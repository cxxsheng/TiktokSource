package X;

import com.bytedance.android.livelinksdk.model.Config;
import com.bytedance.android.livesdk.revenue.service.livecore.IInteractModeEnumParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P5b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C643320P5b {
    public static C643330P5c LIZ(Config.InteractMode mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        if (mode == Config.InteractMode.MULTI_ANCHOR) {
            return LIZIZ(IInteractModeEnumParam.MULTI_ANCHOR);
        }
        if (mode == Config.InteractMode.PK) {
            return LIZIZ(IInteractModeEnumParam.PK);
        }
        if (mode == Config.InteractMode.GAME_AUDIO) {
            return LIZIZ(IInteractModeEnumParam.GAME_AUDIO);
        }
        if (mode == Config.InteractMode.NORMAL) {
            return LIZIZ(IInteractModeEnumParam.NORMAL);
        }
        return null;
    }

    public static C643330P5c LIZIZ(IInteractModeEnumParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        if (param == IInteractModeEnumParam.MULTI_ANCHOR) {
            return C643330P5c.b;
        }
        if (param == IInteractModeEnumParam.PK) {
            return C643330P5c.c;
        }
        if (param == IInteractModeEnumParam.GAME_AUDIO) {
            return C643330P5c.d;
        }
        if (param == IInteractModeEnumParam.NORMAL) {
            return C643330P5c.e;
        }
        return null;
    }
}
