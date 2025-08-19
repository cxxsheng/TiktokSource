package X;

import com.bytedance.android.livesdk.gift.platform.business.config.DiamondConfig;
import com.bytedance.android.livesdk.utils.LiveCoinConfigUtils;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0UJx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C774580UJx {
    @JvmStatic
    public static DiamondConfig LIZ() {
        C21201417rF.LIZ.getClass();
        if (((Boolean) C21201417rF.LJIJ.getValue()).booleanValue()) {
            return DiamondConfig.LIZJ.getValue();
        }
        LiveCoinConfigUtils liveCoinConfigUtils = LiveCoinConfigUtils.INSTANCE;
        return new DiamondConfig(liveCoinConfigUtils.getCoinIconImage(), liveCoinConfigUtils.getCurrencyDesc(), liveCoinConfigUtils.getCurrency(), "");
    }
}
