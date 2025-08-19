package com.bytedance.android.livesdk.config.setting;

import X.C638990Ov8;
import android.os.Build;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class NewStartLiveFragmentConfig {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(134));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(136));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(135));

    public static boolean LIZJ() {
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (((Boolean) value).booleanValue() && Build.VERSION.SDK_INT < 29) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL() {
        if (!C638990Ov8.LIZ.getValue().booleanValue()) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Integer value = new SSettingKey<Integer>() { // from class: X.04VO
        }.getValue();
        Long lLIZ = LivePluginProperties.LJIIIIZZ.LIZ();
        Intrinsics.checkNotNullExpressionValue(lLIZ, "getValue(...)");
        long jLongValue = jCurrentTimeMillis - lLIZ.longValue();
        Intrinsics.checkNotNull(value);
        if (jLongValue < value.intValue() * 86400000) {
            return true;
        }
        Integer value2 = new SSettingKey<Integer>() { // from class: X.04VK
        }.getValue();
        Long lLIZ2 = LivePluginProperties.LJIIIZ.LIZ();
        Intrinsics.checkNotNullExpressionValue(lLIZ2, "getValue(...)");
        long jLongValue2 = jCurrentTimeMillis - lLIZ2.longValue();
        Intrinsics.checkNotNull(value2);
        if (jLongValue2 >= value2.intValue() * 86400000) {
            return false;
        }
        return true;
    }

    public static boolean LIZ(LiveMode liveMode) {
        Object value = LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        if (((Number) value).intValue() > 0) {
            if (liveMode == LiveMode.VIDEO || liveMode == LiveMode.MEDIA || liveMode == null) {
                return true;
            }
            return false;
        }
        return false;
    }
}
