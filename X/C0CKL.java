package X;

import com.bytedance.android.live.liveinteract.linksecurity.LinkSecurityMonitor;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CKL, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CKL extends LinkSecurityMonitor {
    public static final C0CKL LJFF = new C0CKL();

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

    @Override // com.bytedance.android.live.liveinteract.linksecurity.LinkSecurityMonitor
    public final String LJFF() {
        if (!((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).currentIsMultipleKtvMode() && !((IKtvService) ServiceManager.LJIIJ(IKtvService.class)).currentIsMultipleKtvModeV2()) {
            return "multi_link_video_talk";
        }
        return "multi_link_video_ktv";
    }

    public static void LJIIL(C0CKL c0ckl) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC1448940nhR.LIZ.getClass();
        C1448910nhO callback = C1448920nhP.LIZIZ;
        C1451820nm5 config = C1451820nm5.LIZLLL;
        c0ckl.getClass();
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(config, "config");
        c0ckl.LJ("close_camera_by_self", linkedHashMap, callback, config);
    }

    public static void LJIILIIL(C0CKL c0ckl) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC1448940nhR.LIZ.getClass();
        C1448910nhO callback = C1448920nhP.LIZIZ;
        C1451820nm5 config = C1451820nm5.LIZLLL;
        c0ckl.getClass();
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(config, "config");
        c0ckl.LIZLLL("mute_by_other", linkedHashMap, callback, config);
    }

    public static void LJIILJJIL(C0CKL c0ckl) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC1448940nhR.LIZ.getClass();
        C1448910nhO callback = C1448920nhP.LIZIZ;
        C1451820nm5 config = C1451820nm5.LIZLLL;
        c0ckl.getClass();
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(config, "config");
        c0ckl.LIZLLL("self_mute", linkedHashMap, callback, config);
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
