package X;

import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QBp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C670500QBp {
    public final LiveEffectContext LIZ;
    public final List<C670530QBs> LIZIZ;

    public final void LIZ() {
        ((ArrayList) this.LIZIZ).clear();
        int i = 0;
        String[] strArr = {C1431860nFt.LJIIIIZZ, C1431860nFt.LJIIJ};
        ILiveEffectComposerManager iLiveEffectComposerManagerLIZ = this.LIZ.LIZ();
        do {
            for (Sticker sticker : iLiveEffectComposerManagerLIZ.getCurrentSticker(strArr[i])) {
                for (C1434790nKc c1434790nKc : sticker.getComposerConfigList()) {
                    Float fLLLZLL = iLiveEffectComposerManagerLIZ.LLLZLL(sticker.getEffectId(), c1434790nKc.LJFF());
                    if (fLLLZLL != null) {
                        ((ArrayList) this.LIZIZ).add(new C670530QBs(sticker, c1434790nKc.LJFF(), fLLLZLL.floatValue()));
                    }
                }
            }
            i++;
        } while (i < 2);
    }

    public C670500QBp(LiveEffectContext effectContext) {
        Intrinsics.checkNotNullParameter(effectContext, "effectContext");
        this.LIZ = effectContext;
        this.LIZIZ = new ArrayList();
    }
}
