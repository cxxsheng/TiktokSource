package X;

import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.comment.model.IMFastChatEmoji;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.im.feedguide.friendinteraction.FriendFeedImInteractionPresenter;
import com.ss.android.ugc.aweme.im.feedguide.friendinteraction.ui.FriendFeedEmojiBar;
import com.ss.android.ugc.aweme.social.at.MentionEditText;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e62, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1079790e62 {
    public MentionEditText LIZ;
    public FriendFeedEmojiBar LIZIZ;
    public IMFastChatEmoji LIZJ;
    public int LIZLLL;
    public float LJ = TypedValue.applyDimension(1, 48, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
    public String LJFF;
    public final /* synthetic */ FriendFeedImInteractionPresenter LJI;

    public C1079790e62(FriendFeedImInteractionPresenter friendFeedImInteractionPresenter) {
        this.LJI = friendFeedImInteractionPresenter;
    }

    public final Map<String, String> LIZ(boolean z) {
        Aweme aweme;
        Object obj;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.LJI.getClass();
        linkedHashMap.put("enter_method", "click_fast_interaction");
        String eventType = this.LJI.videoItemParams.getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        linkedHashMap.put("enter_from", eventType);
        VideoItemParams videoItemParams = this.LJI.videoItemParams;
        Aweme aweme2 = null;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        boolean zLJJJZ = C21629519e6.LJJJZ(aweme);
        String str = ProfileManager.VERSION;
        if (!zLJJJZ) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_new_story", obj);
        VideoItemParams videoItemParams2 = this.LJI.videoItemParams;
        if (videoItemParams2 != null) {
            aweme2 = videoItemParams2.getAweme();
        }
        if (!C21629519e6.LJJIL(aweme2)) {
            str = "0";
        }
        linkedHashMap.put("is_moment", str);
        String eventType2 = this.LJI.videoItemParams.getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType2, "getEventType(...)");
        linkedHashMap.put("enter_from", eventType2);
        linkedHashMap.put("postscript_type", "fast_interaction");
        if (z) {
            linkedHashMap.put("share_success_right_tip", "see");
        }
        linkedHashMap.put("light_interaction_type", "ref_message");
        return linkedHashMap;
    }
}
