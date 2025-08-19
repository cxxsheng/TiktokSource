package X;

import com.bytedance.android.ec.adapter.api.handler.IECExternalMessageListener;
import com.bytedance.android.ec.adapter.api.message.wrapper.IWrapperMessage;
import com.bytedance.android.ec.adapter.api.messagev2.ILiveEcomGeneralMessage;
import com.bytedance.android.ec.adapter.api.messagev2.IPlatformMessageManagerAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Gil, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2344201Gil {
    public final long LIZ;
    public final Object LIZIZ;

    public final void LIZIZ() {
        Object obj = this.LIZIZ;
        if (obj instanceof IPlatformMessageManagerAdapter) {
            ((IPlatformMessageManagerAdapter) obj).release();
        } else {
            if (!(obj instanceof IMessageManager)) {
                return;
            }
            ((IMessageManager) obj).release();
        }
    }

    public final void LIZJ() {
        Object obj = this.LIZIZ;
        if (obj instanceof IPlatformMessageManagerAdapter) {
            ((IPlatformMessageManagerAdapter) obj).startMessage();
        } else {
            if (!(obj instanceof IMessageManager)) {
                return;
            }
            ((IMessageManager) obj).startMessage();
        }
    }

    public final void LIZ(final IECExternalMessageListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Object obj = this.LIZIZ;
        if (obj instanceof IPlatformMessageManagerAdapter) {
            ((IPlatformMessageManagerAdapter) obj).addListener(1003, listener);
        } else {
            if (!(obj instanceof IMessageManager)) {
                return;
            }
            ((IMessageManager) obj).addMessageListener(1003, new OnMessageListener() { // from class: X.1Gik
                @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
                public final void onMessage(IMessage iMessage) {
                    String simpleName;
                    Long lValueOf;
                    String messageMethod;
                    ILiveEcomGeneralMessage iLiveEcomGeneralMessage;
                    this.a.getClass();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("message received: Class: ");
                    String contentType = null;
                    if (iMessage != null) {
                        simpleName = iMessage.getClass().getSimpleName();
                    } else {
                        simpleName = null;
                    }
                    sb.append(simpleName);
                    sb.append(", msgId: ");
                    if (iMessage != null) {
                        lValueOf = Long.valueOf(iMessage.getMessageId());
                    } else {
                        lValueOf = null;
                    }
                    sb.append(lValueOf);
                    sb.append(", method: ");
                    if (iMessage != null) {
                        messageMethod = iMessage.getMessageMethod();
                    } else {
                        messageMethod = null;
                    }
                    sb.append(messageMethod);
                    sb.append(", contentType=");
                    boolean z = iMessage instanceof ILiveEcomGeneralMessage;
                    if (z && (iLiveEcomGeneralMessage = (ILiveEcomGeneralMessage) iMessage) != null) {
                        contentType = iLiveEcomGeneralMessage.getContentType();
                    }
                    sb.append(contentType);
                    String strRelease = StringBuilderCache.release(sb);
                    C2214451Bey c2214451Bey = new C2214451Bey();
                    c2214451Bey.LIZIZ = "VirtualMsgChannel";
                    c2214451Bey.LIZJ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("detail", strRelease));
                    C2214461Bez c2214461BezLIZ = c2214451Bey.LIZ();
                    C2214481Bf1.LIZ.getClass();
                    C2214481Bf1.LIZ("Live").LJ(3, c2214461BezLIZ);
                    if (z && (iMessage instanceof IWrapperMessage)) {
                        listener.onMessage((IWrapperMessage) iMessage, true);
                    }
                }
            });
        }
    }

    public C2344201Gil(long j, Object obj) {
        this.LIZ = j;
        this.LIZIZ = obj;
    }
}
