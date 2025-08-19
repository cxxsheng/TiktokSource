package X;

import android.view.View;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.helper.AbsMultiScreenHelper;
import com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.helper.MultiScreenHelperManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1Dg3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2266081Dg3 extends AbsMultiScreenHelper {
    public final C2266031Dfy LJFF;

    @Override // com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.helper.AbsMultiScreenHelper, X.InterfaceC2266101Dg5
    public final void LIZ() {
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.helper.AbsMultiScreenHelper, X.InterfaceC2266101Dg5
    public final void LJI(boolean z) {
        if (z) {
            this.LJFF.reset();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2266081Dg3(MultiScreenHelperManager manager) {
        super(manager);
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.LJFF = new C2266031Dfy(this);
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.helper.AbsMultiScreenHelper, X.InterfaceC2266101Dg5
    public final void onDrawerOpened(View drawerView) {
        final VerticalViewPager viewPager;
        Intrinsics.checkNotNullParameter(drawerView, "drawerView");
        BaseListFragmentPanel baseListFragmentPanelLIZJ = C21600419Yp.LIZJ(this.LIZ.LIZ);
        if (baseListFragmentPanelLIZJ != null && (viewPager = baseListFragmentPanelLIZJ.getViewPager()) != null) {
            TimonTransmit.android_view_View_post(viewPager, new Runnable() { // from class: X.1Dg6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJFF.reset();
                    viewPager.LJJIJIL(this.a.LJFF);
                    viewPager.LJFF(this.a.LJFF);
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.multi_screen.multi_screen.base.helper.AbsMultiScreenHelper, X.InterfaceC2266101Dg5
    public final void LIZJ(View drawerView, boolean z) {
        final VerticalViewPager viewPager;
        Intrinsics.checkNotNullParameter(drawerView, "drawerView");
        BaseListFragmentPanel baseListFragmentPanelLIZJ = C21600419Yp.LIZJ(this.LIZ.LIZ);
        if (baseListFragmentPanelLIZJ != null && (viewPager = baseListFragmentPanelLIZJ.getViewPager()) != null) {
            TimonTransmit.android_view_View_post(viewPager, new Runnable() { // from class: X.1Dg7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJFF.reset();
                    viewPager.LJJIJIL(this.a.LJFF);
                }
            });
        }
    }
}
