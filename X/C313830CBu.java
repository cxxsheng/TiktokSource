package X;

import com.bytedance.android.live.liveinteract.voicechat.VoiceChatAnchorDataContext;

/* renamed from: X.0CBu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C313830CBu {
    public static final /* synthetic */ C313830CBu LIZ = new C313830CBu();

    public static InterfaceC309820ByT LIZ() {
        InterfaceC1702506eq interfaceC1702506eq;
        C1627510sLS c1627510sLSLJFF = C183P.LJFF("audio_talk_context");
        if (!(c1627510sLSLJFF instanceof VoiceChatAnchorDataContext)) {
            c1627510sLSLJFF = null;
        }
        VoiceChatAnchorDataContext voiceChatAnchorDataContext = (VoiceChatAnchorDataContext) c1627510sLSLJFF;
        if (voiceChatAnchorDataContext == null || (interfaceC1702506eq = (InterfaceC1702506eq) voiceChatAnchorDataContext.b.LIZ(voiceChatAnchorDataContext, VoiceChatAnchorDataContext.c[0])) == null) {
            return null;
        }
        return (InterfaceC309820ByT) interfaceC1702506eq.getValue();
    }
}
