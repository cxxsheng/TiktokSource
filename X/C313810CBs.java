package X;

import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatAdminService;
import com.bytedance.android.live.liveinteract.voicechat.VoiceChatGlobalDataContext;

/* renamed from: X.0CBs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C313810CBs {
    public static final /* synthetic */ C313810CBs LIZ = new C313810CBs();

    public static IVoiceChatAdminService LIZ() {
        InterfaceC1702506eq interfaceC1702506eq;
        C1627510sLS c1627510sLSLJFF = C183P.LJFF("voice_chat_admin_context");
        if (!(c1627510sLSLJFF instanceof VoiceChatGlobalDataContext)) {
            c1627510sLSLJFF = null;
        }
        VoiceChatGlobalDataContext voiceChatGlobalDataContext = (VoiceChatGlobalDataContext) c1627510sLSLJFF;
        if (voiceChatGlobalDataContext == null || (interfaceC1702506eq = (InterfaceC1702506eq) voiceChatGlobalDataContext.b.LIZ(voiceChatGlobalDataContext, VoiceChatGlobalDataContext.e[0])) == null) {
            return null;
        }
        return (IVoiceChatAdminService) interfaceC1702506eq.getValue();
    }
}
