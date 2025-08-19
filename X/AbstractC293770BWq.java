package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.PlayerInfoListData;
import com.bytedance.android.livehostapi.business.IMiddlewareHostSocial;
import com.bytedance.android.livesdk.chatroom.model.interact.INoticeInfo;
import java.util.List;

/* renamed from: X.0BWq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public abstract class AbstractC293770BWq extends C0BV9<AbstractC293780BWr> {
    public abstract void Ig(List<? extends ILinkPlayerInfoBridge> list);

    public abstract void Jg(C0A92 c0a92);

    public abstract void Kg(List<? extends IMiddlewareHostSocial.InviteFriendsConfig.Friend> list, List<? extends INoticeInfo> list2);

    public abstract void Lg(PlayerInfoListData playerInfoListData);

    public abstract void onFailed(Throwable th);

    @Override // X.C0BV9, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }
}
