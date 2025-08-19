package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.config.LIVE_UNIFIED_HEADER_AND_BORDER_SIZE;
import com.bytedance.android.livesdk.message.model.UserPrivilegeChangeMessage;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09nN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2519809nN implements OnMessageListener {
    public final IMessageManager a;
    public final String b;
    public final Function1<IImageModel, Unit> c;

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg instanceof UserPrivilegeChangeMessage) {
            UserPrivilegeChangeMessage userPrivilegeChangeMessage = (UserPrivilegeChangeMessage) msg;
            if (userPrivilegeChangeMessage.a == UserPrivilegeChangeMessage.UserPrivilegeType.AvatarBorder.value && Intrinsics.areEqual(userPrivilegeChangeMessage.getUserIdStr(), this.b)) {
                if (LIVE_UNIFIED_HEADER_AND_BORDER_SIZE.INSTANCE.getValue().booleanValue()) {
                    this.c.invoke(userPrivilegeChangeMessage.e);
                } else {
                    this.c.invoke(userPrivilegeChangeMessage.d);
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2519809nN(IMessageManager messageManager, String anchorId, Function1<? super IImageModel, Unit> onUpdateAvatarBorder) {
        Intrinsics.checkNotNullParameter(messageManager, "messageManager");
        Intrinsics.checkNotNullParameter(anchorId, "anchorId");
        Intrinsics.checkNotNullParameter(onUpdateAvatarBorder, "onUpdateAvatarBorder");
        this.a = messageManager;
        this.b = anchorId;
        this.c = onUpdateAvatarBorder;
        messageManager.addMessageListener("WebcastUserPrivilegeChangeMessage", this);
    }
}
