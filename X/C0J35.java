package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.minigame.merge.miniapp.game.health.AntiAddictionMgr;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0J35, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J35 implements C0J3Z {
    public final BdpAppContext LIZ;
    public final AntiAddictionMgr LIZIZ;
    public int LIZJ;

    public C0J35(AntiAddictionMgr antiAddictionMgr, C484670Iso mApp) {
        Intrinsics.checkNotNullParameter(mApp, "mApp");
        this.LIZ = mApp;
        this.LIZIZ = antiAddictionMgr;
        this.LIZJ = -1;
    }
}
