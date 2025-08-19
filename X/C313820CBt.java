package X;

import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatGuestService;
import com.bytedance.android.live.liveinteract.voicechat.VoiceChatGuestDataContext;

/* renamed from: X.0CBt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C313820CBt {
    public static final /* synthetic */ C313820CBt LIZ = new C313820CBt();

    public static IVoiceChatGuestService LIZ() {
        InterfaceC1702506eq interfaceC1702506eq;
        C1627510sLS c1627510sLSLJFF = C183P.LJFF("voice_chat_guest_context");
        if (!(c1627510sLSLJFF instanceof VoiceChatGuestDataContext)) {
            c1627510sLSLJFF = null;
        }
        VoiceChatGuestDataContext voiceChatGuestDataContext = (VoiceChatGuestDataContext) c1627510sLSLJFF;
        if (voiceChatGuestDataContext == null || (interfaceC1702506eq = (InterfaceC1702506eq) voiceChatGuestDataContext.b.LIZ(voiceChatGuestDataContext, VoiceChatGuestDataContext.c[0])) == null) {
            return null;
        }
        return (IVoiceChatGuestService) interfaceC1702506eq.getValue();
    }
}
