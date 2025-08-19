package com.bytedance.android.ec.adapter.impl.messagev2;

import android.content.Context;
import com.bytedance.android.ec.adapter.api.handler.IECExternalMessageListener;
import com.bytedance.android.ec.adapter.api.message.wrapper.IWrapperMessage;
import com.bytedance.android.ec.adapter.api.messagev2.IMessageManagerService;
import com.bytedance.android.ec.adapter.api.messagev2.IPlatformMessageManagerAdapter;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class MessageManagerService implements IMessageManagerService {
    public static final Lazy<MessageManagerService> LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(2));

    @Override // com.bytedance.android.ec.adapter.api.messagev2.IMessageManagerService
    public final IPlatformMessageManagerAdapter createMessageManagerByVirtualRoomID(Context context, final long j) {
        final IMessageManager iMessageManagerCreateCustomSceneMessageManager;
        Intrinsics.checkNotNullParameter(context, "context");
        ILiveService liveService = TTLiveService.getLiveService();
        if (liveService == null || (iMessageManagerCreateCustomSceneMessageManager = liveService.createCustomSceneMessageManager("ecom_live_virtual", j, context, new LinkedHashMap())) == null) {
            return null;
        }
        return new IPlatformMessageManagerAdapter(j, iMessageManagerCreateCustomSceneMessageManager) { // from class: X.1Gib
            public final long LIZ;
            public final IMessageManager LIZIZ;

            @Override // com.bytedance.android.ec.adapter.api.messagev2.IPlatformMessageManagerAdapter
            public final long getVirtualRoomId() {
                return this.LIZ;
            }

            @Override // com.bytedance.android.ec.adapter.api.messagev2.IPlatformMessageManagerAdapter
            public final void release() {
                this.LIZIZ.release();
            }

            @Override // com.bytedance.android.ec.adapter.api.messagev2.IPlatformMessageManagerAdapter
            public final void startMessage() {
                this.LIZIZ.startMessage();
            }

            {
                Intrinsics.checkNotNullParameter(iMessageManagerCreateCustomSceneMessageManager, "messageManager");
                this.LIZ = j;
                this.LIZIZ = iMessageManagerCreateCustomSceneMessageManager;
            }

            @Override // com.bytedance.android.ec.adapter.api.messagev2.IPlatformMessageManagerAdapter
            public final void addListener(int i, final IECExternalMessageListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                this.LIZIZ.addMessageListener(i, new OnMessageListener() { // from class: X.1Gij
                    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
                    public final void onMessage(IMessage iMessage) {
                        String simpleName;
                        Long lValueOf;
                        String messageMethod;
                        C2493309j6 c2493309j6;
                        getClass();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("message received: Class: ");
                        String str = null;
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
                        boolean z = iMessage instanceof C2493309j6;
                        if (z && (c2493309j6 = (C2493309j6) iMessage) != null) {
                            str = c2493309j6.a;
                        }
                        sb.append(str);
                        String strRelease = StringBuilderCache.release(sb);
                        C2214451Bey c2214451Bey = new C2214451Bey();
                        c2214451Bey.LIZIZ = "VirtualMsgChannel";
                        c2214451Bey.LIZJ = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("detail", strRelease));
                        C2214461Bez c2214461BezLIZ = c2214451Bey.LIZ();
                        C2214481Bf1.LIZ.getClass();
                        C2214481Bf1.LIZ("Live").LJ(3, c2214461BezLIZ);
                        if (z) {
                            listener.onMessage((IWrapperMessage) iMessage, true);
                        }
                    }
                });
            }
        };
    }
}
