package X;

import com.bytedance.android.livesdk.interactivity.api.seek.EpisodeInteractivityTracer;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManagerV2;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rei, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1601010rei {
    @JvmStatic
    public static final void LIZIZ(IMessageManager messageManager) {
        Intrinsics.checkNotNullParameter(messageManager, "messageManager");
        if (messageManager instanceof IMessageManagerV2) {
            if (((IMessageManagerV2) messageManager).isPaused()) {
                EpisodeInteractivityTracer.LIZJ("resume message manager");
            } else {
                EpisodeInteractivityTracer.LIZJ("start message manager");
            }
            messageManager.startMessage();
        }
    }

    @JvmStatic
    public static final void LIZ(IMessageManager messageManager, String cursor) {
        InterfaceC1601410rfM interfaceC1601410rfM;
        Intrinsics.checkNotNullParameter(messageManager, "messageManager");
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        if (messageManager instanceof IMessageManagerV2) {
            C1DHL messageConfig = ((IMessageManagerV2) messageManager).getMessageConfig();
            if ((messageConfig instanceof InterfaceC1601410rfM) && (interfaceC1601410rfM = (InterfaceC1601410rfM) messageConfig) != null) {
                interfaceC1601410rfM.LIZLLL(cursor);
            }
        }
    }
}
