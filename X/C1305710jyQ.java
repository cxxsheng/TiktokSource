package X;

import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.nita.api.NitaSchdulerType;
import com.bytedance.nita.view.NitaFullInflaterFactory;
import com.bytedance.nita.view.NitaViewFactory;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.teen.common.settings.TeenColdLaunchPreloadExp;

/* renamed from: X.0jyQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1305710jyQ extends AbsGlobalNitaView {
    @Override // com.bytedance.nita.api.INitaView
    public final int theme() {
        return 0;
    }

    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
    public final String viewTag() {
        return "TeenCommonFeedNitaView";
    }

    @Override // com.bytedance.nita.api.INitaView
    public final NitaSchdulerType schdulerType() {
        return NitaSchdulerType.AT_ONCE;
    }

    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
    public final NitaViewFactory viewFactory() {
        return NitaFullInflaterFactory.INSTANCE;
    }

    @Override // com.bytedance.nita.api.INitaView
    public final int[] layoutResIds() {
        if (TeenColdLaunchPreloadExp.LIZ().LIZ()) {
            return new int[]{R.layout.__res_0x7f0d3652};
        }
        return new int[]{R.layout.__res_0x7f0d3652, R.layout.__res_0x7f0d3652};
    }
}
