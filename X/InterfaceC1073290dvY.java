package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.0dvY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public interface InterfaceC1073290dvY {
    void LJJLIIIJJI(String str, String str2);

    void LLILZIL(String str);

    void LLJJIII(Aweme aweme, boolean z);

    void LLLIZZ(Comment comment, String str);

    void LLLLJI(String str);

    void e0(int i, String str, Boolean bool, String str2);

    int getAwemePosition(String str);

    String getEnterFrom(boolean z);

    String getEventType();

    Fragment getFragment();

    String getKeyword();

    AbstractC1023460cdB<?, ?> getModel();

    Boolean isPlaying();

    boolean isViewValid();

    String o2();

    void pauseVideo();

    void resumeVideo();

    SearchMixFeed x(String str);
}
