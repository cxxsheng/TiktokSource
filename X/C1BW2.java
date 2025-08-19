package X;

import com.bytedance.nita.view.NitaViewFactory;
import com.ss.android.ugc.aweme.homepage.tab.ui.bottom.MainBottomTabViewNew;

/* renamed from: X.1BW2, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BW2 extends C1BGJ {
    public MainBottomTabViewNew a;

    @Override // com.bytedance.nita.api.INitaView
    public final int[] layoutResIds() {
        return new int[]{0};
    }

    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
    public final String viewTag() {
        return "HomeBottomTabContainerNitaView";
    }

    @Override // X.C1BGJ, com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
    public final NitaViewFactory viewFactory() {
        return C1BVK.LIZ;
    }
}
