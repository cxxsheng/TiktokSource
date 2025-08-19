package X;

import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import com.bytedance.android.live.effect.utils.LiveBeautyLogger;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nJi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1434230nJi {
    @JvmStatic
    public static void LIZ(LiveEffectContextFactoryDelegate$Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (!LiveEffectSettings.LIVE_ENABLE_STICKER_BEAUTY_TEMPLATE.getValue().booleanValue()) {
            return;
        }
        InterfaceC1432320nGd.LJFF.LIZJ(type, -1);
        LiveBeautyLogger.LIZJ();
    }
}
