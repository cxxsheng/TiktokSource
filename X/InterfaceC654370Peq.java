package X;

import android.content.Context;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.List;

/* renamed from: X.0Peq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public interface InterfaceC654370Peq {
    Context getFeedContext();

    List<LinkPlayerInfo> getFeedGuestList();

    IRoom getFeedRoom();

    void setFeedGuestList(List<? extends LinkPlayerInfo> list);
}
