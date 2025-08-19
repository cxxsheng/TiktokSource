package com.bytedance.android.live.livelink.guestlink.msg;

import X.AbstractC299700Bi9;
import X.C0CIP;
import X.C1621630sBy;
import X.C299440Bhj;
import X.C309360Bxj;
import X.InterfaceC1702406ep;
import X.InterfaceC299490Bho;
import X.InterfaceC299690Bi8;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.utils.IMessageManagerProviderService;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class GuestLinkMsgManager extends AbstractC299700Bi9 implements InterfaceC299690Bi8 {
    public IMessageManager LIZIZ;
    public IMessageManager LIZJ;
    public final CopyOnWriteArrayList<InterfaceC299490Bho> LIZLLL = new CopyOnWriteArrayList<>();
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 135));

    @Override // X.AbstractC299700Bi9, X.InterfaceC299870BiQ
    public final void LIZIZ() {
        IMessageManager value;
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        ALogger.i("GuestLinkMsgManager", "attach");
        C0CIP c0cipLIZIZ = C309360Bxj.LIZIZ();
        if (c0cipLIZIZ != null && (interfaceC1702406epLJIIL = c0cipLIZIZ.LJIIL()) != null) {
            value = interfaceC1702406epLJIIL.getValue();
        } else {
            value = null;
        }
        this.LIZIZ = value;
        if (value != null) {
            value.addMessageListener(MessageType.LINK_MIC_GUEST_LINK_MESSAGE.getKey(), (OnMessageListener) this.LJ.getValue());
        }
    }

    @Override // X.AbstractC299700Bi9, X.InterfaceC299870BiQ
    public final void detach() {
        ALogger.i("GuestLinkMsgManager", "detach");
        super.detach();
        IMessageManager iMessageManager = this.LIZIZ;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener((OnMessageListener) this.LJ.getValue());
        }
        Iterator<InterfaceC299490Bho> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            InterfaceC299490Bho next = it.next();
            Intrinsics.checkNotNull(next);
            LJJIII(next);
        }
        LJIIJ("GuestLinkMsgManager#detach");
    }

    @Override // X.InterfaceC299690Bi8
    public final void LJJIII(InterfaceC299490Bho listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZLLL.remove(listener);
    }

    @Override // X.InterfaceC299690Bi8
    public final void LJJIIZ(C299440Bhj listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZLLL.add(listener);
    }

    @Override // X.InterfaceC299690Bi8
    public final void LJIIJ(final String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (this.LIZJ != null) {
            MainThreadPostUtils.LIZIZ(new Runnable() { // from class: X.0BiD
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("releaseChannelMsgManager, source: ");
                    sb.append(source);
                    ALogger.i("GuestLinkMsgManager", StringBuilderCache.release(sb));
                    IMessageManager iMessageManager = this.LIZJ;
                    if (iMessageManager != null) {
                        iMessageManager.removeMessageListener(MessageType.LINK_MIC_GUEST_LINK_MESSAGE.getKey(), (OnMessageListener) this.LJ.getValue());
                    }
                    IMessageManager iMessageManager2 = this.LIZJ;
                    if (iMessageManager2 != null) {
                        iMessageManager2.release();
                    }
                    this.LIZJ = null;
                }
            });
        }
    }

    @Override // X.InterfaceC299690Bi8
    public final void LJIL(long j, String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        IMessageManager iMessageManager = this.LIZJ;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(MessageType.LINK_MIC_GUEST_LINK_MESSAGE.getKey(), (OnMessageListener) this.LJ.getValue());
        }
        IMessageManager iMessageManager2 = this.LIZJ;
        if (iMessageManager2 != null) {
            iMessageManager2.release();
        }
        this.LIZJ = null;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startChannelMsgManager, channelId: ");
        sb.append(j);
        sb.append(", source: ");
        sb.append(source);
        ALogger.i("GuestLinkMsgManager", StringBuilderCache.release(sb));
        IMessageManagerProviderService iMessageManagerProviderService = (IMessageManagerProviderService) ServiceManager.LJIIJ(IMessageManagerProviderService.class);
        ALogger.i("GuestLinkMsgManager", "startChannelMsgManager, create ChannelMessageManager success");
        IMessageManager iMessageManagerConfigOuter = iMessageManagerProviderService.configOuter("linkmic_channel", j, C1621630sBy.LJI(), new HashMap());
        this.LIZJ = iMessageManagerConfigOuter;
        if (iMessageManagerConfigOuter != null) {
            iMessageManagerConfigOuter.addMessageListener(MessageType.LINK_MIC_GUEST_LINK_MESSAGE.getKey(), (OnMessageListener) this.LJ.getValue());
        }
        IMessageManager iMessageManager3 = this.LIZJ;
        if (iMessageManager3 != null) {
            iMessageManager3.startMessage();
        }
    }
}
