package com.bytedance.android.livesdk.chatroom.vs_host;

import X.C09RG;
import X.C09T9;
import X.C930870aDq;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.log.model.LiveVSLog;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class VSHostFlexModelInitializer {
    public VSHostFlexModelInitializer() {
        C930870aDq c930870aDq = LiveVSLog.p;
        Boolean value = new SettingKey<Boolean>() { // from class: com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_VS_USE_STREAM_ORIENTATION
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        boolean zBooleanValue = value.booleanValue();
        c930870aDq.getClass();
        LiveVSLog.q = zBooleanValue;
        C09T9.LIZ("modelx");
        C09RG.LJ.LIZIZ();
    }
}
