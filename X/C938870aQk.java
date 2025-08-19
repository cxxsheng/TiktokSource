package X;

import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.SlimRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.live.settings.LiveUserGsonOpt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.List;

/* renamed from: X.0aQk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C938870aQk implements InterfaceC1673890tYG {
    public static final C938870aQk LIZ = new C938870aQk();

    @Override // X.InterfaceC1673890tYG
    public final void LIZ(int i, Aweme aweme, List list) {
        String str;
        User author;
        User author2;
        User author3 = aweme.getAuthor();
        if (author3 != null && (str = author3.roomData) != null) {
            System.currentTimeMillis();
            try {
                User author4 = aweme.getAuthor();
                if ((author4 == null || author4.getSlimRoom() == null) && (author = aweme.getAuthor()) != null) {
                    author.setSlimRoom(GsonUtil.fromJson(str, SlimRoom.class));
                }
                User author5 = aweme.getAuthor();
                if ((author5 == null || author5.getRoom() == null) && (author2 = aweme.getAuthor()) != null) {
                    author2.setRoom((IRoom) GsonUtil.fromJson(str, Room.class));
                }
                User author6 = aweme.getAuthor();
                if (author6 != null) {
                    author6.roomParsed = Boolean.TRUE;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ada.AbstractFeedAdapter$mLiveGsonProcessor$1", "pr", "java/lang/Exception", ProfileManager.VERSION);
            }
            LiveUserGsonOpt liveUserGsonOpt = LiveUserGsonOpt.LIZ;
        }
    }
}
