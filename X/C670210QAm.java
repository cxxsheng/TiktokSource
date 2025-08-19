package X;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QAm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C670210QAm implements C07VH, C17CZ {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public static IKtvService LIZ() {
        IService iServiceLJIIJ = ServiceManager.LJIIJ(IKtvService.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        return (IKtvService) iServiceLJIIJ;
    }

    @Override // X.C17CZ
    public final boolean JY0() {
        return LIZ().isCurrentUserIsSinger();
    }

    @Override // X.C17CZ
    public final HashMap<String, String> fz() {
        return LIZ().getGiftReportParam();
    }

    @Override // X.C17CZ
    public final C670470QBm getChorusService() {
        InterfaceC269540Aab chorusService = LIZ().getChorusService();
        if (chorusService != null) {
            return new C670470QBm(chorusService);
        }
        return null;
    }

    @Override // X.C17CZ
    public final C670200QAl getKtvComponentFeedViewService() {
        InterfaceC670190QAk ktvComponentFeedViewService = LIZ().getKtvComponentFeedViewService();
        if (ktvComponentFeedViewService != null) {
            return new C670200QAl(ktvComponentFeedViewService);
        }
        return null;
    }

    @Override // X.C17CZ
    public final C0PW7 getKtvRoomInfo() {
        C0PW2 ktvRoomInfo = LIZ().getKtvRoomInfo();
        if (ktvRoomInfo != null) {
            return new C0PW7(ktvRoomInfo);
        }
        return null;
    }
}
