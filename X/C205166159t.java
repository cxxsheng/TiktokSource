package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.livesdk.announce.AnnouncementInfo;
import com.bytedance.android.livesdkapi.announcement.IAnnouncementService;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.159t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C205166159t {
    public static void LIZIZ(InterfaceC205165159s interfaceC205165159s, FragmentActivity context, boolean z, boolean z2, final InterfaceC205164159r interfaceC205164159r) {
        C20841816aL c20841816aL = (C20841816aL) interfaceC205165159s;
        c20841816aL.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy lazy = ServiceCache.LIZ;
        IAnnouncementService iAnnouncementService = (IAnnouncementService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IAnnouncementService.class);
        if (iAnnouncementService == null) {
            C1EWD.LIZJ(6, c20841816aL.LIZ, "null inner announcementService,skip open!!");
        } else {
            iAnnouncementService.openAnnouncementSettingDialog(context, z, true, "", "fangroup", z2, new InterfaceC1488050oiW() { // from class: X.159u
                public boolean LIZ;

                @Override // X.InterfaceC1488050oiW
                public final void LIZIZ() {
                    this.LIZ = true;
                }

                @Override // X.InterfaceC1488050oiW
                public final void onDismiss() {
                    InterfaceC205164159r interfaceC205164159r2 = interfaceC205164159r;
                    if (interfaceC205164159r2 != null) {
                        interfaceC205164159r2.onDialogDismiss(this.LIZ);
                    }
                }

                @Override // X.InterfaceC1488050oiW
                public final void LIZ(boolean z3, AnnouncementInfo announcementInfo, C182W c182w) {
                    if (z3) {
                        this.LIZ = true;
                    }
                }
            });
        }
    }
}
