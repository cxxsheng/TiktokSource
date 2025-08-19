package X;

import com.bytedance.android.livesdk.gift.platform.business.config.DiamondConfig;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;

/* renamed from: X.0ssm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1648170ssm {
    public static DiamondConfig LIZ;

    public static final String LIZ(Long l, boolean z) {
        if (l == null) {
            return null;
        }
        DiamondConfig diamondConfig = LIZ;
        if (diamondConfig == null) {
            C781420UeH c781420UeHLIZ = C1644670sn8.LIZ();
            GiftConfigKey giftConfigKey = GiftConfigKey.KEY_GIFT_DIALOG_DIAMOND;
            Lazy<DiamondConfig> lazy = DiamondConfig.LIZJ;
            diamondConfig = (DiamondConfig) c781420UeHLIZ.LIZJ(giftConfigKey, C774580UJx.LIZ());
        }
        if (C1646450sq0.LJIIJ().LIZ() && l.longValue() > C1646450sq0.LJIIJ().LIZIZ() && z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1646450sq0.LJIIJ().LIZIZ());
            sb.append(' ');
            sb.append(diamondConfig.LIZIZ);
            sb.append('+');
            return StringBuilderCache.release(sb);
        }
        if (l.longValue() > 0) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(l);
            sb2.append(' ');
            sb2.append(diamondConfig.LIZIZ);
            return StringBuilderCache.release(sb2);
        }
        return C1621630sBy.LJJIII(R.string.__res_0x7f11a156);
    }
}
