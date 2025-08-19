package X;

import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.nita.api.NitaSchdulerType;
import com.bytedance.nita.view.NitaFullInflaterFactory;
import com.bytedance.nita.view.NitaViewFactory;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2page.impl.experiment.C2NitaPreloadContextOpt;
import com.ss.android.ugc.aweme.inflate.NitaFullInflaterOpt;
import kotlin.Pair;

/* renamed from: X.1BEF, reason: invalid class name */
/* loaded from: classes42.dex */
public abstract class C1BEF extends AbsGlobalNitaView {
    public abstract Pair<Integer, String> LIZ();

    @Override // com.bytedance.nita.api.INitaView
    public final int theme() {
        return R.style.__res_0x7f1200b0;
    }

    @Override // com.bytedance.nita.api.INitaView
    public final NitaSchdulerType schdulerType() {
        return NitaSchdulerType.AT_ONCE;
    }

    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
    public final String viewTag() {
        return LIZ().getSecond();
    }

    @Override // com.bytedance.nita.api.INitaView
    public final int[] layoutResIds() {
        return new int[]{LIZ().getFirst().intValue()};
    }

    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
    public final NitaViewFactory viewFactory() {
        if (C2NitaPreloadContextOpt.LIZ() && NitaFullInflaterOpt.LIZ()) {
            return NitaFullInflaterFactory.INSTANCE;
        }
        return C934180aJB.LIZ;
    }
}
