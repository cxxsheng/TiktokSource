package X;

import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.base.model.message.ISocialMessage;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.IRoomAuthStatus;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rMU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1589710rMU {
    public final IRoom LIZ;
    public final InterfaceC1578220r3x LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;
    public long LJ;
    public int LJFF;
    public final C1577870r3O LJI;

    public final boolean LIZ() {
        if (this.LIZLLL == 2) {
            return true;
        }
        return false;
    }

    public final boolean LIZIZ(ISocialMessage iSocialMessage, InterfaceC1578220r3x interfaceC1578220r3x, int i) {
        boolean z;
        ICommonMessageData baseMessage;
        ICommonMessageData baseMessage2;
        IRoomAuthStatus roomAuthStatus;
        ICommonMessageData baseMessage3;
        if (this.LIZJ && i == 2) {
            z = true;
        } else {
            z = false;
        }
        if (LIZ()) {
            C1589830rMg c1589830rMg = (C1589830rMg) interfaceC1578220r3x;
            if (c1589830rMg.LIZ() && (roomAuthStatus = this.LIZ.getRoomAuthStatus()) != null && roomAuthStatus.isAnchorColdMessageTiled() && (baseMessage3 = iSocialMessage.getBaseMessage()) != null && baseMessage3.getAnchorFoldTypeV2() == 3) {
                z = false;
            }
            if (!c1589830rMg.LIZ() && (((baseMessage = iSocialMessage.getBaseMessage()) != null && baseMessage.getAnchorFoldTypeV2() == 1) || ((baseMessage2 = iSocialMessage.getBaseMessage()) != null && baseMessage2.getAnchorFoldTypeV2() == 3))) {
                z = true;
            }
            if (c1589830rMg.LIZIZ()) {
                ICommonMessageData baseMessage4 = iSocialMessage.getBaseMessage();
                if (baseMessage4 != null && baseMessage4.getAnchorFoldTypeV2() == 1) {
                    return true;
                }
                ICommonMessageData baseMessage5 = iSocialMessage.getBaseMessage();
                if (baseMessage5 != null && baseMessage5.getAnchorFoldTypeV2() == 2) {
                    return true;
                }
                ICommonMessageData baseMessage6 = iSocialMessage.getBaseMessage();
                if (baseMessage6 != null && baseMessage6.getAnchorFoldTypeV2() == 3) {
                    return true;
                }
            }
        }
        return z;
    }

    public C1589710rMU(IRoom room, C1589830rMg widget, boolean z, int i) {
        Intrinsics.checkNotNullParameter(room, "room");
        Intrinsics.checkNotNullParameter(widget, "widget");
        this.LIZ = room;
        this.LIZIZ = widget;
        this.LIZJ = z;
        this.LIZLLL = i;
        this.LJI = new C1577870r3O(LIZ());
    }
}
