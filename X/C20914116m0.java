package X;

import com.bytedance.android.live.revlink.impl.plantform.AnchorLinkUserCenterV2;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkMicIdInfoBridge;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.16m0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20914116m0 {
    public final InterfaceC20941316qO LIZ;
    public final InterfaceC20923716nY LIZIZ;
    public final InterfaceC20951616s3 LIZJ;
    public final C20939316q4 LIZLLL;

    public final void LIZIZ() {
        List<IAnchorLinkUser> onlineUserList;
        InterfaceC20941316qO interfaceC20941316qO = this.LIZ;
        if (interfaceC20941316qO != null && (onlineUserList = interfaceC20941316qO.getOnlineUserList()) != null) {
            Iterator<T> it = onlineUserList.iterator();
            while (it.hasNext()) {
                IAnchorLinkMicIdInfoBridge iAnchorLinkMicIdInfoBridgeLIZIZ = C267190ASk.LIZIZ((IAnchorLinkUser) it.next());
                if (iAnchorLinkMicIdInfoBridgeLIZIZ != null) {
                    String mainLinkMicId = iAnchorLinkMicIdInfoBridgeLIZIZ.getMainLinkMicId();
                    String str = "";
                    if (mainLinkMicId == null) {
                        mainLinkMicId = "";
                    }
                    String backupLinkMicId = iAnchorLinkMicIdInfoBridgeLIZIZ.getBackupLinkMicId();
                    if (backupLinkMicId != null) {
                        str = backupLinkMicId;
                    }
                    boolean useBackupStream = iAnchorLinkMicIdInfoBridgeLIZIZ.getUseBackupStream();
                    InterfaceC20923716nY interfaceC20923716nY = this.LIZIZ;
                    if (interfaceC20923716nY != null) {
                        interfaceC20923716nY.LJIIIZ(mainLinkMicId, useBackupStream, "rtcStartMainStream");
                    }
                    InterfaceC20923716nY interfaceC20923716nY2 = this.LIZIZ;
                    if (interfaceC20923716nY2 != null) {
                        interfaceC20923716nY2.LLJJIJIL(mainLinkMicId, useBackupStream, "rtcStartMainStream");
                    }
                    InterfaceC20923716nY interfaceC20923716nY3 = this.LIZIZ;
                    if (interfaceC20923716nY3 != null) {
                        interfaceC20923716nY3.LJIIIZ(str, !useBackupStream, "rtcStartBackupStream");
                    }
                    InterfaceC20923716nY interfaceC20923716nY4 = this.LIZIZ;
                    if (interfaceC20923716nY4 != null) {
                        interfaceC20923716nY4.LLJJIJIL(str, !useBackupStream, "rtcStartBackupStream");
                    }
                }
            }
        }
    }

    public final boolean LIZ(String str) {
        InterfaceC20951616s3 interfaceC20951616s3 = this.LIZJ;
        if (interfaceC20951616s3 == null || !interfaceC20951616s3.LJIIJ(str)) {
            return false;
        }
        return true;
    }

    public C20914116m0(AnchorLinkUserCenterV2 anchorLinkUserCenterV2, InterfaceC20923716nY interfaceC20923716nY, C20951716s4 c20951716s4, C20939316q4 c20939316q4) {
        this.LIZ = anchorLinkUserCenterV2;
        this.LIZIZ = interfaceC20923716nY;
        this.LIZJ = c20951716s4;
        this.LIZLLL = c20939316q4;
    }
}
