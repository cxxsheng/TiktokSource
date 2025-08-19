package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.liveinteract.plantform.model.PlayerInfoListData;
import com.bytedance.android.livehostapi.business.IMiddlewareHostSocial;
import java.util.List;

/* renamed from: X.0BXO, reason: invalid class name */
/* loaded from: classes52.dex */
public abstract class C0BXO extends AbstractC293330BUy<C0BXL> {
    public abstract void AV(List<? extends IMiddlewareHostSocial.InviteFriendsConfig.Friend> list);

    public abstract void BV(PlayerInfoListData playerInfoListData);

    public abstract void onFailed(Throwable th);

    public abstract void wV(List<? extends LinkPlayerInfo> list);

    public abstract void xV(C0BXV c0bxv);

    public abstract void zV(User user);
}
