package X;

import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.miniluna.IMusicPluginGlueService;

/* renamed from: X.18kg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21415518kg {
    public static final C21415518kg LIZ = new C21415518kg();

    public static InterfaceC1417105Zu LIZ() {
        IMusicPluginGlueService iMusicPluginGlueService = (IMusicPluginGlueService) ServiceManagerExt.getOrNull(IMusicPluginGlueService.class);
        if (iMusicPluginGlueService != null) {
            iMusicPluginGlueService.LIZLLL();
            return C821560W4p.LIZ;
        }
        EnsureManager.ensureNotReachHere("get IMusicPluginGlueService failed");
        return new InterfaceC1417105Zu() { // from class: X.18kh
            @Override // X.InterfaceC1417105Zu
            public final int LIZ() {
                return 0;
            }

            @Override // X.InterfaceC1417105Zu
            public final int LIZIZ() {
                return 0;
            }

            @Override // X.InterfaceC1417105Zu
            public final void LIZJ(int i) {
            }
        };
    }
}
