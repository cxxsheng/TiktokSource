package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("player_init_task_opt")
/* renamed from: X.01Bl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C334601Bl extends AbstractC392601Xt {
    public static final C334601Bl LIZ = new C334601Bl();

    @Group("播放任务初始化位置调整")
    public static final int LIZIZ = 1;

    @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public final String kevaKey() {
        return "keva_player_init_task_opt";
    }

    @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public final Integer abValue() {
        return Integer.valueOf(ABManager.getInstance().getIntValue(true, "player_init_task_opt", 31744, 0));
    }
}
