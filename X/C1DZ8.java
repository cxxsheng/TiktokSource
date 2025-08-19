package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabComponent;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.common.GifMemoryCacheComponent;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.common.PostFilterComponent;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.common.PostPrivateChangeComponent;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.common.PostRemoveStoryComponent;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.common.PostTabDynamicCoverComponent;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.common.PostTabMixComponent;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.common.PostTabScrollOptComponent;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.common.PostTabSeriesComponent;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.common.ProfilePostRunnableComponent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DZ8, reason: invalid class name */
/* loaded from: classes44.dex */
public class C1DZ8 extends AbstractC2244771Cmm {
    @Override // X.AbstractC2244771Cmm
    public void LIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        PostTabComponent postTabComponent = new PostTabComponent();
        LIZJ(postTabComponent);
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        c788130Up6.getClass();
        C788130Up6.LIZ(InterfaceC19307810Yv.class, postTabComponent, fragment);
        LIZJ(new PostPrivateChangeComponent());
        PostTabMixComponent postTabMixComponent = new PostTabMixComponent();
        c788130Up6.getClass();
        C788130Up6.LIZ(InterfaceC2263561Dbz.class, postTabMixComponent, fragment);
        LIZJ(postTabMixComponent);
        LIZJ(new PostTabSeriesComponent());
        PostTabDynamicCoverComponent postTabDynamicCoverComponent = new PostTabDynamicCoverComponent();
        c788130Up6.getClass();
        C788130Up6.LIZ(InterfaceC2248511Cso.class, postTabDynamicCoverComponent, fragment);
        LIZJ(postTabDynamicCoverComponent);
        LIZJ(new PostRemoveStoryComponent());
        LIZJ(new GifMemoryCacheComponent());
        PostFilterComponent postFilterComponent = new PostFilterComponent();
        c788130Up6.getClass();
        C788130Up6.LIZ(InterfaceC2263341Dbd.class, postFilterComponent, fragment);
        LIZJ(postFilterComponent);
        PostTabScrollOptComponent postTabScrollOptComponent = new PostTabScrollOptComponent();
        c788130Up6.getClass();
        C788130Up6.LIZ(InterfaceC2263501Dbt.class, postTabScrollOptComponent, fragment);
        LIZJ(postTabScrollOptComponent);
        ProfilePostRunnableComponent profilePostRunnableComponent = new ProfilePostRunnableComponent();
        c788130Up6.getClass();
        C788130Up6.LIZ(InterfaceC2263511Dbu.class, profilePostRunnableComponent, fragment);
        LIZJ(profilePostRunnableComponent);
    }
}
