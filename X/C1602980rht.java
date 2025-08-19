package X;

import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.network.api.IMiddlewareNetworkService;
import com.bytedance.android.live.network.api.INetworkService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.bl.LiveMessage;
import com.bytedance.android.livesdk.link.model.bridge.IRtmMessageBridge;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdk.message.model.RtmMessage;
import com.bytedance.android.livesdk.utils.ntp.LiveNtpUtil;
import com.bytedance.android.livesdkapi.message.ExternalMessageInject;
import com.bytedance.android.tools.pbadapter.runtime.IProtoDecoder;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IInterceptor;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.ss.ugc.live.sdk.message.wrds.IWRDSMessageManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rht, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1602980rht implements InterfaceC1628180sMX {
    public final IMessageManager LIZ;

    public C1602980rht(IMessageManager original) {
        Intrinsics.checkNotNullParameter(original, "original");
        this.LIZ = original;
    }

    @Override // X.InterfaceC1628180sMX
    public final void addInterceptor(IInterceptor interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.LIZ.addInterceptor(interceptor);
    }

    @Override // X.InterfaceC1628180sMX
    public final InterfaceC1638720sdX LIZ(IRtmMessageBridge rtmMessage) {
        Intrinsics.checkNotNullParameter(rtmMessage, "rtmMessage");
        try {
            return LIZIZ(rtmMessage);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.rev1.mes.rev34", "decfpay2", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public static InterfaceC1638720sdX LIZIZ(IRtmMessageBridge iRtmMessageBridge) {
        String str;
        Class<? extends BaseLiveMessage> messageClass;
        long j;
        Intrinsics.checkNotNullParameter(iRtmMessageBridge, "<this>");
        boolean z = iRtmMessageBridge instanceof InterfaceC21248217yn;
        Object obj = iRtmMessageBridge;
        if (z) {
            Object flexInstance = ((InterfaceC21248217yn) iRtmMessageBridge).getFlexInstance();
            Intrinsics.checkNotNull(flexInstance, "null cannot be cast to non-null type com.bytedance.tools.kcp.modelx.runtime.FlexModel<T of com.bytedance.android.livesdk.revenue.message.ModelXCastKt.<get-flexInstance>>");
            obj = (FlexModel) flexInstance;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.livesdk.message.model.RtmMessage");
        RtmMessage rtmMessage = (RtmMessage) obj;
        RtmMessage.Header header = rtmMessage.mHeader;
        if (header == null || (str = header.mMethod) == null || str.length() == 0) {
            return null;
        }
        byte[] payload = rtmMessage.getPayload();
        if (rtmMessage.mHeader == null || payload == null || ((messageClass = LiveMessage.getMessageClass(str)) == null && (messageClass = (Class) ExternalMessageInject.LIZIZ().LIZ.get(str)) == null)) {
            return null;
        }
        IProtoDecoder protoDecoder = ((IMiddlewareNetworkService) ServiceManager.LJIIJ(INetworkService.class)).getProtoDecoder(messageClass);
        Intrinsics.checkNotNullExpressionValue(protoDecoder, "getProtoDecoder(...)");
        long jCurrentTimeMillis = System.currentTimeMillis();
        ProtoReader protoReader = new ProtoReader();
        protoReader.setup(new C12XH(payload));
        IBaseLiveMessage iBaseLiveMessage = (IBaseLiveMessage) protoDecoder.decode(protoReader);
        if (iBaseLiveMessage != null && (iBaseLiveMessage instanceof AbstractC1602990rhu)) {
            AbstractC1602990rhu abstractC1602990rhu = (AbstractC1602990rhu) iBaseLiveMessage;
            abstractC1602990rhu.setMessageMethod(str);
            RtmMessage.Header header2 = rtmMessage.mHeader;
            if (header2 != null) {
                j = header2.mCreateTime;
            } else {
                j = 0;
            }
            abstractC1602990rhu.timestamp = j;
            abstractC1602990rhu.setMessageFrom(1);
            abstractC1602990rhu.fromChannel = 1;
            abstractC1602990rhu.setReceiveTime(LiveNtpUtil.currentTimeMillis());
            abstractC1602990rhu.setDecodeStartTime(jCurrentTimeMillis);
            abstractC1602990rhu.setDecodeEndTime(System.currentTimeMillis());
        }
        if (iBaseLiveMessage instanceof InterfaceC1638720sdX) {
            return (InterfaceC1638720sdX) iBaseLiveMessage;
        }
        return null;
    }

    @Override // X.InterfaceC1628180sMX
    public final void addMessageListener(String messageType, OnMessageListener listener) {
        Intrinsics.checkNotNullParameter(messageType, "messageType");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.addMessageListener(messageType, listener);
    }

    @Override // X.InterfaceC1628180sMX
    public final void insertMessage(IMessage message, boolean z) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZ.insertMessage(message, z);
    }

    @Override // X.InterfaceC1628180sMX
    public final void removeMessageListener(String messageType, OnMessageListener listener) {
        Intrinsics.checkNotNullParameter(messageType, "messageType");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.removeMessageListener(messageType, listener);
    }

    @Override // X.InterfaceC1628180sMX
    public final void addWRDSMessageListener(String messageType, OnMessageListener listener, String str) {
        IWRDSMessageManager iWRDSMessageManager;
        Intrinsics.checkNotNullParameter(messageType, "messageType");
        Intrinsics.checkNotNullParameter(listener, "listener");
        IMessageManager iMessageManager = this.LIZ;
        if ((iMessageManager instanceof IWRDSMessageManager) && (iWRDSMessageManager = (IWRDSMessageManager) iMessageManager) != null) {
            iWRDSMessageManager.addWRDSMessageListener(messageType, listener, str);
        }
    }
}
