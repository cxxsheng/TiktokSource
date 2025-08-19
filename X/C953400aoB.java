package X;

import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0aoB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C953400aoB {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ() {
        return Intrinsics.areEqual(new SettingKey<Boolean>() { // from class: X.0aoC
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue(), Boolean.TRUE);
    }

    public static int LIZ() {
        if (PadConfigUtils.LIZJ()) {
            return UtilityKotlinExtentionsKt.LJIIJ(375);
        }
        return RangesKt___RangesKt.coerceAtMost(C1621630sBy.LJJI(), C1621630sBy.LJIL());
    }
}
