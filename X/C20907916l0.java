package X;

import com.bytedance.android.livesdk.link.model.IAnchorLayoutInfo;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.android.livesdk.link.model.IAnchorUpdateLayoutContent;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16l0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20907916l0 {
    public static final C20975216vr LIZIZ(IAnchorLayoutInfo iAnchorLayoutInfo) {
        Intrinsics.checkNotNullParameter(iAnchorLayoutInfo, "<this>");
        return new C20975216vr(iAnchorLayoutInfo.getUiLayout(), iAnchorLayoutInfo.getRange(), IAnchorUpdateLayoutContent.UpdateAnchorLayoutType.UpdateAnchorLayoutTypeUnknown.ordinal(), iAnchorLayoutInfo.isOrientation(), iAnchorLayoutInfo.getBigAnchorId(), new C0AKV(iAnchorLayoutInfo.getLayoutDetails()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final AbstractC20975316vs LIZ(InterfaceC20901616jz interfaceC20901616jz) {
        String interactId;
        String interactId2;
        Intrinsics.checkNotNullParameter(interfaceC20901616jz, "<this>");
        boolean zBooleanValue = ((Boolean) AnonymousClass1768.LJIIZILJ.getValue(null, AnonymousClass1768.LIZ[16])).booleanValue();
        String str = "";
        if (C20864816e3.LIZ()) {
            if (((CopyOnWriteArrayList) interfaceC20901616jz.LJJLJLI().LJ).size() > 2) {
                return C20976816w7.LJ;
            }
            if (interfaceC20901616jz.getRoom().getStreamType() == LiveMode.SCREEN_RECORD) {
                String strLLZLL = interfaceC20901616jz.LLZLL();
                IAnchorLinkUser guestInfo = interfaceC20901616jz.LJJLJLI().getGuestInfo(interfaceC20901616jz.LLZLL(), null);
                if (guestInfo != null && (interactId2 = guestInfo.getInteractId()) != null) {
                    str = interactId2;
                }
                return new C20976116w0(zBooleanValue, strLLZLL, str);
            }
            return C20976916w8.LJ;
        }
        if (C20898216jR.LIZ(interfaceC20901616jz)) {
            return C20976916w8.LJ;
        }
        if (interfaceC20901616jz.getRoom().getStreamType() == LiveMode.SCREEN_RECORD) {
            String strLLZLL2 = interfaceC20901616jz.LLZLL();
            IAnchorLinkUser guestInfo2 = interfaceC20901616jz.LJJLJLI().getGuestInfo(interfaceC20901616jz.LLZLL(), null);
            if (guestInfo2 != null && (interactId = guestInfo2.getInteractId()) != null) {
                str = interactId;
            }
            return new C20976116w0(zBooleanValue, strLLZLL2, str);
        }
        return C20976816w7.LJ;
    }
}
