package X;

import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectScene;
import com.bytedance.android.live.effect.sticker.presenter.LiveEffectAigcTaskManager;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0n59, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1425200n59 implements InterfaceC1424630n4E {
    @Override // X.InterfaceC1424630n4E
    public final void LIZ(C1425210n5A chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        List<String> list = LiveEffectContext.LJII;
        LiveEffectAigcTaskManager liveEffectAigcTaskManagerLIZJ = C1435400nLb.LIZ(chain.LIZIZ).LIZIZ().LIZJ();
        Intrinsics.checkNotNullExpressionValue(liveEffectAigcTaskManagerLIZJ, "getLiveEffectAigcTaskManager(...)");
        boolean zIsAigcSticker = chain.LJ.isAigcSticker();
        boolean z = true;
        if (!(!liveEffectAigcTaskManagerLIZJ.LJIIJ(chain.LJ.getId()).isEmpty()) || !liveEffectAigcTaskManagerLIZJ.LJIIIIZZ(chain.LJ.getId())) {
            z = false;
        }
        if (chain.LIZJ == LiveEffectScene.Live && zIsAigcSticker && !z) {
            ToastUtil.centerToast(R.string.__res_0x7f1195b7);
            chain.LJIIIIZZ = false;
        } else {
            chain.LIZ();
        }
    }
}
