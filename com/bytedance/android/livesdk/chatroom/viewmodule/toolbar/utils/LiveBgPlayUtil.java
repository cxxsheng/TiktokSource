package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.utils;

import X.C912650ZkS;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveBgPlayUtil {
    public static final Lazy LIZ;
    public static boolean LIZIZ;

    public static C912650ZkS LIZ() {
        C912650ZkS value = new SSettingKey<C912650ZkS>() { // from class: X.0ZkR
            {
                new C912650ZkS();
                new C912650ZkS();
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value;
    }

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(468));
        LIZ = lazy;
        Object value = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        LIZIZ = ((Keva) value).getBoolean("key_keep_playing_switch_config", true);
    }
}
