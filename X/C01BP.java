package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("player_ab_mdl_init_async")
/* renamed from: X.01BP, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01BP extends AbstractC392601Xt {
    public static final C01BP LIZ = new C01BP();

    @Group("MDL异步")
    public static final int LIZIZ = 1;

    @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public final String kevaKey() {
        return "player_ab_mdl_init_async";
    }

    @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public final Integer abValue() {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "player_ab_mdl_init_async", 31744, 0));
    }
}
