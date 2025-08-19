package X;

import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.im.sdk.chat.NoEntranceReason;
import com.ss.android.ugc.aweme.im.sdk.chat.VoipEntranceShowMode;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uoe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1722490uoe {
    public final String LIZ;
    public final TransmitHandler LIZIZ;
    public NoEntranceReason LIZJ;
    public VoipEntranceShowMode LIZLLL;
    public final int LJ;
    public RunnableC1722480uod LJFF;

    public final void LIZ(VoipEntranceShowMode voipEntranceShowMode) {
        Intrinsics.checkNotNullParameter(voipEntranceShowMode, "<set-?>");
        this.LIZLLL = voipEntranceShowMode;
    }

    public final void LIZIZ(NoEntranceReason noEntranceReason) {
        Intrinsics.checkNotNullParameter(noEntranceReason, "<set-?>");
        this.LIZJ = noEntranceReason;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0uod] */
    public C1722490uoe(String conversationId, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.LIZ = conversationId;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ChatVoipEntranceMonitor_<init>_handler");
        this.LIZIZ = transmitHandler;
        this.LIZJ = NoEntranceReason.ENABLE;
        this.LIZLLL = VoipEntranceShowMode.AUDIO_AND_VIDEO;
        if (z) {
            i = 2;
        } else {
            i = 1;
        }
        this.LJ = i;
        this.LJFF = new Runnable() { // from class: X.0uod
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                long conversationShortId;
                int i2;
                InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.a.LIZ);
                if (conversationLJII != null) {
                    conversationShortId = conversationLJII.getConversationShortId();
                } else {
                    conversationShortId = 0;
                }
                C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
                c1849320y7D.LJIJJLI(conversationShortId, "conv_short_id");
                c1849320y7D.LJIL(this.a.LJ, "conv_type");
                VoipEntranceShowMode voipEntranceShowMode = this.a.LIZLLL;
                int i3 = 0;
                if (voipEntranceShowMode != VoipEntranceShowMode.ONLY_AUDIO && voipEntranceShowMode != VoipEntranceShowMode.AUDIO_AND_VIDEO) {
                    i2 = 0;
                } else {
                    i2 = 1;
                }
                c1849320y7D.LJIL(i2 ^ 1, "disable_audio");
                VoipEntranceShowMode voipEntranceShowMode2 = this.a.LIZLLL;
                if (voipEntranceShowMode2 == VoipEntranceShowMode.ONLY_VIDEO || voipEntranceShowMode2 == VoipEntranceShowMode.AUDIO_AND_VIDEO) {
                    i3 = 1;
                }
                c1849320y7D.LJIL(i3 ^ 1, "disable_video");
                c1849320y7D.LJIL(this.a.LIZJ.getCode(), "code");
                c1849320y7D.LJJIFFI(MiPushCommandMessage.KEY_REASON, this.a.LIZJ.getReason());
                C1866710yZG.LJFF("im_voip_chat_show_status", c1849320y7D.builder());
                this.a.LJFF = null;
            }
        };
    }
}
