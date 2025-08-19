package X;

import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.message.model.ILinkMicHostModifyMessage;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.List;

/* renamed from: X.0AXe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C268430AXe extends C0BJH implements OnMessageListener {
    public final MutableLiveData<Boolean> d = new MutableLiveData<>();
    public final MutableLiveData<List<String>> e = new MutableLiveData<>();
    public DataCenter f;
    public IMessageManager g;
    public IRoom h;

    @Override // X.C0BJH, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        IMessageManager iMessageManager = this.g;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        String currentUserIdStr;
        List<String> userIdString;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        if (iMessage == null) {
            return;
        }
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
            currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr();
        } else {
            currentUserIdStr = null;
        }
        if ((iMessage instanceof ILinkMicHostModifyMessage) && (userIdString = ((ILinkMicHostModifyMessage) iMessage).getUserIdString()) != null) {
            this.d.setValue(Boolean.valueOf(userIdString.contains(currentUserIdStr)));
            this.e.setValue(userIdString);
            DataCenter dataCenter = this.f;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("data_microom_host_stats", this.d.getValue());
            }
        }
    }
}
