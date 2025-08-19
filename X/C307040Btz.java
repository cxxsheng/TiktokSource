package X;

import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatGuestService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;

/* renamed from: X.0Btz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C307040Btz {
    public static InterfaceC307300BuP LIZ() {
        InterfaceC307300BuP interfaceC307300BuPPaidLinkManager;
        IRoom value;
        InterfaceC307300BuP interfaceC307300BuPVideoStylePaidLinkManager;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null && value.isLiveTypeAudio()) {
            InterfaceC309820ByT.LJJJJL.getClass();
            InterfaceC309820ByT interfaceC309820ByTLIZ = C313830CBu.LIZ();
            if (interfaceC309820ByTLIZ == null || (interfaceC307300BuPVideoStylePaidLinkManager = interfaceC309820ByTLIZ.videoStylePaidLinkManager()) == null) {
                IVoiceChatGuestService.Companion.getClass();
                IVoiceChatGuestService iVoiceChatGuestServiceLIZ = C313820CBt.LIZ();
                if (iVoiceChatGuestServiceLIZ != null) {
                    return iVoiceChatGuestServiceLIZ.videoStylePaidLinkManager();
                }
                return null;
            }
            return interfaceC307300BuPVideoStylePaidLinkManager;
        }
        InterfaceC309910Byc.n2.getClass();
        InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
        if (interfaceC309910BycLIZ != null && (interfaceC307300BuPPaidLinkManager = interfaceC309910BycLIZ.paidLinkManager()) != null) {
            return interfaceC307300BuPPaidLinkManager;
        }
        InterfaceC309940Byf.o2.getClass();
        InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
        if (interfaceC309940ByfLIZ != null) {
            return interfaceC309940ByfLIZ.paidLinkManager();
        }
        return null;
    }
}
