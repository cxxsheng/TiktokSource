package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.common.utility.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: X.10ry, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19422310ry extends ViewModel {
    public static final /* synthetic */ int c = 0;
    public final Set<String> a = new LinkedHashSet();
    public boolean b;

    public C19422310ry() {
        new LinkedHashSet();
    }

    public final boolean Yk1(Aweme aweme) {
        String storyWrappedAwemeId;
        if (aweme == null || (storyWrappedAwemeId = aweme.getStoryWrappedAwemeId()) == null) {
            storyWrappedAwemeId = "";
        }
        if (storyWrappedAwemeId.length() > 0 && this.a.contains(storyWrappedAwemeId)) {
            return true;
        }
        return false;
    }

    public final void Zk1(Aweme aweme) {
        String nickname;
        String aid;
        String storyWrappedAwemeId;
        User author;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAwemeGroupInteractionBtnHide, name=");
        String storyWrappedAwemeId2 = null;
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        sb.append(", aid=");
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(", groupid=");
        if (aweme != null) {
            storyWrappedAwemeId2 = aweme.getStoryWrappedAwemeId();
        }
        sb.append(storyWrappedAwemeId2);
        Logger.i("feed_follow_btn_log", StringBuilderCache.release(sb));
        if (aweme == null || (storyWrappedAwemeId = aweme.getStoryWrappedAwemeId()) == null) {
            storyWrappedAwemeId = "";
        }
        this.a.remove(storyWrappedAwemeId);
    }
}
