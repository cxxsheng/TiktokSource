package X;

import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.ttm.player.MediaPlayer;
import java.util.HashMap;

/* renamed from: X.0hlx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1221100hlx {
    public static final boolean LIZ;
    public static final HashMap<String, Integer> LIZIZ;

    static {
        boolean z = C209600kd.LIZ;
        LIZ = C209600kd.LIZ;
        HashMap<String, Integer> map = new HashMap<>(24);
        LIZIZ = map;
        map.put("com.ss.android.ugc.aweme.comment.ui.CommentListPageFragment", 32);
        map.put("com.ss.android.ugc.aweme.comment.keyboard.fragment.PortraitKeyboardFragment", 62);
        map.put("com.ss.android.ugc.aweme.comment.ui.CommentInputFragment", 30);
        map.put("com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment", Integer.valueOf(ReportExperiment.MASK_REPORT));
        map.put("com.ss.android.ugc.aweme.comment.ui.CommentListFragment", 52);
        map.put("com.ss.android.ugc.aweme.discover.ui.SearchResultFragment", 54);
        map.put("com.ss.android.ugc.aweme.discover.ui.SearchContainerFragment", 24);
        map.put("com.ss.android.ugc.aweme.detail.ui.DetailPageFragment", Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));
        map.put("com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.TabSearchModuleFeedFragment", 28);
        map.put("com.ss.android.ugc.aweme.feed.ui.FeedRecommendFragment", 600);
        map.put("com.ss.android.ugc.aweme.main.MainFragment", 52);
        map.put("com.ss.android.ugc.aweme.main.MainPageFragment", 62);
        map.put("com.ss.android.ugc.aweme.feed.ui.FeedFollowFragment", 512);
        map.put("com.ss.android.ugc.aweme.feed.plato.common.fullfeed.template.FullScreenFeedFragment", Integer.valueOf(CameraPositionSearchWaitTime.DEFAULT));
        map.put("com.ss.android.ugc.aweme.container.c2.c2_impl.NearbyC2Fragment", 47);
        map.put("com.bytedance.android.livesdk.chatroom.interact.AudiencePortraitInteractionFragment", Integer.valueOf(LivePhotoEditExperiments.DEFAULT));
        map.put("com.bytedance.android.livesdk.chatroom.LivePlayFragment", 60);
        map.put("com.bytedance.android.livesdk.drawer.LiveDrawerDialog", 37);
    }
}
