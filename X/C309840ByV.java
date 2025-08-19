package X;

import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatGuestService;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicUILayout;
import com.bytedance.android.livesdk.link.model.ILinkerDetail;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ByV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C309840ByV {
    public static final C0CAV LJI() {
        C0CAV c0cavLJFF = LJFF();
        if (c0cavLJFF == null) {
            return LJ();
        }
        return c0cavLJFF;
    }

    public static final boolean LIZJ() {
        C0CCE value;
        C0C5M c0c5mLJJIII;
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ();
        if (interfaceC1702406epLLIIZ != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null) {
            return LinkMicUILayout.isDynamicFloatWindow(c0c5mLJJIII.LIZJ);
        }
        return false;
    }

    public static final C0CAV LJ() {
        C0CAV c0cavLJJIJIIJI;
        InterfaceC309910Byc.n2.getClass();
        InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
        if (interfaceC309910BycLIZ == null || (c0cavLJJIJIIJI = interfaceC309910BycLIZ.LJJIJIIJI()) == null) {
            InterfaceC309940Byf.o2.getClass();
            InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
            if (interfaceC309940ByfLIZ != null) {
                return interfaceC309940ByfLIZ.LJJIJIIJI();
            }
            return null;
        }
        return c0cavLJJIJIIJI;
    }

    public static final C0CAV LJFF() {
        C0CAV c0cavCommonWindowManager;
        InterfaceC309820ByT.LJJJJL.getClass();
        InterfaceC309820ByT interfaceC309820ByTLIZ = C313830CBu.LIZ();
        if (interfaceC309820ByTLIZ == null || (c0cavCommonWindowManager = interfaceC309820ByTLIZ.commonWindowManager()) == null) {
            IVoiceChatGuestService.Companion.getClass();
            IVoiceChatGuestService iVoiceChatGuestServiceLIZ = C313820CBt.LIZ();
            if (iVoiceChatGuestServiceLIZ != null) {
                return iVoiceChatGuestServiceLIZ.commonWindowManager();
            }
            return null;
        }
        return c0cavCommonWindowManager;
    }

    public static final InterfaceC667920Q1r LIZLLL() {
        IVoiceChatGuestService iVoiceChatGuestServiceLIZ;
        InterfaceC309910Byc.n2.getClass();
        if (C313420CAf.LIZ() != null) {
            InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
            if (interfaceC309910BycLIZ == null) {
                return null;
            }
            return interfaceC309910BycLIZ.getSwitchLayoutStatisticsUtils();
        }
        InterfaceC309940Byf.o2.getClass();
        if (C312800C7v.LIZ() != null) {
            InterfaceC309940Byf interfaceC309940ByfLIZ = C312800C7v.LIZ();
            if (interfaceC309940ByfLIZ == null) {
                return null;
            }
            return interfaceC309940ByfLIZ.getSwitchLayoutStatisticsUtils();
        }
        InterfaceC309820ByT.LJJJJL.getClass();
        if (C313830CBu.LIZ() != null) {
            InterfaceC309820ByT interfaceC309820ByTLIZ = C313830CBu.LIZ();
            if (interfaceC309820ByTLIZ == null) {
                return null;
            }
            return interfaceC309820ByTLIZ.getSwitchLayoutStatisticsUtils();
        }
        IVoiceChatGuestService.Companion.getClass();
        if (C313820CBt.LIZ() == null || (iVoiceChatGuestServiceLIZ = C313820CBt.LIZ()) == null) {
            return null;
        }
        return iVoiceChatGuestServiceLIZ.getSwitchLayoutStatisticsUtils();
    }

    public static final int LIZIZ(IRoom room) {
        Intrinsics.checkNotNullParameter(room, "room");
        ILinkerDetail linkerDetail = room.getLinkerDetail();
        if (linkerDetail != null && linkerDetail.getUiLayout() != 0) {
            return linkerDetail.getUiLayout();
        }
        return 0;
    }

    public static final int LIZ(int i, IRoom room) {
        Intrinsics.checkNotNullParameter(room, "room");
        ILinkerDetail linkerDetail = room.getLinkerDetail();
        if (linkerDetail != null) {
            if (linkerDetail.getUiLayout() != 0) {
                return linkerDetail.getUiLayout();
            }
            return LinkMicPlayMode.toUILayout(i, linkerDetail.getPlayModes());
        }
        return 0;
    }
}
