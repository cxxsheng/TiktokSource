package X;

import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.nita.api.NitaSchdulerType;
import com.bytedance.nita.view.NitaViewFactory;
import com.ss.android.ugc.aweme.xtab.newtab.preload.LiveTabChannelNitaViewInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aJ1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C934080aJ1 extends AbsGlobalNitaView {
    public final LiveTabChannelNitaViewInfo a;

    @Override // com.bytedance.nita.api.INitaView
    public final NitaSchdulerType schdulerType() {
        return NitaSchdulerType.AT_ONCE;
    }

    @Override // com.bytedance.nita.api.INitaView
    public final int theme() {
        return this.a.getTheme();
    }

    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
    public final NitaViewFactory viewFactory() {
        return C1BGI.LIZ(C934170aJA.LIZ);
    }

    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
    public final String viewTag() {
        return this.a.getViewTag();
    }

    @Override // com.bytedance.nita.api.INitaView
    public final int[] layoutResIds() {
        return new int[]{this.a.getResId()};
    }

    public C934080aJ1(LiveTabChannelNitaViewInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.a = info;
    }
}
