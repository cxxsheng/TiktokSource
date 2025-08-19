package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("show_live_replay_strategy")
/* renamed from: X.0i6L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1233740i6L {
    public static Integer LIZ;

    @JvmStatic
    public static final int LIZ() {
        if (LIZ == null) {
            LIZ = Integer.valueOf(SettingsManager.getInstance().getIntValue("show_live_replay_strategy", 1));
        }
        Integer num = LIZ;
        if (num == null) {
            return 0;
        }
        Intrinsics.checkNotNull(num, "null cannot be cast to non-null type kotlin.Int");
        return num.intValue();
    }
}
