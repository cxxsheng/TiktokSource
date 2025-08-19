package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("player_launch_ab_from_keva")
/* renamed from: X.01GB, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01GB extends AbstractC392501Xs {
    public static final C01GB LIZ = new C01GB();

    @Group("开启")
    public static final boolean LIZIZ = true;

    @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public final String kevaKey() {
        return "player_launch_ab_from_keva";
    }

    @Override // com.ss.android.ugc.aweme.player.ab.LaunchOpt
    public final Boolean abValue() {
        boolean booleanValue;
        if (C2319031FjG.LJ()) {
            booleanValue = LIZIZ;
        } else {
            booleanValue = ABManager.getInstance().getBooleanValue(true, "player_launch_ab_from_keva", 31744, false);
        }
        return Boolean.valueOf(booleanValue);
    }
}
