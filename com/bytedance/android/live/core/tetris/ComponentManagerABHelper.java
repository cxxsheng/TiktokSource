package com.bytedance.android.live.core.tetris;

import com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.config.LiveComponentManagerV2Config;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;

/* loaded from: classes34.dex */
public final class ComponentManagerABHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(13));

    public static boolean LIZ() {
        return LJ().getEnable();
    }

    public static LiveComponentManagerV2Config LJ() {
        return (LiveComponentManagerV2Config) LIZ.getValue();
    }

    public static boolean LIZIZ() {
        if (LIZ() && LJ().LIZJ()) {
            return true;
        }
        return false;
    }

    public static boolean LIZJ() {
        if (LIZ() && LJ().getEnableRoomSceneMerge()) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL() {
        if (LIZ() && LJ().getEnableRoomSceneScheduler()) {
            return true;
        }
        return false;
    }
}
