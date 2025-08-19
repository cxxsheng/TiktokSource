package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.arch.widgets.base.WidgetManager;
import com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.ui.BaseFeedPlayerView;

/* renamed from: X.0t02, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public interface InterfaceC1652670t02 {
    void LIZ();

    void LIZIZ(VideoItemParams videoItemParams);

    void LIZJ(Fragment fragment);

    void LIZLLL(boolean z);

    void LJ(BaseFeedPlayerView baseFeedPlayerView);

    boolean LJFF();

    void LJI(C1318760kJT c1318760kJT, WidgetManager widgetManager);

    void bind(Aweme aweme);

    void bind(Aweme aweme, int i);

    void doAdaptation();

    void enterDislikeMode(boolean z);

    IFeedViewHolder getCurrentViewHolder();

    IFeedPlayerView getFeedPlayerView();

    IFeedViewHolder getViewHolderByAwemeId(String str);

    int getViewHolderType();

    Aweme getWrappedOriginalAweme();

    void handlePageResume();

    void onDestroyView();

    void onHolderPause(int i);

    void onHolderResume(int i);

    void onInstantiateItem();

    void onPageSelected();

    void onPause();

    void onResume();

    void onViewHolderSelected(int i);

    void onViewHolderUnSelected();

    void openCleanMode(boolean z);

    void privateFeedSuccess(C1672530tW4 c1672530tW4);

    void unBind();
}
