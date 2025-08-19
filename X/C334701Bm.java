package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("player_setting_enable_setting_cache")
/* renamed from: X.01Bm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C334701Bm extends AbstractC392601Xt {
    public static final C334701Bm LIZ = new C334701Bm();

    @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public final String kevaKey() {
        return "player_setting_enable_setting_cache";
    }

    @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public final Integer abValue() {
        int intValue = 1;
        if (!C2319031FjG.LJ()) {
            intValue = ABManager.getInstance().getIntValue(true, "player_setting_enable_setting_cache", 31744, 0);
        }
        return Integer.valueOf(intValue);
    }
}
