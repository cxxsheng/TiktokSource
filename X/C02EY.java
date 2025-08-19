package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("player_jato_boost_min_interval")
/* renamed from: X.02EY, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02EY extends C02ER {
    public static final C02EY LIZ = new C02EY();

    @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public final String kevaKey() {
        return "keva_player_jato_boost_min_interval";
    }

    @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public final Long abValue() {
        return Long.valueOf(ABManager.getInstance().getLongValue(true, "player_jato_boost_min_interval", 31744, 500L));
    }
}
