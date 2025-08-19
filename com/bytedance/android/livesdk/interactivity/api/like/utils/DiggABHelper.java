package com.bytedance.android.livesdk.interactivity.api.like.utils;

import X.C022D;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.interactivity.DiggOptConfig;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class DiggABHelper {
    public static final boolean LIZ;
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;
    public static final boolean LJ;
    public static final int LJFF;

    public static DiggOptConfig LIZ() {
        Object value = LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (DiggOptConfig) value;
    }

    static {
        Boolean value = new SSettingKey<Boolean>() { // from class: X.0OqS
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        LIZ = value.booleanValue();
        LIZIZ = C022D.LIZ(AFLambdaS320S0000000_22.get$arr$(498));
        LIZJ = C022D.LIZ(AFLambdaS330S0000000_32.get$arr$(251));
        LIZLLL = C022D.LIZ(AFLambdaS312S0000000_15.get$arr$(140));
        Boolean value2 = new SettingKey<Boolean>() { // from class: X.0828
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        LJ = value2.booleanValue();
        Integer value3 = new SettingKey<Integer>() { // from class: X.04Vq
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        LJFF = value3.intValue();
    }
}
