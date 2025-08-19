package X;

import com.bytedance.android.live.liveinteract.linksecurity.LinkSecurityMonitor;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CKM, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CKM extends LinkSecurityMonitor {
    public static final C0CKM LJFF = new C0CKM();

    @Override // com.bytedance.android.live.liveinteract.linksecurity.LinkSecurityMonitor
    public final String LJFF() {
        if (C309430Bxq.LJ() == 9) {
            return "multi_link_voice_ktv";
        }
        return "multi_link_voice_chat";
    }

    @Override // com.bytedance.android.live.liveinteract.linksecurity.LinkSecurityMonitor
    public final void LJI() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC1448940nhR.LIZ.getClass();
        C1448910nhO callback = C1448920nhP.LIZIZ;
        C1451820nm5 config = C1451820nm5.LIZLLL;
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(config, "config");
        LIZJ("on_close_broadcast", linkedHashMap, callback, config);
    }

    public static void LJIIL(C0CKM c0ckm) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC1448940nhR.LIZ.getClass();
        C1448910nhO callback = C1448920nhP.LIZIZ;
        C1451820nm5 config = C1451820nm5.LIZLLL;
        c0ckm.getClass();
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(config, "config");
        c0ckm.LIZLLL("mute_by_other", linkedHashMap, callback, config);
    }

    public static void LJIILIIL(C0CKM c0ckm) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC1448940nhR.LIZ.getClass();
        C1448910nhO callback = C1448920nhP.LIZIZ;
        C1451820nm5 config = C1451820nm5.LIZLLL;
        c0ckm.getClass();
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(config, "config");
        c0ckm.LIZJ("on_link_destroyed", linkedHashMap, callback, config);
    }

    public static void LJIILJJIL(C0CKM c0ckm) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC1448940nhR.LIZ.getClass();
        C1448910nhO callback = C1448920nhP.LIZIZ;
        C1451820nm5 config = C1451820nm5.LIZLLL;
        c0ckm.getClass();
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(config, "config");
        c0ckm.LIZLLL("self_mute", linkedHashMap, callback, config);
    }

    @Override // com.bytedance.android.live.liveinteract.linksecurity.LinkSecurityMonitor
    public final void LJII(ILinkPlayerInfoBridge iLinkPlayerInfoBridge, ILinkPlayerInfoBridge iLinkPlayerInfoBridge2, C1487400ohT c1487400ohT) {
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(iLinkPlayerInfoBridge2, "new");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = "";
        if (iLinkPlayerInfoBridge == null || (string = Integer.valueOf(iLinkPlayerInfoBridge.getLinkType()).toString()) == null) {
            string = "";
        }
        linkedHashMap.put("last_link_type", string);
        linkedHashMap.put("current_link_type", String.valueOf(iLinkPlayerInfoBridge2.getLinkType()));
        if (c1487400ohT != null && (string2 = c1487400ohT.toString()) != null) {
            str = string2;
        }
        linkedHashMap.put("last_log_info", str);
        InterfaceC1448940nhR.LIZ.getClass();
        LJ("on_user_list_camera_closed", linkedHashMap, C1448920nhP.LIZIZ, C1451820nm5.LIZLLL);
    }

    @Override // com.bytedance.android.live.liveinteract.linksecurity.LinkSecurityMonitor
    public final void LJIIIIZZ(ILinkPlayerInfoBridge iLinkPlayerInfoBridge, ILinkPlayerInfoBridge iLinkPlayerInfoBridge2, C1487400ohT c1487400ohT) {
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(iLinkPlayerInfoBridge2, "new");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String str = "";
        if (iLinkPlayerInfoBridge == null || (string = Integer.valueOf(iLinkPlayerInfoBridge.getSilenceStatus()).toString()) == null) {
            string = "";
        }
        linkedHashMap.put("last_silence_state", string);
        linkedHashMap.put("current_silence_state", String.valueOf(iLinkPlayerInfoBridge2.getSilenceStatus()));
        if (c1487400ohT != null && (string2 = c1487400ohT.toString()) != null) {
            str = string2;
        }
        linkedHashMap.put("last_log_info", str);
        InterfaceC1448940nhR.LIZ.getClass();
        LIZLLL("on_user_list_self_mute", linkedHashMap, C1448920nhP.LIZIZ, C1451820nm5.LIZLLL);
    }
}
