package X;

import com.bytedance.android.live.core.setting.LiveInfraSettingKeys;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.072Z, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C072Z {
    public static final int LIZ;

    static {
        Integer value = LiveInfraSettingKeys.LIVE_END_ROOM_OPT.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        LIZ = value.intValue();
    }
}
