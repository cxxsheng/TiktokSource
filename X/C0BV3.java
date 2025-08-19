package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.plantform.model.PlayerInfoListData;
import com.bytedance.android.livesdk.chatroom.model.interact.INoticeInfo;
import java.util.List;

/* renamed from: X.0BV3, reason: invalid class name */
/* loaded from: classes52.dex */
public abstract class C0BV3 extends C0BW2<C0BV4> {
    public abstract void CV(IBaseUser iBaseUser, List<? extends INoticeInfo> list);

    public abstract void EV(PlayerInfoListData playerInfoListData);

    public abstract void onFailed(Throwable th);
}
