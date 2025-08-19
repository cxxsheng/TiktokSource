package X;

import com.bytedance.android.live.core.setting.SettingKey;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04PQ, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C04PQ {
    public static final boolean LIZ;
    public static final List<Long> LIZIZ;

    static {
        Boolean value = new SettingKey<Boolean>() { // from class: com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_ENABLE_XSECONDS_LOG
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        LIZ = value.booleanValue();
        LIZIZ = (List) new SettingKey<List<? extends Long>>() { // from class: com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_WATCH_XSECONDS_LOG_CONFIG
            {
                new ArrayList();
                new ArrayList();
            }
        }.getValue();
    }
}
