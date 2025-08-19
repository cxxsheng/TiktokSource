package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent;
import com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter;
import java.util.List;
import java.util.Map;

/* renamed from: X.0CMs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public interface InterfaceC316670CMs {
    public static final C316590CMk r2 = C316590CMk.LIZ;

    void He(User user);

    int LLILLIZIL();

    C0CAB LLLLIIIILLL();

    void finishInteract(String str);

    LinkPkUserInfoCenter getLinkUserCenter();

    void invite(long j, String str, String str2, int i, long j2);

    void kickOut(String str, String str2, String str3);

    void m3(boolean z);

    void markSwitchToMulti(boolean z);

    void s1(String str, boolean z);

    void switchAudioByClient(boolean z, List<? extends AnchorLinkUser> list, long j, Map<Long, ? extends RoomLinkerContent> map);

    void t1(String str, boolean z);
}
