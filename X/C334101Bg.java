package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("simkit_player_type")
/* renamed from: X.01Bg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C334101Bg extends AbstractC392601Xt {
    public static final C334101Bg LIZ = new C334101Bg();

    @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public final String kevaKey() {
        return "keva_simkit_player_type";
    }

    @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public final Integer abValue() {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "simkit_player_type", 31744, 0));
    }
}
