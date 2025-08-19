package X;

import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.voicechat.IVoiceChatGuestService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BTc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C292850BTc extends C1627510sLS {
    public final Pair<Integer, Integer> Zk1() {
        int i;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ;
        InterfaceC312270C5u value;
        C312290C5w c312290C5wLJJIII;
        InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ2;
        InterfaceC312270C5u value2;
        C312290C5w c312290C5wLJJIII2;
        C0C62 c0c62LJFF = C309360Bxj.LJFF();
        int i2 = 0;
        if (c0c62LJFF != null && (interfaceC1702406epLJJ2 = c0c62LJFF.LJJ()) != null && (value2 = interfaceC1702406epLJJ2.getValue()) != null && (c312290C5wLJJIII2 = value2.LJJIII()) != null) {
            i = c312290C5wLJJIII2.LIZ;
        } else {
            i = 0;
        }
        C0C62 c0c62LJFF2 = C309360Bxj.LJFF();
        if (c0c62LJFF2 != null && (interfaceC1702406epLJJ = c0c62LJFF2.LJJ()) != null && (value = interfaceC1702406epLJJ.getValue()) != null && (c312290C5wLJJIII = value.LJJIII()) != null) {
            i2 = c312290C5wLJJIII.LIZIZ;
        }
        return new Pair<>(Integer.valueOf(i), Integer.valueOf(i2));
    }

    public final void al1(String str) {
        HashMap map = new HashMap();
        map.put("room_type", "radio");
        map.put("live_type", "voice_live");
        map.put("function_type", str);
        map.put("function_type2", str);
        MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZIZ = "live_detail";
        c274780Aj3.LIZ = "live";
        c274780Aj3.LJFF = "click";
        middlewareLiveLoggerInst.sendLog("anchor_audience_connection_open", map, c274780Aj3, IRoom.class);
    }

    public final void bl1(int i, boolean z) {
        if (C270180Abd.LIZ(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkMode(), 8)) {
            if (Intrinsics.areEqual(C309360Bxj.LJIIJ().isAnchor(), Boolean.TRUE)) {
                InterfaceC309820ByT.LJJJJL.getClass();
                InterfaceC309820ByT interfaceC309820ByTLIZ = C313830CBu.LIZ();
                if (interfaceC309820ByTLIZ != null) {
                    interfaceC309820ByTLIZ.finishAudioTalk("link_icon");
                }
                ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).finishAudioTalk();
                return;
            }
            IVoiceChatGuestService.Companion.getClass();
            IVoiceChatGuestService iVoiceChatGuestServiceLIZ = C313820CBt.LIZ();
            if (iVoiceChatGuestServiceLIZ != null) {
                iVoiceChatGuestServiceLIZ.disconnect(i, false, !z, true, null);
            }
            ((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).disconnect(i, false, !z, false, null);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0118  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void cl1(android.content.Context r20, java.lang.String r21) {
        /*
            Method dump skipped, instructions count: 832
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C292850BTc.cl1(android.content.Context, java.lang.String):void");
    }
}
