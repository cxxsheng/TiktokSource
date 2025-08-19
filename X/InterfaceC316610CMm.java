package X;

import com.bytedance.android.live.liveinteract.api.chatroom.model.LinkApplyType;
import com.bytedance.android.live.liveinteract.multianchor.model.AnchorLinkUser;
import com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent;
import com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter;
import java.util.List;
import java.util.Map;

/* renamed from: X.0CMm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public interface InterfaceC316610CMm {
    public static final C316600CMl t2 = C316600CMl.LIZ;

    void LLLLZI(int i, int i2, String str, LinkApplyType linkApplyType);

    boolean LLZILL();

    InterfaceC313390CAc Pf();

    void X6(long j, String str, int i, int i2);

    void cancelApply();

    void disconnect(String str);

    InterfaceC313390CAc getGuestLinkViewNew();

    LinkPkUserInfoCenter getLinkUserCenter();

    boolean isEngineOn();

    void onFirstRemoteVideoSend();

    void switchAudioByClient(boolean z, List<? extends AnchorLinkUser> list, long j, Map<Long, ? extends RoomLinkerContent> map);
}
