package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("simplayer_player_kit_pre_create_player")
/* renamed from: X.01Bk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C334501Bk extends AbstractC392601Xt {
    public static final C334501Bk LIZ = new C334501Bk();

    @Group("开启")
    public static final int LIZIZ = 1;

    @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public final String kevaKey() {
        return "simplayer_player_kit_pre_create_player";
    }

    @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public final Integer abValue() {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "simplayer_player_kit_pre_create_player", 31744, 0));
    }
}
