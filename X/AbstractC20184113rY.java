package X;

import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.13rY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public abstract class AbstractC20184113rY {
    public InterfaceC882380Ycj LIZ;
    public View LIZIZ;
    public boolean LIZJ;
    public Aweme LIZLLL;
    public ScrollStateObserver LJ;
    public C1AIS LJFF;
    public boolean LJI;

    public final String LIZ() {
        User author;
        String nickname;
        Aweme aweme = this.LIZLLL;
        if (aweme == null || (author = aweme.getAuthor()) == null || (nickname = author.getNickname()) == null) {
            return "";
        }
        return nickname;
    }
}
