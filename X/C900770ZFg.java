package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.framework.ITabFeed;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.search.smart.api.IFeatureCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZFg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C900770ZFg implements ITabFeed {
    public static final C900770ZFg a = new C900770ZFg();

    @Override // com.ss.android.ugc.aweme.framework.ITabFeed
    public final TabFeedModel Ig() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.framework.ITabFeed
    public final boolean mD() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.framework.ITabFeed
    public final void n() {
    }

    @Override // com.ss.android.ugc.aweme.framework.ITabFeed, com.ss.android.ugc.aweme.search.smart.api.ITabFeatureCenterProvider
    public final IFeatureCenter getTabFeatureCenter(String str) {
        return ITabFeed.DefaultImpls.getTabFeatureCenter(this, str);
    }

    @Override // com.ss.android.ugc.aweme.framework.ITabFeed
    public final void z5(TabFeedModel tabFeedModel) {
        Intrinsics.checkNotNullParameter(tabFeedModel, "tabFeedModel");
    }

    @Override // com.ss.android.ugc.aweme.framework.ITabFeed, com.ss.android.ugc.aweme.search.smart.api.ITabFeatureCenterProvider
    public final void createTabFeatureCenter(String str, FragmentActivity fragmentActivity) {
        ITabFeed.DefaultImpls.createTabFeatureCenter(this, str, fragmentActivity);
    }
}
