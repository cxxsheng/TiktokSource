package X;

import com.bytedance.android.live.revlink.impl.multianchor.dialog.fragment.AnchorInLinkSettingDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.173q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210103173q {
    @JvmStatic
    public static AnchorInLinkSettingDialog LIZ(IRoom room, boolean z, boolean z2) {
        boolean zQv;
        long jLIZJ;
        C17G4 roomContext;
        Intrinsics.checkNotNullParameter(room, "room");
        AnchorInLinkSettingDialog anchorInLinkSettingDialog = new AnchorInLinkSettingDialog();
        anchorInLinkSettingDialog.room = room;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1487320ohL interfaceC1487320ohL = (InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class);
        if (interfaceC1487320ohL != null && (roomContext = interfaceC1487320ohL.getRoomContext()) != null) {
            zQv = roomContext.Qv();
        } else {
            zQv = false;
        }
        anchorInLinkSettingDialog.isAnchor = zQv;
        C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
        if (c20903816kLLJIIIZ != null) {
            jLIZJ = c20903816kLLJIIIZ.LIZJ();
        } else {
            jLIZJ = 0;
        }
        anchorInLinkSettingDialog.channelId = jLIZJ;
        anchorInLinkSettingDialog.backToLynxRule = z;
        anchorInLinkSettingDialog.isOrganizer = z2;
        return anchorInLinkSettingDialog;
    }
}
